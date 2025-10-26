package pard.server.com.seminar6.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pard.server.com.seminar6.requestDto.RequestUserDto;

@Entity @Getter
@AllArgsConstructor @NoArgsConstructor @Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int age;
    private String part;

    public void apdateUser(RequestUserDto requestUserDto){
        this.name = requestUserDto.getName();
        this.age = requestUserDto.getAge();
        this.part = requestUserDto.getPart();
    }
}
