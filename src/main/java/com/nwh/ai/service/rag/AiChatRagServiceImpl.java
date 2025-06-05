package com.nwh.ai.service.rag;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.nwh.ai.dao.AiChatRagMapper;
import com.nwh.ai.entity.AiChatRag;
import com.nwh.ai.entity.AiChatRagExample;
import com.nwh.framework.base.BaseService;
import com.nwh.framework.util.page.OperatorEnum;
import com.nwh.framework.util.page.PageQueryModel;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.util.List;

/**
* AiChatRagService实现
* Created by lhb on 2025/6/5.
*/
@Service
@Transactional(rollbackFor = Exception.class)
public class AiChatRagServiceImpl extends BaseService implements AiChatRagService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AiChatRagServiceImpl.class);

    @Autowired
    AiChatRagMapper aiChatRagMapper;

    public long countByExample(AiChatRagExample example){
        return aiChatRagMapper.countByExample(example);
    }

    public int deleteByExample(AiChatRagExample example){
        return aiChatRagMapper.deleteByExample(example);
    }

    public int deleteByPrimaryKey(String id){
        return aiChatRagMapper.deleteByPrimaryKey(id);
    }

    public int insert(AiChatRag record){
        return aiChatRagMapper.insert(record);
    }

    public int insertSelective(AiChatRag record){
        return aiChatRagMapper.insertSelective(record);
    }

    public List<AiChatRag> selectByExample(AiChatRag record){
    AiChatRagExample example = buildExample(record);
        return aiChatRagMapper.selectByExample(example);
    }

    public PageInfo<AiChatRag> selectListPageByExample(AiChatRag record, PageQueryModel pageQueryModel){
        AiChatRagExample example = buildExample(record, pageQueryModel);
        example.setOrderByClause(pageQueryModel.getOrderBy());
        PageHelper.startPage(pageQueryModel.getPageNum(),pageQueryModel.getPageSize());
        PageInfo<AiChatRag> pageInfo = new PageInfo<>(aiChatRagMapper.selectByExample(example));
        return pageInfo;
    }

    public AiChatRag selectByPrimaryKey(String id){
        return aiChatRagMapper.selectByPrimaryKey(id);
    }

    public int updateByExampleSelective(AiChatRag record, AiChatRagExample example){
        return aiChatRagMapper.updateByExampleSelective(record,example);
    }

    public int updateByExample(AiChatRag record, AiChatRagExample example){
        return aiChatRagMapper.updateByExample(record,example);
    }

    public int updateByPrimaryKeySelective(AiChatRag record){
        return aiChatRagMapper.updateByPrimaryKeySelective(record);
    }

    public int updateByPrimaryKey(AiChatRag record){
        return aiChatRagMapper.updateByPrimaryKey(record);
    }

    private AiChatRagExample buildExample(AiChatRag record) {
        AiChatRagExample example = new AiChatRagExample();
        AiChatRagExample.Criteria criteria = example.createCriteria();
        // 查询参数

         if(StringUtils.isNotBlank(record.getId())) { 
	   criteria.andIdEqualTo(record.getId()); 
	 }  
	 if(StringUtils.isNotBlank(record.getType())) { 
	   criteria.andTypeEqualTo(record.getType()); 
	 }  
	 if(StringUtils.isNotBlank(record.getFileId())) { 
	   criteria.andFileIdEqualTo(record.getFileId()); 
	 }  
	 if(StringUtils.isNotBlank(record.getFilePath())) { 
	   criteria.andFilePathEqualTo(record.getFilePath()); 
	 }  

        return example;
    }

    public AiChatRagExample buildExample(AiChatRag record, PageQueryModel pageQueryModel) {
        AiChatRagExample example = buildExample(record);
        AiChatRagExample.Criteria criteria = example.getOredCriteria().get(0);
        example.setOrderByClause(pageQueryModel.getOrderBy());
        // todo ......
        if(StringUtils.isNotEmpty(pageQueryModel.getConditionJson())){
            List<PageQueryModel.ConditionModel> conditionModelList = JSON.parseArray(pageQueryModel.getConditionJson(),PageQueryModel.ConditionModel.class);
            boolean isOR = false;
            int nOR = 1;
            for(PageQueryModel.ConditionModel conditionModel : conditionModelList){
                if(conditionModel.getOperator().equals(OperatorEnum.OR)){
                    AiChatRagExample.Criteria criteriaOR = example.or();
                    isOR = true;
                    nOR++;
                }else if(isOR){
                    Method method = ReflectionUtils.findMethod(AiChatRagExample.Criteria.class,conditionModel.getConditionMethodName());
                    ReflectionUtils.invokeMethod(method,example.getOredCriteria().get(nOR));
                }else{
                    Method method = ReflectionUtils.findMethod(AiChatRagExample.Criteria.class,conditionModel.getConditionMethodName());
                    ReflectionUtils.invokeMethod(method,criteria);
                }
            }
        }
        return example;
    }



}