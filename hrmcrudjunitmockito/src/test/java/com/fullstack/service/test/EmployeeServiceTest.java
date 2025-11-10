package com.fullstack.service.test;

import com.fullstack.entity.Employee;
import com.fullstack.repository.EmployeeRepository;
import com.fullstack.service.EmployeeService;
import com.fullstack.service.IEmployeeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Date;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootTest
public class EmployeeServiceTest {

    @InjectMocks
    private EmployeeService employeeService;

    @MockitoBean
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void saveTest() {

        Employee employee = new Employee(121, "SWARA", "LA,CA", 530000, 98830930L, new Date());

        employeeService.save(employee);

        Mockito.verify(employeeRepository, Mockito.times(1)).save(employee);

    }

    @Test
    public void findAllTest() {

        Mockito.when(employeeRepository.findAll()).thenReturn(Stream.of(new Employee(101, "MIHIR", "PUNE, MH", 89000, 9876543210L, new Date()),
                new Employee(102, "POOJA", "MUMBAI, MH", 120000, 9123456789L, new Date()),
                new Employee(103, "ROHAN", "BANGALORE, KA", 95000, 9988776655L, new Date()),
                new Employee(104, "SWARA", "LA, CA", 530000, 9883093030L, new Date()),
                new Employee(105, "AARAV", "NEW YORK, NY", 450000, 9876098760L, new Date())).toList());

        Assertions.assertEquals(5,employeeService.findAll().stream().collect(Collectors.counting()));

    }

    @Test
    public void findByIdTest(){

        Mockito.when(employeeRepository.findById(101L)).thenReturn(Optional.of(new Employee(101, "MIHIR", "PUNE, MH", 89000, 9876543210L, new Date())));

        employeeService.findById(101L);

        Mockito.verify(employeeRepository,Mockito.times(1)).findById(101L);

    }

    @Test
    public void updateTest() {

        Employee employee = new Employee(101, "MIHIR", "PUNE, MH", 89000, 9876543210L, new Date());

        Mockito.when(employeeRepository.findById((long) employee.getEmpId()))
                .thenReturn(Optional.of(employee));

        // when
        employeeService.update(employee.getEmpId(), employee);

        // then
        Mockito.verify(employeeRepository, Mockito.times(1)).findById((long) employee.getEmpId());
        Mockito.verify(employeeRepository, Mockito.times(1)).save(employee);
    }

    @Test
    public void deleteByIdTest() {

        Employee employee = new Employee(101, "MIHIR", "PUNE, MH", 89000, 9876543210L, new Date());

        employeeService.deleteById(employee.getEmpId());

        Mockito.verify(employeeRepository, Mockito.times(1)).deleteById((long) employee.getEmpId());

    }

}
