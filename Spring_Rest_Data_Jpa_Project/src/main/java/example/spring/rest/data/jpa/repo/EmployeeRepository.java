package example.spring.rest.data.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import example.spring.rest.data.jpa.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
