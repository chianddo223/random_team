package pard.server.com.seminar6.user.service;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pard.server.com.seminar6.requestDto.RequestUserDto;
import pard.server.com.seminar6.user.entity.User;
import pard.server.com.seminar6.user.repository.UserRepo;
import pard.server.com.seminar6.user.responseDto.ResponseUserDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public void postUser(RequestUserDto requestUserDto){
        User user = User.builder()
                .name(requestUserDto.getName())
                .age(requestUserDto.getAge())
                .part(requestUserDto.getPart())
                .build();

        userRepo.save(user);
    }

    public List<ResponseUserDto> readUser(String part){
        if(part.equals("all")){
            List<User> users = userRepo.findAll();

            List<ResponseUserDto> responseUserDtos = users.stream().map(
                    dto -> ResponseUserDto.builder()
                            .name(dto.getName())
                            .age(dto.getAge())
                            .part(dto.getPart())
                            .id(dto.getId())
                            .build()
            ).toList();
            return responseUserDtos;
        }
        List<User> users = userRepo.findAllByPart(part);

        List<ResponseUserDto> responseUserDtos = users.stream().map(
                dto -> ResponseUserDto.builder()
                        .name(dto.getName())
                        .age(dto.getAge())
                        .part(dto.getPart())
                        .id(dto.getId())
                        .build()
                ).toList();
        return responseUserDtos;
    }

    public void updateUser(RequestUserDto requestUserDto, int id){
        User user = userRepo.findById(id).orElseThrow();

        user.apdateUser(requestUserDto);

        userRepo.save(user);
    }

    public void deleteUser(int id){
        User user = userRepo.findById(id).orElseThrow();

        userRepo.deleteById(id);
    }
}
