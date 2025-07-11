package com.nwh.product.dao;

import com.nwh.product.entity.YjPrivilegeProduct;
import com.nwh.product.entity.YjPrivilegeProductExample;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.nwh.framework.util.page.PageInfo;

public interface YjPrivilegeProductMapper {

    List<YjPrivilegeProduct> selectListPageByExample(@Param("example" ) YjPrivilegeProductExample example, @Param("page" ) PageInfo pageInfo);

    long countByExample(YjPrivilegeProductExample example);

    int deleteByExample(YjPrivilegeProductExample example);

    int deleteByPrimaryKey(Long id);

    int insert(YjPrivilegeProduct record);

    int insertSelective(YjPrivilegeProduct record);

    int batchInsert(@Param("list") List<YjPrivilegeProduct> yjPrivilegeProductList);

    List<YjPrivilegeProduct> selectByExample(YjPrivilegeProductExample example);

    YjPrivilegeProduct selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record" ) YjPrivilegeProduct record, @Param("example" ) YjPrivilegeProductExample example);

    int updateByExample(@Param("record" ) YjPrivilegeProduct record, @Param("example" ) YjPrivilegeProductExample example);

    int updateByPrimaryKeySelective(YjPrivilegeProduct record);

    int updateByPrimaryKey(YjPrivilegeProduct record);
}