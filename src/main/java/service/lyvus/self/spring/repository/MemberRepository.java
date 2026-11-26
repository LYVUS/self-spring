package service.lyvus.self.spring.repository;

import service.lyvus.self.spring.entity.Member;
import org.springframework.data.repository.CrudRepository;

public interface MemberRepository extends CrudRepository<Member, Long> {
}
