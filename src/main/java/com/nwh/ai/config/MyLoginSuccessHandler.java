package com.nwh.ai.config;

import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONUtil;
import com.nwh.ai.util.IpUtil;
import com.nwh.framework.usersecurity.entity.Organization;
import com.nwh.framework.usersecurity.entity.Role;
import com.nwh.framework.usersecurity.entity.SysLoginLog;
import com.nwh.framework.usersecurity.entity.User;
import com.nwh.framework.usersecurity.service.*;
import com.nwh.framework.usersecurity.vo.UserVO;
import com.nwh.framework.util.HttpReqUtil;
import com.nwh.framework.util.JwtUtils;
import com.nwh.framework.util.response.ResponseEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.*;

/**
 * @author Lenovo
 * @version 1.0
 * @data 2023/10/23 15:26
 * @description
 */
@Component
public class MyLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UserService userService;

    @Autowired
    private UserLoginErrorService userLoginErrorService;

    @Autowired
    private SysLoginLogService sysLoginLogService;
    @Autowired
    RoleService roleService;

    @Autowired
    OrganizationService organizationService;

    @Value("${globalproperties.project.structure.tree.root}")
    private Long bidPartId;

    private static final JwtUtils jwtUtils = new JwtUtils();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        User user = (User) authentication.getPrincipal();

        //清空之前密码错误记录
        userLoginErrorService.deleteByUserName(user.getUsername());
        userService.unLockUser(user.getUsername());

        //写入登录日志
        insertlogInfo(request, user);
        // 创建一个Cookie，设置其名称、值、路径和最大生存时间
//        Cookie cookie = new Cookie("JSESSIONIDS", jwtUtils.getToken(String.valueOf(user.getId())));
//        cookie.setPath("/");
//        cookie.setMaxAge(2 * 60 * 60);
//        cookie.setHttpOnly(true);

//        // 将Cookie添加到响应中
//        response.addCookie(cookie);
        // 设置响应的内容类型为JSON
        response.setContentType("application/json;charset=UTF-8");
        // 将JSON字符串写入响应体
        response.getWriter().write(JSONUtil.toJsonStr(success(user.getId())));
    }

    private void insertlogInfo(HttpServletRequest request, User user) {
        //登录日志记录
        SysLoginLog sysLoginLog = new SysLoginLog();
        String ip = HttpReqUtil.getIpAddress(request);
        sysLoginLog.setId(IdUtil.getSnowflakeNextId());
        sysLoginLog.setIp(ip);
        //根据ip获取归属地
        //如何ip地址是172.168开头、192.168、0:0开头的都是局域网的，不进行ip解析
        if(ip.contains("172.168") || ip.contains("192.168") ||  ip.contains("0:0") ||  ip.contains("10.0")){
            //表面是内网ip
            sysLoginLog.setInfo("局域网");
        }else{
            String ipRegion = null;
            try {
                ipRegion = IpUtil.getIpRegion(ip);
                sysLoginLog.setInfo(ipRegion);
            } catch (Exception e) {
            }
        }
        sysLoginLog.setUserId(String.valueOf(user.getId()));
        sysLoginLog.setUserName(user.getName());
        sysLoginLog.setLogDate(new Date());
        sysLoginLog.setEquipment(HttpReqUtil.getFromMobileRule(request));
        //获取mac和计算机名称
        //MAC地址
        String MacAddress = "";
        //计算机名
        String ComputerName = "";

        if (null != request.getCookies()) {
            for (int i = 0; i < request.getCookies().length; i++) {
                Cookie ck = request.getCookies()[i];
                if ("MacAddress".equals(ck.getName())) {
                    MacAddress = ck.getValue();
                }
                if ("ComputerName".equals(ck.getName())) {
                    ComputerName = ck.getValue();
                }
            }
        }
        sysLoginLog.setMacAddress(MacAddress);
        sysLoginLog.setComputerName(ComputerName);
        //sysLoginLogService.insert(sysLoginLog);
    }


    public ResponseEntity<UserVO> success(Long suerId) {
        ResponseEntity<UserVO> result = new ResponseEntity<UserVO>();
        User user = userService.selectByPrimaryKey(suerId);
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        List<Role> roleList = roleService.selectByUserId(user.getId());
        userVO.setRoleList(roleList);

        List<Organization> organizationList = organizationService.selectByUserId(user.getId());
        userVO.setOrganizationList(organizationList);

        Map<Long, Long> map = new HashMap<>();
        if (bidPartId != null) {
            for (Organization organization : organizationList) {
                String[] treePathIds = organization.getTreePathId().split(",");
                for (int i = 0; i < treePathIds.length; i++) {
                    if (treePathIds[i].equals(bidPartId.toString())) {
                        if (i + 1 < treePathIds.length) {
                            map.put(Long.valueOf(treePathIds[i + 1]), Long.valueOf(treePathIds[i + 1]));
                            break;
                        }
                    }
                }
            }
        }
        List<Long> orgIds = new ArrayList<>(map.keySet());
        if (CollectionUtils.isNotEmpty(orgIds)) {
            userVO.setOrganizationBidIds(orgIds);
        }
//        for(Long sectionId: map.keySet()){
//            userVO.getOrganizationBidIds().add(sectionId);
//        }


        result.setCode("1");
        result.setData(userVO);
        return result;
    }


}
