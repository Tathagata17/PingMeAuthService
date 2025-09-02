package com.PingPing.AuthPingME.Controller;

import com.PingPing.AuthPingME.Dto.LoginRequestDto;
import com.PingPing.AuthPingME.Dto.LoginResponseDto;
import com.PingPing.AuthPingME.Dto.UserExistRequestDto;
import com.PingPing.AuthPingME.Entity.pingmeuser;
import com.PingPing.AuthPingME.Service.PingMeAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class pingMeAuthController {

    private final PingMeAuthService pingMeAuthService;

    public pingMeAuthController(PingMeAuthService pingMeAuthService) {
        this.pingMeAuthService = pingMeAuthService;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<pingmeuser> register(@RequestBody pingmeuser pingmeUser) {
        System.out.println("enter here");
        if (pingMeAuthService.registerService(pingmeUser))
            return new ResponseEntity<>(HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginReq) {
        LoginResponseDto login = pingMeAuthService.loginService(loginReq);
        if (login.isStatus())
            return new ResponseEntity<LoginResponseDto>(login, HttpStatus.OK);
        else
            return new ResponseEntity<>(login, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/auth/getuserexist")
    public ResponseEntity<Boolean> GetUserExist(@RequestBody UserExistRequestDto phone) {
        if (pingMeAuthService.getUserExist(phone)) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(false, HttpStatus.NOT_FOUND);
        }
    }


}
