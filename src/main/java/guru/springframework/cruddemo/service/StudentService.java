package guru.springframework.cruddemo.service;

import guru.springframework.cruddemo.dto.request.StudentCreateRequest;
import guru.springframework.cruddemo.dto.response.StudentResponseDto;

public interface StudentService {

    StudentResponseDto create(StudentCreateRequest request);

    StudentResponseDto findById(Long id);

}
