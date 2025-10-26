package pard.server.com.seminar6.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pard.server.com.seminar6.user.entity.User;
import pard.server.com.seminar6.user.responseDto.ResponseUserDto;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer>{
    List<User> findAllByPart(String part);
}
