package az.developia.java21SelcanLibrarian.service;

import java.util.List;
import org.springframework.stereotype.Service;
import az.developia.java21SelcanLibrarian.entity.StudentEntity;
import az.developia.java21SelcanLibrarian.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentEntity register(StudentEntity s) {
        return repo.save(s);
    }

    public StudentEntity login(String email, String password) {
        StudentEntity s = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email tapılmadı"));
        if (!s.getPassword().equals(password)) {
            throw new RuntimeException("Şifrə yanlışdır");
        }
        return s;
    }

    public List<StudentEntity> findAll() {
        return repo.findAll();
    }

    public StudentEntity findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student tapılmadı"));
    }

    public StudentEntity update(Long id, StudentEntity incoming) {
        StudentEntity s = findById(id);
        s.setFullName(incoming.getFullName());
        s.setAge(incoming.getAge());
        s.setPhone(incoming.getPhone());
        s.setEmail(incoming.getEmail());
        s.setPassword(incoming.getPassword());
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
