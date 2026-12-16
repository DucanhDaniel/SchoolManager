package com.example.schoolmanager.restservice;

import com.example.schoolmanager.dao.StudentDAO;
import com.example.schoolmanager.entity.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class StudentServiceImplTest {

    private final StudentDAO dao = mock(StudentDAO.class);
    private final StudentServiceImpl service = new StudentServiceImpl(dao);

    @Test
    void findsStudentByStudentId() {
        Student an = new Student("SV01", "An", "Nguyen", "an@example.com", "an", "x", 3.2, 3.1);
        when(dao.findByStudentId("SV01")).thenReturn(an);
        assertEquals(an, service.getStudentByStudentId("SV01"));
    }

    @Test
    void deletingUnknownStudentFails() {
        when(dao.findByStudentId("SV99")).thenReturn(null);
        assertThrows(RuntimeException.class, () -> service.deleteStudent("SV99"));
    }
}
