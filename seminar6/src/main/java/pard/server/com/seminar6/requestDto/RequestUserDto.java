package pard.server.com.seminar6.requestDto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class RequestUserDto {
    private String name;
    private int age;
    private String part;
}
