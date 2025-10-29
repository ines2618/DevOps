package org.sample.service.authentication.domain;

import org.springframework.stereotype.Service;

import java.util.Optional;
import org.sample.service.authentication.db.User;
import org.sample.service.authentication.db.UsersDB;


@Service
public class AuthenticationService {

    private final UsersDB userDB;

    public AuthenticationService(UsersDB userDB){
        this.userDB = userDB;
    }

    public Optional<User> authenticate(String mail, String password){
        Optional<User> user = this.userDB.getUserByMail(mail);
        if (user.isPresent()){
            if (user.get().getPassword().equals(password)){
                return user;
            }
        }
        return Optional.empty();
    }
}