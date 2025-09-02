package com.PingPing.AuthPingME.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-args constructor
@AllArgsConstructor // Generates an all-args constructor
public class pingmeuser {

    @Id
    String UID;
    String name;
    String email;
    String phone;
    String password;
}
