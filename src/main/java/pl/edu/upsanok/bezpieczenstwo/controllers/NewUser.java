package pl.edu.upsanok.bezpieczenstwo.controllers;

import lombok.Builder;

@Builder
public record NewUser(String username, String password) {
}
