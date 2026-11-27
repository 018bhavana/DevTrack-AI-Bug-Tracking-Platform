package com.devtrack.controller;
import com.devtrack.model.AppUser; import com.devtrack.repository.UserRepository;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import jakarta.servlet.http.HttpSession; import java.util.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
 public AuthController(UserRepository users){this.users=users;}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Map<String,String> body){
  String name=body.getOrDefault("name","").trim(), email=body.getOrDefault("email","").trim().toLowerCase(), pass=body.getOrDefault("password","");
  if(name.isBlank()||email.isBlank()||pass.length()<6) return ResponseEntity.badRequest().body(Map.of("message","Name, email and password (6+ characters) are required"));
  if(users.findByEmail(email).isPresent()) return ResponseEntity.status(409).body(Map.of("message","Email already registered"));
  AppUser u=new AppUser();u.name=name;u.email=email;u.password=encoder.encode(pass);users.save(u);return ResponseEntity.ok(Map.of("id",u.id,"name",u.name,"email",u.email));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body,HttpSession session){
  AppUser u=users.findByEmail(body.getOrDefault("email","").toLowerCase()).orElse(null);
  if(u==null||!encoder.matches(body.getOrDefault("password",""),u.password)) return ResponseEntity.status(401).body(Map.of("message","Invalid email or password"));
  session.setAttribute("userId",u.id);session.setAttribute("userName",u.name);return ResponseEntity.ok(Map.of("id",u.id,"name",u.name,"email",u.email));
 }
 @GetMapping("/me") public ResponseEntity<?> me(HttpSession s){if(s.getAttribute("userId")==null)return ResponseEntity.status(401).body(Map.of("message","Not logged in"));return ResponseEntity.ok(Map.of("id",s.getAttribute("userId"),"name",s.getAttribute("userName")));}
 @PostMapping("/logout") public Map<String,String> logout(HttpSession s){s.invalidate();return Map.of("message","Logged out");}
}
