package pard.server.com.seminar6.user.responseDto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor @Builder
public class ResponseUserDto {
    private int id;
    private String name;
    private int age;
    private String part;
}
