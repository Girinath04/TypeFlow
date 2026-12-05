package com.typeflow.typeflow.service;

import com.zc.component.users.ZCUser;
import com.zc.component.ZCUserDetail;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    public Long getCurrentUserId() {

        try {
            ZCUserDetail user =
                    ZCUser.getInstance().getCurrentUser();

            if (user == null || user.getUserId() == null) {
                throw new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Login required"
                );
            }

            return user.getUserId();

        } catch (ResponseStatusException e) {
            throw e;

        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Unable to authenticate user",
                    e
            );
        }
    }
}