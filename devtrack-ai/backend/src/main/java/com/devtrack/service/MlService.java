package com.devtrack.service;
import org.springframework.stereotype.Service;import org.springframework.beans.factory.annotation.Value;import org.springframework.web.client.RestTemplate;import java.util.*;
@Service public class MlService {
 @Value("${ml.service.url}") private String url; private final RestTemplate http=new RestTemplate();
 public Map<?,?> predict(String title,String description){try{return http.postForObject(url+"/predict",Map.of("title",title,"description",description),Map.class);}catch(Exception e){String t=(title+" "+description).toLowerCase();String severity=(t.contains("crash")||t.contains("data loss")||t.contains("security"))?"CRITICAL":(t.contains("fail")||t.contains("error")||t.contains("broken"))?"HIGH":"MEDIUM";return Map.of("severity",severity,"confidence",0.60,"source","rule-based fallback (ML service unavailable)");}}
 public Map<?,?> duplicate(String title,String description){try{return http.postForObject(url+"/duplicate",Map.of("title",title,"description",description),Map.class);}catch(Exception e){return Map.of("duplicate",false,"similarity",0,"message","ML service unavailable");}}
}
