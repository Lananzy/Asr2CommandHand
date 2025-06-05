package com.nwh.ai.dao;

import com.nwh.ai.entity.AiChatRag;
import com.nwh.ai.entity.AiChatRagExample;
import com.nwh.framework.util.page.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
public interface AiChatRagMapper {
     List<AiChatRag>  selectListPageByExample(@Param("example") AiChatRagExample example, @Param("page") PageInfo pageInfo); 
    long countByExample(AiChatRagExample example);

    int deleteByExample(AiChatRagExample example);

    int deleteByPrimaryKey(String id);

    int insert(AiChatRag record);

    int insertSelective(AiChatRag record);

    List<AiChatRag> selectByExampleWithBLOBs(AiChatRagExample example);

    List<AiChatRag> selectByExample(AiChatRagExample example);

    AiChatRag selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") AiChatRag record, @Param("example") AiChatRagExample example);

    int updateByExampleWithBLOBs(@Param("record") AiChatRag record, @Param("example") AiChatRagExample example);

    int updateByExample(@Param("record") AiChatRag record, @Param("example") AiChatRagExample example);

    int updateByPrimaryKeySelective(AiChatRag record);

    int updateByPrimaryKeyWithBLOBs(AiChatRag record);

    int updateByPrimaryKey(AiChatRag record);
}
