package az.developia.java21SelcanLibrarian.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import az.developia.java21SelcanLibrarian.entity.StudentEntity;
import az.developia.java21SelcanLibrarian.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<StudentEntity> register(@RequestBody StudentEntity s) {
        return ResponseEntity.ok(service.register(s));
    }

    @PostMapping("/login")
    public ResponseEntity<StudentEntity> login(@RequestBody StudentEntity s) {
        return ResponseEntity.ok(service.login(s.getEmail(), s.getPassword()));
    }

    @GetMapping
    public ResponseEntity<List<StudentEntity>> all() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> one(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentEntity> update(@PathVariable Long id, @RequestBody StudentEntity s) {
        return ResponseEntity.ok(service.update(id, s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
