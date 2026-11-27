from flask import Flask, request, jsonify
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.linear_model import LogisticRegression
from sklearn.metrics.pairwise import cosine_similarity
import numpy as np
app = Flask(__name__)
# Small labelled starter corpus; model is trained locally at service startup.
TRAIN_TEXTS = [
 'application crashes on launch null pointer exception', 'payment service fails and loses customer data',
 'critical security vulnerability exposes passwords', 'button alignment is slightly incorrect',
 'text color and font size are inconsistent', 'page takes too long to load timeout error',
 'login fails for all users server error', 'minor icon spacing issue', 'database connection crash data loss',
 'profile picture does not update', 'api returns unauthorized error', 'report export has wrong formatting'
]
LABELS = ['HIGH','CRITICAL','CRITICAL','LOW','LOW','HIGH','HIGH','LOW','CRITICAL','MEDIUM','HIGH','MEDIUM']
vectorizer = TfidfVectorizer(ngram_range=(1,2), stop_words='english')
X = vectorizer.fit_transform(TRAIN_TEXTS)
model = LogisticRegression(max_iter=500, random_state=42).fit(X, LABELS)
@app.get('/health')
def health(): return jsonify(status='ok', model='TF-IDF + LogisticRegression')
@app.post('/predict')
def predict():
    d=request.get_json(force=True); text=(d.get('title','')+' '+d.get('description','')).strip()
    if not text: return jsonify(error='title or description required'),400
    probs=model.predict_proba(vectorizer.transform([text]))[0]; idx=int(np.argmax(probs))
    return jsonify(severity=model.classes_[idx], confidence=round(float(probs[idx]),3), source='TF-IDF + LogisticRegression')
@app.post('/duplicate')
def duplicate():
    d=request.get_json(force=True); text=(d.get('title','')+' '+d.get('description','')).strip()
    if not text:return jsonify(error='title or description required'),400
    sims=cosine_similarity(vectorizer.transform([text]),X)[0]; idx=int(np.argmax(sims)); score=float(sims[idx])
    return jsonify(duplicate=score>=0.48, similarity=round(score,3), matchedExample=TRAIN_TEXTS[idx] if score>=0.48 else None, message='Potential duplicate found' if score>=0.48 else 'No close match in starter reference set')
if __name__=='__main__': app.run(host='0.0.0.0',port=5001)
