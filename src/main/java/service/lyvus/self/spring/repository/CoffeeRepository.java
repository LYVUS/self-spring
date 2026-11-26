package service.lyvus.self.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import service.lyvus.self.spring.entity.Coffee;

public interface CoffeeRepository extends JpaRepository<Coffee, Long> {
}
