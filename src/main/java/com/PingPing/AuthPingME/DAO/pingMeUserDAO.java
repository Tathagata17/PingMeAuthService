package com.PingPing.AuthPingME.DAO;


import com.PingPing.AuthPingME.Entity.pingmeuser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface pingMeUserDAO extends JpaRepository<pingmeuser,String> {

    // Query to get password by phone number
    @Query("SELECT p.password FROM pingmeuser p WHERE p.phone = :phone")
    String findPasswordByPhone(@Param("phone") String phone);

    @Query("SELECT p.name FROM pingmeuser p WHERE p.phone=:phone")
    String findNameByPhone(@Param("phone") String phone);

}