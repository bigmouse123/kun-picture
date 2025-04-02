package com.jiankun.kunpicturebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jiankun.kunpicturebackend.model.dto.user.UserLoginRequest;
import com.jiankun.kunpicturebackend.model.dto.user.UserQueryRequest;
import com.jiankun.kunpicturebackend.model.dto.user.UserRegisterRequest;
import com.jiankun.kunpicturebackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jiankun.kunpicturebackend.model.vo.LoginUserVO;
import com.jiankun.kunpicturebackend.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author a1595
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2025-03-23 11:45:56
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userRegisterRequest 用户注册信息
     * @return 新用户 id
     */
    long userRegister(UserRegisterRequest userRegisterRequest);

    /**
     * 用户登录
     *
     * @param userLoginRequest 用户登录信息
     * @param request          携带登录后的user
     * @return 脱敏后的用户数据
     */
    LoginUserVO userLogin(UserLoginRequest userLoginRequest, HttpServletRequest request);

    /**
     * 加密
     *
     * @param userPassword 用户密码
     * @return 加密后的密码
     */
    String getEncryptPassword(String userPassword);

    /**
     * 得到当前登录用户
     *
     * @param request 携带登录中的user
     * @return 当前登录用户
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 获得脱敏后的用户登录信息
     *
     * @param user 用户信息
     * @return 脱敏后的登录用户信息
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 获得脱敏后的用户信息
     *
     * @param user 用户信息
     * @return 脱敏后的用户信息
     */
    UserVO getUserVO(User user);

    /**
     * 获得脱敏后的用户信息列表
     *
     * @param userList 用户信息列表
     * @return 脱敏后的用户信息列表
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 用户登录注销
     *
     * @param request 携带登录中的user
     * @return boolean
     */
    Boolean userLogout(HttpServletRequest request);

    /**
     * 获取查询条件
     *
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * 是否为管理员
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);
}
