package com.nwh.product.service;

import com.nwh.product.entity.YjPrivilegeProduct;
import com.nwh.product.entity.YjPrivilegeProductExample;

import java.util.List;
import com.github.pagehelper.PageInfo;
import com.nwh.framework.util.page.PageQueryModel;

/**
 * YjPrivilegeProductService 接口
 */
public interface YjPrivilegeProductService {

    long countByExample(YjPrivilegeProductExample example);

    int deleteByExample(YjPrivilegeProductExample example);

    int deleteByPrimaryKey(Long id);

    int insert(YjPrivilegeProduct record);

    int insertSelective(YjPrivilegeProduct record);

    List<YjPrivilegeProduct> selectByExample(YjPrivilegeProduct record);

    PageInfo<YjPrivilegeProduct> selectListPageByExample(YjPrivilegeProduct record, PageQueryModel pageQueryModel);

    YjPrivilegeProduct selectByPrimaryKey(Long id);

    int updateByExampleSelective(YjPrivilegeProduct record, YjPrivilegeProductExample example);

    int updateByExample(YjPrivilegeProduct record, YjPrivilegeProductExample example);

    int updateByPrimaryKeySelective(YjPrivilegeProduct record);

    int updateByPrimaryKey(YjPrivilegeProduct record);

    int deleteAndUpdate(List<YjPrivilegeProduct> record);

    int deleteBatch(List<Long> ids);
}