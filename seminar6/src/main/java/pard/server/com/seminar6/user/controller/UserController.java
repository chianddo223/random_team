package pard.server.com.seminar6.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pard.server.com.seminar6.requestDto.RequestUserDto;
import pard.server.com.seminar6.user.responseDto.ResponseUserDto;
import pard.server.com.seminar6.user.service.UserService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/user")
    public void postUser(@RequestBody RequestUserDto requestUserDto){
        userService.postUser(requestUserDto);
    }

    @GetMapping("/user")
    public List<ResponseUserDto> readUser(@RequestParam String part){
        return userService.readUser(part);
    }

    @PatchMapping("/user{id}")
    public void updateUser(@RequestBody RequestUserDto requestUserDto, @PathVariable int id){
        userService.updateUser(requestUserDto, id);
    }

    @DeleteMapping("/user{id}")
    public void deleteUser(@PathVariable int id){
        userService.deleteUser(id);
    }
}
