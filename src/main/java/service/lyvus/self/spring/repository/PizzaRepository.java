package service.lyvus.self.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import service.lyvus.self.spring.entity.Pizza;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
}
