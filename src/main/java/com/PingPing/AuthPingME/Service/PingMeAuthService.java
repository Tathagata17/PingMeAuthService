package com.PingPing.AuthPingME.Service;

import com.PingPing.AuthPingME.DAO.pingMeUserDAO;
import com.PingPing.AuthPingME.Dto.LoginRequestDto;
import com.PingPing.AuthPingME.Dto.LoginResponseDto;
import com.PingPing.AuthPingME.Dto.UserExistRequestDto;
import com.PingPing.AuthPingME.Entity.pingmeuser;
import com.PingPing.AuthPingME.Utility.JwtUtility;
import com.PingPing.AuthPingME.Utility.PassGenerator;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PingMeAuthService {

    private final pingMeUserDAO pingmeUserDAO;
    private final PassGenerator passGenerator;
    private final JwtUtility jwt;

    public PingMeAuthService(pingMeUserDAO pingmeUserDAO,
                             PassGenerator passGenerator, JwtUtility jwt) {
        this.pingmeUserDAO = pingmeUserDAO;
        this.passGenerator = passGenerator;
        this.jwt = jwt;
    }

    public boolean registerService(pingmeuser pingmeUser) {

        String UID = UUID.randomUUID().toString();
        pingmeUser.setUID(UID);
        String HashedPassword = passGenerator.HashPassword(pingmeUser.getPassword());
        pingmeUser.setPassword(HashedPassword);

        pingmeuser pg = pingmeUserDAO.save(pingmeUser);
        if (pg != null) return true;
        else return false;
    }

    public LoginResponseDto loginService(LoginRequestDto loginReq) {

        LoginResponseDto login = new LoginResponseDto();
        login.setStatus(false);
        login.setToken(null);
        String HashedPassword = pingmeUserDAO.findPasswordByPhone(loginReq.getPhone());
        boolean status = passGenerator.ComparePassword(loginReq.getPassword(),
                HashedPassword);
        if (status) {
            login.setStatus(true);
            String token = jwt.Generate(loginReq.getPhone());
            login.setToken(token);
            return login;
        }
        return login;
    }

    public boolean getUserExist(UserExistRequestDto phone)
    {
        return pingmeUserDAO.findNameByPhone(phone.getPhone()) != null;
    }
}
