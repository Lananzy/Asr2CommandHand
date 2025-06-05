
package com.nwh.ai.service.rag;

import com.github.pagehelper.PageInfo;
import com.nwh.ai.entity.AiChatRag;
import com.nwh.ai.entity.AiChatRagExample;
import com.nwh.framework.util.page.PageQueryModel;

import java.util.List;

/**
* AiChatRagService接口
* Created by lhb on 2025/6/5.
*/
public interface AiChatRagService  {

    long countByExample(AiChatRagExample example);

    int deleteByExample(AiChatRagExample example);

    int deleteByPrimaryKey(String id);

    int insert(AiChatRag record);

    int insertSelective(AiChatRag record);

    List<AiChatRag> selectByExample(AiChatRag record);

    PageInfo<AiChatRag> selectListPageByExample(AiChatRag record, PageQueryModel pageQueryModel);

    AiChatRag selectByPrimaryKey(String id);

    int updateByExampleSelective(AiChatRag record, AiChatRagExample example);

    int updateByExample(AiChatRag record, AiChatRagExample example);

    int updateByPrimaryKeySelective(AiChatRag record);

    int updateByPrimaryKey(AiChatRag record);

}