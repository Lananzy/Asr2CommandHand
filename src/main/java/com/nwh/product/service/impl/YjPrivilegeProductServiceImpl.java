package com.nwh.product.service.impl;

import com.nwh.product.entity.YjPrivilegeProduct;
import com.nwh.product.entity.YjPrivilegeProductExample;
import com.nwh.product.dao.YjPrivilegeProductMapper;
import com.nwh.product.service.YjPrivilegeProductService;

import com.alibaba.fastjson.JSON;
import com.nwh.framework.base.BaseService;
import com.nwh.framework.util.page.OperatorEnum;
import com.nwh.framework.util.page.PageQueryModel;
import java.lang.reflect.Method;
import java.util.List;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.ReflectionUtils;
import javax.annotation.Resource;
import java.io.InputStream;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
/**
* YjPrivilegeProductService实现
*/
@Service
@Transactional(rollbackFor = Exception.class)
public class YjPrivilegeProductServiceImpl extends BaseService implements YjPrivilegeProductService {

    private static final Logger LOGGER = LoggerFactory.getLogger(YjPrivilegeProductServiceImpl.class);

    @Resource
    private YjPrivilegeProductMapper yjPrivilegeProductMapper;

    public long countByExample(YjPrivilegeProductExample example){
        return yjPrivilegeProductMapper.countByExample(example);
    }

    public int deleteByExample(YjPrivilegeProductExample example){
        return yjPrivilegeProductMapper.deleteByExample(example);
    }

    public int deleteByPrimaryKey(Long id){
        return yjPrivilegeProductMapper.deleteByPrimaryKey(id);
    }

    public int insert(YjPrivilegeProduct record){
        return yjPrivilegeProductMapper.insert(record);
    }

    public int insertSelective(YjPrivilegeProduct record){
        return yjPrivilegeProductMapper.insertSelective(record);
    }

    public int deleteAndUpdate(List<YjPrivilegeProduct> record){
            List<Long> ids= record.stream()
                        .map(YjPrivilegeProduct::getId).collect(Collectors.toList());
            if(ids.size()==0)
                  return 0;
            YjPrivilegeProductExample example = new YjPrivilegeProductExample();
            YjPrivilegeProductExample.Criteria criteria = example.createCriteria();
            criteria.andIdIn(ids);
            yjPrivilegeProductMapper.deleteByExample(example);
            return yjPrivilegeProductMapper.batchInsert(record);
    }
    public int deleteBatch(List<Long> ids){
            if(ids.size()==0)
                  return 0;
            YjPrivilegeProductExample example = new YjPrivilegeProductExample();
            YjPrivilegeProductExample.Criteria criteria = example.createCriteria();
            criteria.andIdIn(ids);
            return yjPrivilegeProductMapper.deleteByExample(example);
    }

    public List<YjPrivilegeProduct> selectByExample(YjPrivilegeProduct record){
    YjPrivilegeProductExample example = buildExample(record);
        return yjPrivilegeProductMapper.selectByExample(example);
    }

    public PageInfo<YjPrivilegeProduct> selectListPageByExample(YjPrivilegeProduct record, PageQueryModel pageQueryModel){
        YjPrivilegeProductExample example = buildExample(record, pageQueryModel);
        example.setOrderByClause(pageQueryModel.getOrderBy());
        PageHelper.startPage(pageQueryModel.getPageNum(),pageQueryModel.getPageSize());
        PageInfo<YjPrivilegeProduct> pageInfo = new PageInfo<>(yjPrivilegeProductMapper.selectByExample(example));
        return pageInfo;
    }

    public YjPrivilegeProduct selectByPrimaryKey(Long id){
        return yjPrivilegeProductMapper.selectByPrimaryKey(id);
    }

    public int updateByExampleSelective(YjPrivilegeProduct record, YjPrivilegeProductExample example){
        return yjPrivilegeProductMapper.updateByExampleSelective(record,example);
    }

    public int updateByExample(YjPrivilegeProduct record, YjPrivilegeProductExample example){
        return yjPrivilegeProductMapper.updateByExample(record,example);
    }

    public int updateByPrimaryKeySelective(YjPrivilegeProduct record){
        return yjPrivilegeProductMapper.updateByPrimaryKeySelective(record);
    }

    public int updateByPrimaryKey(YjPrivilegeProduct record){
        return yjPrivilegeProductMapper.updateByPrimaryKey(record);
    }

    private YjPrivilegeProductExample buildExample(YjPrivilegeProduct record) {
        YjPrivilegeProductExample example = new YjPrivilegeProductExample();
        YjPrivilegeProductExample.Criteria criteria = example.createCriteria();
        // 查询参数
    if (record.getId()!= null) {
    criteria.andIdEqualTo(record.getId());
    }
    if (StringUtils.isNotBlank(record.getCode())) {
    criteria.andCodeEqualTo(record.getCode());
    }
    if (StringUtils.isNotBlank(record.getName())) {
    criteria.andNameEqualTo(record.getName());
    }
    if (StringUtils.isNotBlank(record.getDescription())) {
    criteria.andDescriptionEqualTo(record.getDescription());
    }
    if (record.getParentId()!= null) {
    criteria.andParentIdEqualTo(record.getParentId());
    }
    if (record.getSortNo()!= null) {
    criteria.andSortNoEqualTo(record.getSortNo());
    }
    if (record.getCheckPermission()!= null) {
    criteria.andCheckPermissionEqualTo(record.getCheckPermission());
    }
    if (record.getMemu()!= null) {
    criteria.andMemuEqualTo(record.getMemu());
    }
    if (StringUtils.isNotBlank(record.getIconClass())) {
    criteria.andIconClassEqualTo(record.getIconClass());
    }
    if (StringUtils.isNotBlank(record.getMemo())) {
    criteria.andMemoEqualTo(record.getMemo());
    }
    if (record.getTreeLevel()!= null) {
    criteria.andTreeLevelEqualTo(record.getTreeLevel());
    }
    if (record.getDeleteFlag()!= null) {
    criteria.andDeleteFlagEqualTo(record.getDeleteFlag());
    }
    if (StringUtils.isNotBlank(record.getRoutingUrl())) {
    criteria.andRoutingUrlEqualTo(record.getRoutingUrl());
    }
    if (StringUtils.isNotBlank(record.getDisplayState())) {
    criteria.andDisplayStateEqualTo(record.getDisplayState());
    }
    if (StringUtils.isNotBlank(record.getDisplayLocation())) {
    criteria.andDisplayLocationEqualTo(record.getDisplayLocation());
    }
    if (StringUtils.isNotBlank(record.getBasicServiceData())) {
    criteria.andBasicServiceDataEqualTo(record.getBasicServiceData());
    }
    if (StringUtils.isNotBlank(record.getContainerInfo())) {
    criteria.andContainerInfoEqualTo(record.getContainerInfo());
    }
    if (StringUtils.isNotBlank(record.getActiveRule())) {
    criteria.andActiveRuleEqualTo(record.getActiveRule());
    }
    if (StringUtils.isNotBlank(record.getProps())) {
    criteria.andPropsEqualTo(record.getProps());
    }
    if (record.getSandbox()!= null) {
    criteria.andSandboxEqualTo(record.getSandbox());
    }
    if (StringUtils.isNotBlank(record.getExcludeAsset())) {
    criteria.andExcludeAssetEqualTo(record.getExcludeAsset());
    }
    if (record.getPreLoad()!= null) {
    criteria.andPreLoadEqualTo(record.getPreLoad());
    }
    if (StringUtils.isNotBlank(record.getActiveRule2())) {
    criteria.andActiveRule2EqualTo(record.getActiveRule2());
    }
    if (StringUtils.isNotBlank(record.getMemo2())) {
    criteria.andMemo2EqualTo(record.getMemo2());
    }
    if (StringUtils.isNotBlank(record.getMemo3())) {
    criteria.andMemo3EqualTo(record.getMemo3());
    }
    if (StringUtils.isNotBlank(record.getIdPath())) {
    criteria.andIdPathEqualTo(record.getIdPath());
    }
    if (record.getInjectToken()!= null) {
    criteria.andInjectTokenEqualTo(record.getInjectToken());
    }
    if (StringUtils.isNotBlank(record.getCommonModule())) {
    criteria.andCommonModuleEqualTo(record.getCommonModule());
    }
    if (StringUtils.isNotBlank(record.getProjectCode())) {
    criteria.andProjectCodeEqualTo(record.getProjectCode());
    }
        return example;
    }

    public YjPrivilegeProductExample buildExample(YjPrivilegeProduct record, PageQueryModel pageQueryModel) {
        YjPrivilegeProductExample example = buildExample(record);
        YjPrivilegeProductExample.Criteria criteria = example.getOredCriteria().get(0);
        example.setOrderByClause(pageQueryModel.getOrderBy());
        if(StringUtils.isNotEmpty(pageQueryModel.getConditionJson())){
            List<PageQueryModel.ConditionModel> conditionModelList = JSON.parseArray(pageQueryModel.getConditionJson(),PageQueryModel.ConditionModel.class);
            boolean isOR = false;
            int nOR = 1;
            for(PageQueryModel.ConditionModel conditionModel : conditionModelList){
                if(conditionModel.getOperator().equals(OperatorEnum.OR)){
                    YjPrivilegeProductExample.Criteria criteriaOR = example.or();
                    isOR = true;
                    nOR++;
                }else if(isOR){
                    Method method = ReflectionUtils.findMethod(YjPrivilegeProductExample.Criteria.class,conditionModel.getConditionMethodName());
                    ReflectionUtils.invokeMethod(method,example.getOredCriteria().get(nOR));
                }else{
                    Method method = ReflectionUtils.findMethod(YjPrivilegeProductExample.Criteria.class,conditionModel.getConditionMethodName());
                    ReflectionUtils.invokeMethod(method,criteria);
                }
            }
        }
        return example;
    }
}