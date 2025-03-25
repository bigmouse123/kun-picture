package com.jiankun.kunpicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/3/23 12:11
 */
@Data
public class UserRegisterRequest implements Serializable {


    private static final long serialVersionUID = 378843265147201375L;
    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;

    /**
     * 确认密码
     */
    private String checkPassword;
}

