package com.example.shopapp.services.token;

import com.example.shopapp.models.Token;
import com.example.shopapp.models.User;
import org.springframework.stereotype.Service;

@Service
public interface ITokenService {
    Token addToken(User user, String token, boolean isMobileDevice);
    Token refreshToken(String refreshToken, User user) throws Exception;
}
