package org.example.ptit_cntt1_it211_session12_ex4.service;

import org.example.ptit_cntt1_it211_session12_ex4.exception.StudentNotFoundException;
import org.example.ptit_cntt1_it211_session12_ex4.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(3);

    public StudentService() {
        students.put(1L, new Student(1L, "SV001", "Nguyen Van A", "Information Technology", 3.2));
        students.put(2L, new Student(2L, "SV002", "Tran Thi B", "Software Engineering", 3.6));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Student findById(Long id) {
        Student student = students.get(id);
        if (student == null) {
            logger.warn("StudentNotFoundException will be thrown for id={}", id);
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    public Student create(Student student) {
        Long id = idGenerator.getAndIncrement();
        student.setId(id);
        students.put(id, student);
        return student;
    }

    public Student update(Long id, Student student) {
        if (!students.containsKey(id)) {
            logger.warn("StudentNotFoundException will be thrown for id={}", id);
            throw new StudentNotFoundException(id);
        }
        student.setId(id);
        students.put(id, student);
        return student;
    }

    public void delete(Long id) {
        Student removed = students.remove(id);
        if (removed == null) {
            logger.warn("StudentNotFoundException will be thrown for id={}", id);
            throw new StudentNotFoundException(id);
        }
    }
}
