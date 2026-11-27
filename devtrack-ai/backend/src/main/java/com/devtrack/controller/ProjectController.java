package com.devtrack.controller;
import com.devtrack.model.Project;import com.devtrack.repository.ProjectRepository;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import java.util.*;
@RestController @RequestMapping("/api/projects")
public class ProjectController {
 private final ProjectRepository repo;public ProjectController(ProjectRepository r){repo=r;}
 @GetMapping public List<Project> all(){return repo.findAll();}
 @PostMapping public ResponseEntity<?> create(@RequestBody Project p){if(p.name==null||p.name.isBlank())return ResponseEntity.badRequest().body(Map.of("message","Project name is required"));p.id=null;return ResponseEntity.ok(repo.save(p));}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Project p){return repo.findById(id).map(old->{old.name=p.name;old.description=p.description;old.status=p.status;return ResponseEntity.ok(repo.save(old));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
