package com.flower.services;

import com.flower.dtos.UserRes;
import com.flower.entities.User;
import com.flower.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;

    public List<UserRes> findAll() {

        return userRepo.findAll().stream()
                .map(this::toRes)
                .toList();
    }


    public List<UserRes> findAll(boolean isDeleted) {
        return userRepo.findAllByDeletedAtIsNotNull().stream()
                .map(this::toRes)
                .toList();
    }

    private UserRes toRes(User u) {
        return new UserRes(u.getUsername());
    }
}
