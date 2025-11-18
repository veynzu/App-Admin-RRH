package com.humanmanagement.repository;

import com.humanmanagement.model.Employee;
import com.humanmanagement.model.EmployeeStatus;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmployeeInMemoryRepository implements EmployeeRepository {
    
    private final Map<Long, Employee> employees = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public EmployeeInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }
    
    @Override
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }
    
    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(idGenerator.getAndIncrement());
        }
        employees.put(employee.getId(), employee);
        return employee;
    }
    
    @Override
    public void deleteById(Long id) {
        employees.remove(id);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return employees.values().stream()
                .anyMatch(emp -> emp.getEmail().equalsIgnoreCase(email));
    }
    
    @Override
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return employees.values().stream()
                .anyMatch(emp -> emp.getEmail().equalsIgnoreCase(email) 
                        && !emp.getId().equals(id));
    }
    
    private void initializeSampleData() {
        Employee emp1 = Employee.builder()
                .id(idGenerator.getAndIncrement())
                .name("Andres")
                .lastName("Ruiz")
                .email("andres.ruiz@humanmanagement.com")
                .position("Desarrollador Senior")
                .department("Tecnología")
                .hireDate(LocalDate.of(2020, 1, 15))
                .salary(new BigDecimal("5000000"))
                .phone("+573001234567")
                .status(EmployeeStatus.ACTIVE)
                .build();
        
        Employee emp2 = Employee.builder()
                .id(idGenerator.getAndIncrement())
                .name("Juan Manuel")
                .lastName("Rincon")
                .email("juan.rincon@humanmanagement.com")
                .position("Gerente de RRHH")
                .department("Recursos Humanos")
                .hireDate(LocalDate.of(2019, 3, 10))
                .salary(new BigDecimal("6500000"))
                .phone("+573009876543")
                .status(EmployeeStatus.ACTIVE)
                .build();
        
        Employee emp3 = Employee.builder()
                .id(idGenerator.getAndIncrement())
                .name("Carlos")
                .lastName("Londoño")
                .email("carlos.londono@humanmanagement.com")
                .position("Analista de Sistemas")
                .department("Tecnología")
                .hireDate(LocalDate.of(2021, 6, 1))
                .salary(new BigDecimal("4000000"))
                .phone("+573005551234")
                .status(EmployeeStatus.ACTIVE)
                .build();
        
        employees.put(emp1.getId(), emp1);
        employees.put(emp2.getId(), emp2);
        employees.put(emp3.getId(), emp3);
    }
}

