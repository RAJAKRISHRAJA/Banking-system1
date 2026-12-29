package com.example.sms;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StudentController {
  private final StudentRepository repo;
  public StudentController(StudentRepository repo) { this.repo = repo; }

  @GetMapping public List<Student> all() { return repo.findAll(); }

  @GetMapping("/{id}") public Student one(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
  }

  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Student add(@Valid @RequestBody Student s) {
    s.setId(null);
    return repo.save(s);
  }

  @PutMapping("/{id}") public Student update(@PathVariable Long id, @Valid @RequestBody Student s) {
    one(id);
    s.setId(id);
    return repo.save(s);
  }

  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { repo.delete(one(id)); }

  @ExceptionHandler(DataIntegrityViolationException.class) @ResponseStatus(HttpStatus.CONFLICT)
  public void duplicate() {}
}
