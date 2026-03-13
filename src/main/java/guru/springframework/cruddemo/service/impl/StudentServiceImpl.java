package guru.springframework.cruddemo.service.impl;

import guru.springframework.cruddemo.dto.request.StudentCreateRequest;
import guru.springframework.cruddemo.dto.response.StudentResponseDto;
import guru.springframework.cruddemo.entity.Student;
import guru.springframework.cruddemo.respository.StudentRepository;
import guru.springframework.cruddemo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    @Override
    public StudentResponseDto create(StudentCreateRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setSurname(request.getSurname());
        student.setPin(request.getPin());

        Student save = repository.save(student);
        System.out.println("We saved data successfully: " + save);

        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(save.getName());
        responseDto.setSurname(save.getSurname());

        return responseDto;
    }

    @Override
    public StudentResponseDto findById(Long id) {
        Optional<Student> foundStudent = repository.findById(id);
        Student student = foundStudent.get();

        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(student.getName());
        responseDto.setSurname(student.getSurname());

        return responseDto;
    }

}
