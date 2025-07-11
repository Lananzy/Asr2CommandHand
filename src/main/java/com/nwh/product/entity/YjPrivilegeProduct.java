package com.nwh.product.entity;

import com.nwh.framework.pk.annotations.PK;
import lombok.Data;
import javax.validation.constraints.NotNull;
import com.nwh.framework.validation.groups.New;
import com.nwh.framework.validation.groups.Update;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;

/**
 * 产品表
 */
@PK(tableName = "YjPrivilegeProduct", field = "id")
@Data
public class YjPrivilegeProduct implements Serializable {

    private static final long serialVersionUID = 1L;
    
    /**  */
    private Long id;
    /** 编码 */
    private String code;
    /** 仅限名称 */
    private String name;
    /** 描述 */
    private String description;
    /** 父级id */
    private Long parentId;
    /** 顺序号 */
    private Long sortNo;
    /** 是否判断权限 */
    private Integer checkPermission;
    /** 是否是菜单 */
    private Integer memu;
    /** 菜单图标 */
    private String iconClass;
    /**  */
    private String memo;
    /**  */
    private Long treeLevel;
    /**  */
    private Integer deleteFlag;
    /** 路由url */
    private String routingUrl;
    /** 显示方式 */
    private String displayState;
    /** 显示位置 */
    private String displayLocation;
    /** 基础服务数据 */
    private String basicServiceData;
    /** 容器id */
    private String containerInfo;
    /** 匹配规则 */
    private String activeRule;
    /** 基座初始数据 */
    private String props;
    /** 沙盒 */
    private Long sandbox;
    /**  */
    private String excludeAsset;
    /** 预加载状态 */
    private Long preLoad;
    /**  */
    private String activeRule2;
    /**  */
    private String memo2;
    /**  */
    private String memo3;
    /** idPath */
    private String idPath;
    /** inject_token(前端使用) */
    private Integer injectToken;
    /** 自定义模块 */
    private String commonModule;
    /**  */
    private String projectCode;
}