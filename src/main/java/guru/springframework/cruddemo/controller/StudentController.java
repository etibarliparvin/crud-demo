package guru.springframework.cruddemo.controller;

import guru.springframework.cruddemo.dto.request.StudentCreateRequest;
import guru.springframework.cruddemo.dto.response.StudentResponseDto;
import guru.springframework.cruddemo.service.StudentService;
import guru.springframework.cruddemo.service.impl.StudentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    @Autowired
    private  StudentService service;

    @PostMapping
    public StudentResponseDto create(@RequestBody StudentCreateRequest request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public StudentResponseDto findById(@PathVariable Long id) {
        return service.findById(id);
    }

}
