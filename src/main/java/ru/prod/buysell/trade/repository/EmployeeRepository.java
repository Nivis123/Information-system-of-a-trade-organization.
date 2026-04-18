package ru.prod.buysell.trade.repository;

import ru.prod.buysell.trade.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}