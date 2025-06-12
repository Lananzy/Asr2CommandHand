package com.nwh.ai.config;

import com.nwh.framework.usersecurity.entity.User;
import com.nwh.framework.usersecurity.service.UserLoginErrorService;
import com.nwh.framework.usersecurity.service.UserService;
import com.nwh.framework.util.RSAUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URLDecoder;

/**
 * @author Lenovo
 * @version 1.0
 * @data 2024/1/30 14:02
 * @description
 */
@Component
public class MyLoginFailureHandler implements AuthenticationFailureHandler {

    private static final Integer MAX_ERROR_NUM = 5;

    @Autowired
    private UserLoginErrorService userLoginErrorService;

    @Autowired
    private UserService userService;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException authenticationException) throws IOException, ServletException {


        //账号
        String userName = request.getParameter("j_username");
        userName = URLDecoder.decode(userName);
        userName = RSAUtils.decryptRSADefault(null,userName);//解密
        String errMsg = getErrMsg(userName);

        request.getRequestDispatcher("/login/failure/" + errMsg).forward(request, response);
    }


    private String getErrMsg(String userName) {
        String errMsg = "";
        if (StringUtils.isNotBlank(userName)) {
            User user = userService.selectByUserName(userName);
            if (user == null) {
                errMsg = "账号或密码错误";
                return errMsg;
            }
            if (!user.isAccountNonExpired()) {
                errMsg = "该账号已锁定，请联系管理员解锁";
                return errMsg;
            }

            int num = userLoginErrorService.getErrorCount(userName);
            if (num >= MAX_ERROR_NUM) {
                userService.lockUser(userName);
                errMsg = "该账号今日已经登录失败" + MAX_ERROR_NUM + "次,请明日再尝试登录";
            } else if (num > 0){
                int residueCount = MAX_ERROR_NUM - num;
                errMsg = "账号或密码错误，该账号再登录失败" + residueCount + "次后将被锁定,今日将无法登录";
            } else if (num == 0) {
                errMsg = "账号或密码错误";
            }
        } else {
            errMsg = "账号或密码错误";
        }
        return errMsg;
    }
}
