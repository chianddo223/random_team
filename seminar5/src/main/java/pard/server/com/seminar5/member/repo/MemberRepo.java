package pard.server.com.seminar5.member.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pard.server.com.seminar5.member.domain.Member;

import java.util.Optional;

public interface MemberRepo extends JpaRepository<Member, Long> {
    Optional<Member> findByEmail(String email);
}
