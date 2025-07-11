package com.nwh.product.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class YjPrivilegeProductExample implements Serializable {

    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    private static final long serialVersionUID = 1L;

    public YjPrivilegeProductExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria implements Serializable {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        // 根据实体类属性生成对应的条件方法
    public Criteria andIdIsNull() {
        addCriterion("id is null");
        return (Criteria) this;
    }

    public Criteria andIdIsNotNull() {
        addCriterion("id is not null");
        return (Criteria) this;
    }

    public Criteria andIdEqualTo(Long value) {
        addCriterion("id =", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdNotEqualTo(Long value) {
        addCriterion("id <>", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdGreaterThan(Long value) {
        addCriterion("id >", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdGreaterThanOrEqualTo(Long value) {
        addCriterion("id >=", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdLessThan(Long value) {
        addCriterion("id <", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdLessThanOrEqualTo(Long value) {
        addCriterion("id <=", value, "id");
        return (Criteria) this;
    }

    public Criteria andIdIn(List<Long> values) {
        addCriterion("id in", values, "id");
        return (Criteria) this;
    }

    public Criteria andIdNotIn(List<Long> values) {
        addCriterion("id not in", values, "id");
        return (Criteria) this;
    }

    public Criteria andIdBetween(Long value1, Long value2) {
        addCriterion("id between", value1, value2, "id");
        return (Criteria) this;
    }

    public Criteria andIdNotBetween(Long value1, Long value2) {
        addCriterion("id not between", value1, value2, "id");
        return (Criteria) this;
    }
    public Criteria andCodeIsNull() {
        addCriterion("code is null");
        return (Criteria) this;
    }

    public Criteria andCodeIsNotNull() {
        addCriterion("code is not null");
        return (Criteria) this;
    }

    public Criteria andCodeEqualTo(String value) {
        addCriterion("code =", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeNotEqualTo(String value) {
        addCriterion("code <>", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeGreaterThan(String value) {
        addCriterion("code >", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeGreaterThanOrEqualTo(String value) {
        addCriterion("code >=", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeLessThan(String value) {
        addCriterion("code <", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeLessThanOrEqualTo(String value) {
        addCriterion("code <=", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeIn(List<String> values) {
        addCriterion("code in", values, "code");
        return (Criteria) this;
    }

    public Criteria andCodeNotIn(List<String> values) {
        addCriterion("code not in", values, "code");
        return (Criteria) this;
    }

    public Criteria andCodeBetween(String value1, String value2) {
        addCriterion("code between", value1, value2, "code");
        return (Criteria) this;
    }

    public Criteria andCodeNotBetween(String value1, String value2) {
        addCriterion("code not between", value1, value2, "code");
        return (Criteria) this;
    }
    public Criteria andCodeLike(String value) {
        addCriterion("code like", value, "code");
        return (Criteria) this;
    }

    public Criteria andCodeNotLike(String value) {
        addCriterion("code not like", value, "code");
        return (Criteria) this;
    }
    public Criteria andNameIsNull() {
        addCriterion("name is null");
        return (Criteria) this;
    }

    public Criteria andNameIsNotNull() {
        addCriterion("name is not null");
        return (Criteria) this;
    }

    public Criteria andNameEqualTo(String value) {
        addCriterion("name =", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameNotEqualTo(String value) {
        addCriterion("name <>", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameGreaterThan(String value) {
        addCriterion("name >", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameGreaterThanOrEqualTo(String value) {
        addCriterion("name >=", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameLessThan(String value) {
        addCriterion("name <", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameLessThanOrEqualTo(String value) {
        addCriterion("name <=", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameIn(List<String> values) {
        addCriterion("name in", values, "name");
        return (Criteria) this;
    }

    public Criteria andNameNotIn(List<String> values) {
        addCriterion("name not in", values, "name");
        return (Criteria) this;
    }

    public Criteria andNameBetween(String value1, String value2) {
        addCriterion("name between", value1, value2, "name");
        return (Criteria) this;
    }

    public Criteria andNameNotBetween(String value1, String value2) {
        addCriterion("name not between", value1, value2, "name");
        return (Criteria) this;
    }
    public Criteria andNameLike(String value) {
        addCriterion("name like", value, "name");
        return (Criteria) this;
    }

    public Criteria andNameNotLike(String value) {
        addCriterion("name not like", value, "name");
        return (Criteria) this;
    }
    public Criteria andDescriptionIsNull() {
        addCriterion("description is null");
        return (Criteria) this;
    }

    public Criteria andDescriptionIsNotNull() {
        addCriterion("description is not null");
        return (Criteria) this;
    }

    public Criteria andDescriptionEqualTo(String value) {
        addCriterion("description =", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionNotEqualTo(String value) {
        addCriterion("description <>", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionGreaterThan(String value) {
        addCriterion("description >", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionGreaterThanOrEqualTo(String value) {
        addCriterion("description >=", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionLessThan(String value) {
        addCriterion("description <", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionLessThanOrEqualTo(String value) {
        addCriterion("description <=", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionIn(List<String> values) {
        addCriterion("description in", values, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionNotIn(List<String> values) {
        addCriterion("description not in", values, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionBetween(String value1, String value2) {
        addCriterion("description between", value1, value2, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionNotBetween(String value1, String value2) {
        addCriterion("description not between", value1, value2, "description");
        return (Criteria) this;
    }
    public Criteria andDescriptionLike(String value) {
        addCriterion("description like", value, "description");
        return (Criteria) this;
    }

    public Criteria andDescriptionNotLike(String value) {
        addCriterion("description not like", value, "description");
        return (Criteria) this;
    }
    public Criteria andParentIdIsNull() {
        addCriterion("parent_id is null");
        return (Criteria) this;
    }

    public Criteria andParentIdIsNotNull() {
        addCriterion("parent_id is not null");
        return (Criteria) this;
    }

    public Criteria andParentIdEqualTo(Long value) {
        addCriterion("parent_id =", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdNotEqualTo(Long value) {
        addCriterion("parent_id <>", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdGreaterThan(Long value) {
        addCriterion("parent_id >", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdGreaterThanOrEqualTo(Long value) {
        addCriterion("parent_id >=", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdLessThan(Long value) {
        addCriterion("parent_id <", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdLessThanOrEqualTo(Long value) {
        addCriterion("parent_id <=", value, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdIn(List<Long> values) {
        addCriterion("parent_id in", values, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdNotIn(List<Long> values) {
        addCriterion("parent_id not in", values, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdBetween(Long value1, Long value2) {
        addCriterion("parent_id between", value1, value2, "parentId");
        return (Criteria) this;
    }

    public Criteria andParentIdNotBetween(Long value1, Long value2) {
        addCriterion("parent_id not between", value1, value2, "parentId");
        return (Criteria) this;
    }
    public Criteria andSortNoIsNull() {
        addCriterion("sort_no is null");
        return (Criteria) this;
    }

    public Criteria andSortNoIsNotNull() {
        addCriterion("sort_no is not null");
        return (Criteria) this;
    }

    public Criteria andSortNoEqualTo(Long value) {
        addCriterion("sort_no =", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoNotEqualTo(Long value) {
        addCriterion("sort_no <>", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoGreaterThan(Long value) {
        addCriterion("sort_no >", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoGreaterThanOrEqualTo(Long value) {
        addCriterion("sort_no >=", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoLessThan(Long value) {
        addCriterion("sort_no <", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoLessThanOrEqualTo(Long value) {
        addCriterion("sort_no <=", value, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoIn(List<Long> values) {
        addCriterion("sort_no in", values, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoNotIn(List<Long> values) {
        addCriterion("sort_no not in", values, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoBetween(Long value1, Long value2) {
        addCriterion("sort_no between", value1, value2, "sortNo");
        return (Criteria) this;
    }

    public Criteria andSortNoNotBetween(Long value1, Long value2) {
        addCriterion("sort_no not between", value1, value2, "sortNo");
        return (Criteria) this;
    }
    public Criteria andCheckPermissionIsNull() {
        addCriterion("check_permission is null");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionIsNotNull() {
        addCriterion("check_permission is not null");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionEqualTo(Integer value) {
        addCriterion("check_permission =", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionNotEqualTo(Integer value) {
        addCriterion("check_permission <>", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionGreaterThan(Integer value) {
        addCriterion("check_permission >", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionGreaterThanOrEqualTo(Integer value) {
        addCriterion("check_permission >=", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionLessThan(Integer value) {
        addCriterion("check_permission <", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionLessThanOrEqualTo(Integer value) {
        addCriterion("check_permission <=", value, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionIn(List<Integer> values) {
        addCriterion("check_permission in", values, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionNotIn(List<Integer> values) {
        addCriterion("check_permission not in", values, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionBetween(Integer value1, Integer value2) {
        addCriterion("check_permission between", value1, value2, "checkPermission");
        return (Criteria) this;
    }

    public Criteria andCheckPermissionNotBetween(Integer value1, Integer value2) {
        addCriterion("check_permission not between", value1, value2, "checkPermission");
        return (Criteria) this;
    }
    public Criteria andMemuIsNull() {
        addCriterion("memu is null");
        return (Criteria) this;
    }

    public Criteria andMemuIsNotNull() {
        addCriterion("memu is not null");
        return (Criteria) this;
    }

    public Criteria andMemuEqualTo(Integer value) {
        addCriterion("memu =", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuNotEqualTo(Integer value) {
        addCriterion("memu <>", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuGreaterThan(Integer value) {
        addCriterion("memu >", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuGreaterThanOrEqualTo(Integer value) {
        addCriterion("memu >=", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuLessThan(Integer value) {
        addCriterion("memu <", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuLessThanOrEqualTo(Integer value) {
        addCriterion("memu <=", value, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuIn(List<Integer> values) {
        addCriterion("memu in", values, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuNotIn(List<Integer> values) {
        addCriterion("memu not in", values, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuBetween(Integer value1, Integer value2) {
        addCriterion("memu between", value1, value2, "memu");
        return (Criteria) this;
    }

    public Criteria andMemuNotBetween(Integer value1, Integer value2) {
        addCriterion("memu not between", value1, value2, "memu");
        return (Criteria) this;
    }
    public Criteria andIconClassIsNull() {
        addCriterion("icon_class is null");
        return (Criteria) this;
    }

    public Criteria andIconClassIsNotNull() {
        addCriterion("icon_class is not null");
        return (Criteria) this;
    }

    public Criteria andIconClassEqualTo(String value) {
        addCriterion("icon_class =", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassNotEqualTo(String value) {
        addCriterion("icon_class <>", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassGreaterThan(String value) {
        addCriterion("icon_class >", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassGreaterThanOrEqualTo(String value) {
        addCriterion("icon_class >=", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassLessThan(String value) {
        addCriterion("icon_class <", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassLessThanOrEqualTo(String value) {
        addCriterion("icon_class <=", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassIn(List<String> values) {
        addCriterion("icon_class in", values, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassNotIn(List<String> values) {
        addCriterion("icon_class not in", values, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassBetween(String value1, String value2) {
        addCriterion("icon_class between", value1, value2, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassNotBetween(String value1, String value2) {
        addCriterion("icon_class not between", value1, value2, "iconClass");
        return (Criteria) this;
    }
    public Criteria andIconClassLike(String value) {
        addCriterion("icon_class like", value, "iconClass");
        return (Criteria) this;
    }

    public Criteria andIconClassNotLike(String value) {
        addCriterion("icon_class not like", value, "iconClass");
        return (Criteria) this;
    }
    public Criteria andMemoIsNull() {
        addCriterion("memo is null");
        return (Criteria) this;
    }

    public Criteria andMemoIsNotNull() {
        addCriterion("memo is not null");
        return (Criteria) this;
    }

    public Criteria andMemoEqualTo(String value) {
        addCriterion("memo =", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoNotEqualTo(String value) {
        addCriterion("memo <>", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoGreaterThan(String value) {
        addCriterion("memo >", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoGreaterThanOrEqualTo(String value) {
        addCriterion("memo >=", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoLessThan(String value) {
        addCriterion("memo <", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoLessThanOrEqualTo(String value) {
        addCriterion("memo <=", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoIn(List<String> values) {
        addCriterion("memo in", values, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoNotIn(List<String> values) {
        addCriterion("memo not in", values, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoBetween(String value1, String value2) {
        addCriterion("memo between", value1, value2, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoNotBetween(String value1, String value2) {
        addCriterion("memo not between", value1, value2, "memo");
        return (Criteria) this;
    }
    public Criteria andMemoLike(String value) {
        addCriterion("memo like", value, "memo");
        return (Criteria) this;
    }

    public Criteria andMemoNotLike(String value) {
        addCriterion("memo not like", value, "memo");
        return (Criteria) this;
    }
    public Criteria andTreeLevelIsNull() {
        addCriterion("tree_level is null");
        return (Criteria) this;
    }

    public Criteria andTreeLevelIsNotNull() {
        addCriterion("tree_level is not null");
        return (Criteria) this;
    }

    public Criteria andTreeLevelEqualTo(Long value) {
        addCriterion("tree_level =", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelNotEqualTo(Long value) {
        addCriterion("tree_level <>", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelGreaterThan(Long value) {
        addCriterion("tree_level >", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelGreaterThanOrEqualTo(Long value) {
        addCriterion("tree_level >=", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelLessThan(Long value) {
        addCriterion("tree_level <", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelLessThanOrEqualTo(Long value) {
        addCriterion("tree_level <=", value, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelIn(List<Long> values) {
        addCriterion("tree_level in", values, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelNotIn(List<Long> values) {
        addCriterion("tree_level not in", values, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelBetween(Long value1, Long value2) {
        addCriterion("tree_level between", value1, value2, "treeLevel");
        return (Criteria) this;
    }

    public Criteria andTreeLevelNotBetween(Long value1, Long value2) {
        addCriterion("tree_level not between", value1, value2, "treeLevel");
        return (Criteria) this;
    }
    public Criteria andDeleteFlagIsNull() {
        addCriterion("delete_flag is null");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagIsNotNull() {
        addCriterion("delete_flag is not null");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagEqualTo(Integer value) {
        addCriterion("delete_flag =", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagNotEqualTo(Integer value) {
        addCriterion("delete_flag <>", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagGreaterThan(Integer value) {
        addCriterion("delete_flag >", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagGreaterThanOrEqualTo(Integer value) {
        addCriterion("delete_flag >=", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagLessThan(Integer value) {
        addCriterion("delete_flag <", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagLessThanOrEqualTo(Integer value) {
        addCriterion("delete_flag <=", value, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagIn(List<Integer> values) {
        addCriterion("delete_flag in", values, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagNotIn(List<Integer> values) {
        addCriterion("delete_flag not in", values, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagBetween(Integer value1, Integer value2) {
        addCriterion("delete_flag between", value1, value2, "deleteFlag");
        return (Criteria) this;
    }

    public Criteria andDeleteFlagNotBetween(Integer value1, Integer value2) {
        addCriterion("delete_flag not between", value1, value2, "deleteFlag");
        return (Criteria) this;
    }
    public Criteria andRoutingUrlIsNull() {
        addCriterion("routing_url is null");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlIsNotNull() {
        addCriterion("routing_url is not null");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlEqualTo(String value) {
        addCriterion("routing_url =", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlNotEqualTo(String value) {
        addCriterion("routing_url <>", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlGreaterThan(String value) {
        addCriterion("routing_url >", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlGreaterThanOrEqualTo(String value) {
        addCriterion("routing_url >=", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlLessThan(String value) {
        addCriterion("routing_url <", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlLessThanOrEqualTo(String value) {
        addCriterion("routing_url <=", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlIn(List<String> values) {
        addCriterion("routing_url in", values, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlNotIn(List<String> values) {
        addCriterion("routing_url not in", values, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlBetween(String value1, String value2) {
        addCriterion("routing_url between", value1, value2, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlNotBetween(String value1, String value2) {
        addCriterion("routing_url not between", value1, value2, "routingUrl");
        return (Criteria) this;
    }
    public Criteria andRoutingUrlLike(String value) {
        addCriterion("routing_url like", value, "routingUrl");
        return (Criteria) this;
    }

    public Criteria andRoutingUrlNotLike(String value) {
        addCriterion("routing_url not like", value, "routingUrl");
        return (Criteria) this;
    }
    public Criteria andDisplayStateIsNull() {
        addCriterion("display_state is null");
        return (Criteria) this;
    }

    public Criteria andDisplayStateIsNotNull() {
        addCriterion("display_state is not null");
        return (Criteria) this;
    }

    public Criteria andDisplayStateEqualTo(String value) {
        addCriterion("display_state =", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateNotEqualTo(String value) {
        addCriterion("display_state <>", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateGreaterThan(String value) {
        addCriterion("display_state >", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateGreaterThanOrEqualTo(String value) {
        addCriterion("display_state >=", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateLessThan(String value) {
        addCriterion("display_state <", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateLessThanOrEqualTo(String value) {
        addCriterion("display_state <=", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateIn(List<String> values) {
        addCriterion("display_state in", values, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateNotIn(List<String> values) {
        addCriterion("display_state not in", values, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateBetween(String value1, String value2) {
        addCriterion("display_state between", value1, value2, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateNotBetween(String value1, String value2) {
        addCriterion("display_state not between", value1, value2, "displayState");
        return (Criteria) this;
    }
    public Criteria andDisplayStateLike(String value) {
        addCriterion("display_state like", value, "displayState");
        return (Criteria) this;
    }

    public Criteria andDisplayStateNotLike(String value) {
        addCriterion("display_state not like", value, "displayState");
        return (Criteria) this;
    }
    public Criteria andDisplayLocationIsNull() {
        addCriterion("display_location is null");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationIsNotNull() {
        addCriterion("display_location is not null");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationEqualTo(String value) {
        addCriterion("display_location =", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationNotEqualTo(String value) {
        addCriterion("display_location <>", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationGreaterThan(String value) {
        addCriterion("display_location >", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationGreaterThanOrEqualTo(String value) {
        addCriterion("display_location >=", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationLessThan(String value) {
        addCriterion("display_location <", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationLessThanOrEqualTo(String value) {
        addCriterion("display_location <=", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationIn(List<String> values) {
        addCriterion("display_location in", values, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationNotIn(List<String> values) {
        addCriterion("display_location not in", values, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationBetween(String value1, String value2) {
        addCriterion("display_location between", value1, value2, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationNotBetween(String value1, String value2) {
        addCriterion("display_location not between", value1, value2, "displayLocation");
        return (Criteria) this;
    }
    public Criteria andDisplayLocationLike(String value) {
        addCriterion("display_location like", value, "displayLocation");
        return (Criteria) this;
    }

    public Criteria andDisplayLocationNotLike(String value) {
        addCriterion("display_location not like", value, "displayLocation");
        return (Criteria) this;
    }
    public Criteria andBasicServiceDataIsNull() {
        addCriterion("basic_service_data is null");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataIsNotNull() {
        addCriterion("basic_service_data is not null");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataEqualTo(String value) {
        addCriterion("basic_service_data =", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataNotEqualTo(String value) {
        addCriterion("basic_service_data <>", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataGreaterThan(String value) {
        addCriterion("basic_service_data >", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataGreaterThanOrEqualTo(String value) {
        addCriterion("basic_service_data >=", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataLessThan(String value) {
        addCriterion("basic_service_data <", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataLessThanOrEqualTo(String value) {
        addCriterion("basic_service_data <=", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataIn(List<String> values) {
        addCriterion("basic_service_data in", values, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataNotIn(List<String> values) {
        addCriterion("basic_service_data not in", values, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataBetween(String value1, String value2) {
        addCriterion("basic_service_data between", value1, value2, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataNotBetween(String value1, String value2) {
        addCriterion("basic_service_data not between", value1, value2, "basicServiceData");
        return (Criteria) this;
    }
    public Criteria andBasicServiceDataLike(String value) {
        addCriterion("basic_service_data like", value, "basicServiceData");
        return (Criteria) this;
    }

    public Criteria andBasicServiceDataNotLike(String value) {
        addCriterion("basic_service_data not like", value, "basicServiceData");
        return (Criteria) this;
    }
    public Criteria andContainerInfoIsNull() {
        addCriterion("container_info is null");
        return (Criteria) this;
    }

    public Criteria andContainerInfoIsNotNull() {
        addCriterion("container_info is not null");
        return (Criteria) this;
    }

    public Criteria andContainerInfoEqualTo(String value) {
        addCriterion("container_info =", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoNotEqualTo(String value) {
        addCriterion("container_info <>", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoGreaterThan(String value) {
        addCriterion("container_info >", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoGreaterThanOrEqualTo(String value) {
        addCriterion("container_info >=", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoLessThan(String value) {
        addCriterion("container_info <", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoLessThanOrEqualTo(String value) {
        addCriterion("container_info <=", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoIn(List<String> values) {
        addCriterion("container_info in", values, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoNotIn(List<String> values) {
        addCriterion("container_info not in", values, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoBetween(String value1, String value2) {
        addCriterion("container_info between", value1, value2, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoNotBetween(String value1, String value2) {
        addCriterion("container_info not between", value1, value2, "containerInfo");
        return (Criteria) this;
    }
    public Criteria andContainerInfoLike(String value) {
        addCriterion("container_info like", value, "containerInfo");
        return (Criteria) this;
    }

    public Criteria andContainerInfoNotLike(String value) {
        addCriterion("container_info not like", value, "containerInfo");
        return (Criteria) this;
    }
    public Criteria andActiveRuleIsNull() {
        addCriterion("active_rule is null");
        return (Criteria) this;
    }

    public Criteria andActiveRuleIsNotNull() {
        addCriterion("active_rule is not null");
        return (Criteria) this;
    }

    public Criteria andActiveRuleEqualTo(String value) {
        addCriterion("active_rule =", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleNotEqualTo(String value) {
        addCriterion("active_rule <>", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleGreaterThan(String value) {
        addCriterion("active_rule >", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleGreaterThanOrEqualTo(String value) {
        addCriterion("active_rule >=", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleLessThan(String value) {
        addCriterion("active_rule <", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleLessThanOrEqualTo(String value) {
        addCriterion("active_rule <=", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleIn(List<String> values) {
        addCriterion("active_rule in", values, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleNotIn(List<String> values) {
        addCriterion("active_rule not in", values, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleBetween(String value1, String value2) {
        addCriterion("active_rule between", value1, value2, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleNotBetween(String value1, String value2) {
        addCriterion("active_rule not between", value1, value2, "activeRule");
        return (Criteria) this;
    }
    public Criteria andActiveRuleLike(String value) {
        addCriterion("active_rule like", value, "activeRule");
        return (Criteria) this;
    }

    public Criteria andActiveRuleNotLike(String value) {
        addCriterion("active_rule not like", value, "activeRule");
        return (Criteria) this;
    }
    public Criteria andPropsIsNull() {
        addCriterion("props is null");
        return (Criteria) this;
    }

    public Criteria andPropsIsNotNull() {
        addCriterion("props is not null");
        return (Criteria) this;
    }

    public Criteria andPropsEqualTo(String value) {
        addCriterion("props =", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsNotEqualTo(String value) {
        addCriterion("props <>", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsGreaterThan(String value) {
        addCriterion("props >", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsGreaterThanOrEqualTo(String value) {
        addCriterion("props >=", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsLessThan(String value) {
        addCriterion("props <", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsLessThanOrEqualTo(String value) {
        addCriterion("props <=", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsIn(List<String> values) {
        addCriterion("props in", values, "props");
        return (Criteria) this;
    }

    public Criteria andPropsNotIn(List<String> values) {
        addCriterion("props not in", values, "props");
        return (Criteria) this;
    }

    public Criteria andPropsBetween(String value1, String value2) {
        addCriterion("props between", value1, value2, "props");
        return (Criteria) this;
    }

    public Criteria andPropsNotBetween(String value1, String value2) {
        addCriterion("props not between", value1, value2, "props");
        return (Criteria) this;
    }
    public Criteria andPropsLike(String value) {
        addCriterion("props like", value, "props");
        return (Criteria) this;
    }

    public Criteria andPropsNotLike(String value) {
        addCriterion("props not like", value, "props");
        return (Criteria) this;
    }
    public Criteria andSandboxIsNull() {
        addCriterion("sandbox is null");
        return (Criteria) this;
    }

    public Criteria andSandboxIsNotNull() {
        addCriterion("sandbox is not null");
        return (Criteria) this;
    }

    public Criteria andSandboxEqualTo(Long value) {
        addCriterion("sandbox =", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxNotEqualTo(Long value) {
        addCriterion("sandbox <>", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxGreaterThan(Long value) {
        addCriterion("sandbox >", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxGreaterThanOrEqualTo(Long value) {
        addCriterion("sandbox >=", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxLessThan(Long value) {
        addCriterion("sandbox <", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxLessThanOrEqualTo(Long value) {
        addCriterion("sandbox <=", value, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxIn(List<Long> values) {
        addCriterion("sandbox in", values, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxNotIn(List<Long> values) {
        addCriterion("sandbox not in", values, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxBetween(Long value1, Long value2) {
        addCriterion("sandbox between", value1, value2, "sandbox");
        return (Criteria) this;
    }

    public Criteria andSandboxNotBetween(Long value1, Long value2) {
        addCriterion("sandbox not between", value1, value2, "sandbox");
        return (Criteria) this;
    }
    public Criteria andExcludeAssetIsNull() {
        addCriterion("excludeAsset is null");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetIsNotNull() {
        addCriterion("excludeAsset is not null");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetEqualTo(String value) {
        addCriterion("excludeAsset =", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetNotEqualTo(String value) {
        addCriterion("excludeAsset <>", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetGreaterThan(String value) {
        addCriterion("excludeAsset >", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetGreaterThanOrEqualTo(String value) {
        addCriterion("excludeAsset >=", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetLessThan(String value) {
        addCriterion("excludeAsset <", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetLessThanOrEqualTo(String value) {
        addCriterion("excludeAsset <=", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetIn(List<String> values) {
        addCriterion("excludeAsset in", values, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetNotIn(List<String> values) {
        addCriterion("excludeAsset not in", values, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetBetween(String value1, String value2) {
        addCriterion("excludeAsset between", value1, value2, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetNotBetween(String value1, String value2) {
        addCriterion("excludeAsset not between", value1, value2, "excludeAsset");
        return (Criteria) this;
    }
    public Criteria andExcludeAssetLike(String value) {
        addCriterion("excludeAsset like", value, "excludeAsset");
        return (Criteria) this;
    }

    public Criteria andExcludeAssetNotLike(String value) {
        addCriterion("excludeAsset not like", value, "excludeAsset");
        return (Criteria) this;
    }
    public Criteria andPreLoadIsNull() {
        addCriterion("pre_load is null");
        return (Criteria) this;
    }

    public Criteria andPreLoadIsNotNull() {
        addCriterion("pre_load is not null");
        return (Criteria) this;
    }

    public Criteria andPreLoadEqualTo(Long value) {
        addCriterion("pre_load =", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadNotEqualTo(Long value) {
        addCriterion("pre_load <>", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadGreaterThan(Long value) {
        addCriterion("pre_load >", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadGreaterThanOrEqualTo(Long value) {
        addCriterion("pre_load >=", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadLessThan(Long value) {
        addCriterion("pre_load <", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadLessThanOrEqualTo(Long value) {
        addCriterion("pre_load <=", value, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadIn(List<Long> values) {
        addCriterion("pre_load in", values, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadNotIn(List<Long> values) {
        addCriterion("pre_load not in", values, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadBetween(Long value1, Long value2) {
        addCriterion("pre_load between", value1, value2, "preLoad");
        return (Criteria) this;
    }

    public Criteria andPreLoadNotBetween(Long value1, Long value2) {
        addCriterion("pre_load not between", value1, value2, "preLoad");
        return (Criteria) this;
    }
    public Criteria andActiveRule2IsNull() {
        addCriterion("active_rule2 is null");
        return (Criteria) this;
    }

    public Criteria andActiveRule2IsNotNull() {
        addCriterion("active_rule2 is not null");
        return (Criteria) this;
    }

    public Criteria andActiveRule2EqualTo(String value) {
        addCriterion("active_rule2 =", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2NotEqualTo(String value) {
        addCriterion("active_rule2 <>", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2GreaterThan(String value) {
        addCriterion("active_rule2 >", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2GreaterThanOrEqualTo(String value) {
        addCriterion("active_rule2 >=", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2LessThan(String value) {
        addCriterion("active_rule2 <", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2LessThanOrEqualTo(String value) {
        addCriterion("active_rule2 <=", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2In(List<String> values) {
        addCriterion("active_rule2 in", values, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2NotIn(List<String> values) {
        addCriterion("active_rule2 not in", values, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2Between(String value1, String value2) {
        addCriterion("active_rule2 between", value1, value2, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2NotBetween(String value1, String value2) {
        addCriterion("active_rule2 not between", value1, value2, "activeRule2");
        return (Criteria) this;
    }
    public Criteria andActiveRule2Like(String value) {
        addCriterion("active_rule2 like", value, "activeRule2");
        return (Criteria) this;
    }

    public Criteria andActiveRule2NotLike(String value) {
        addCriterion("active_rule2 not like", value, "activeRule2");
        return (Criteria) this;
    }
    public Criteria andMemo2IsNull() {
        addCriterion("memo2 is null");
        return (Criteria) this;
    }

    public Criteria andMemo2IsNotNull() {
        addCriterion("memo2 is not null");
        return (Criteria) this;
    }

    public Criteria andMemo2EqualTo(String value) {
        addCriterion("memo2 =", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2NotEqualTo(String value) {
        addCriterion("memo2 <>", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2GreaterThan(String value) {
        addCriterion("memo2 >", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2GreaterThanOrEqualTo(String value) {
        addCriterion("memo2 >=", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2LessThan(String value) {
        addCriterion("memo2 <", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2LessThanOrEqualTo(String value) {
        addCriterion("memo2 <=", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2In(List<String> values) {
        addCriterion("memo2 in", values, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2NotIn(List<String> values) {
        addCriterion("memo2 not in", values, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2Between(String value1, String value2) {
        addCriterion("memo2 between", value1, value2, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2NotBetween(String value1, String value2) {
        addCriterion("memo2 not between", value1, value2, "memo2");
        return (Criteria) this;
    }
    public Criteria andMemo2Like(String value) {
        addCriterion("memo2 like", value, "memo2");
        return (Criteria) this;
    }

    public Criteria andMemo2NotLike(String value) {
        addCriterion("memo2 not like", value, "memo2");
        return (Criteria) this;
    }
    public Criteria andMemo3IsNull() {
        addCriterion("memo3 is null");
        return (Criteria) this;
    }

    public Criteria andMemo3IsNotNull() {
        addCriterion("memo3 is not null");
        return (Criteria) this;
    }

    public Criteria andMemo3EqualTo(String value) {
        addCriterion("memo3 =", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3NotEqualTo(String value) {
        addCriterion("memo3 <>", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3GreaterThan(String value) {
        addCriterion("memo3 >", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3GreaterThanOrEqualTo(String value) {
        addCriterion("memo3 >=", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3LessThan(String value) {
        addCriterion("memo3 <", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3LessThanOrEqualTo(String value) {
        addCriterion("memo3 <=", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3In(List<String> values) {
        addCriterion("memo3 in", values, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3NotIn(List<String> values) {
        addCriterion("memo3 not in", values, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3Between(String value1, String value2) {
        addCriterion("memo3 between", value1, value2, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3NotBetween(String value1, String value2) {
        addCriterion("memo3 not between", value1, value2, "memo3");
        return (Criteria) this;
    }
    public Criteria andMemo3Like(String value) {
        addCriterion("memo3 like", value, "memo3");
        return (Criteria) this;
    }

    public Criteria andMemo3NotLike(String value) {
        addCriterion("memo3 not like", value, "memo3");
        return (Criteria) this;
    }
    public Criteria andIdPathIsNull() {
        addCriterion("id_path is null");
        return (Criteria) this;
    }

    public Criteria andIdPathIsNotNull() {
        addCriterion("id_path is not null");
        return (Criteria) this;
    }

    public Criteria andIdPathEqualTo(String value) {
        addCriterion("id_path =", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathNotEqualTo(String value) {
        addCriterion("id_path <>", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathGreaterThan(String value) {
        addCriterion("id_path >", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathGreaterThanOrEqualTo(String value) {
        addCriterion("id_path >=", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathLessThan(String value) {
        addCriterion("id_path <", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathLessThanOrEqualTo(String value) {
        addCriterion("id_path <=", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathIn(List<String> values) {
        addCriterion("id_path in", values, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathNotIn(List<String> values) {
        addCriterion("id_path not in", values, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathBetween(String value1, String value2) {
        addCriterion("id_path between", value1, value2, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathNotBetween(String value1, String value2) {
        addCriterion("id_path not between", value1, value2, "idPath");
        return (Criteria) this;
    }
    public Criteria andIdPathLike(String value) {
        addCriterion("id_path like", value, "idPath");
        return (Criteria) this;
    }

    public Criteria andIdPathNotLike(String value) {
        addCriterion("id_path not like", value, "idPath");
        return (Criteria) this;
    }
    public Criteria andInjectTokenIsNull() {
        addCriterion("inject_token is null");
        return (Criteria) this;
    }

    public Criteria andInjectTokenIsNotNull() {
        addCriterion("inject_token is not null");
        return (Criteria) this;
    }

    public Criteria andInjectTokenEqualTo(Integer value) {
        addCriterion("inject_token =", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenNotEqualTo(Integer value) {
        addCriterion("inject_token <>", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenGreaterThan(Integer value) {
        addCriterion("inject_token >", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenGreaterThanOrEqualTo(Integer value) {
        addCriterion("inject_token >=", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenLessThan(Integer value) {
        addCriterion("inject_token <", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenLessThanOrEqualTo(Integer value) {
        addCriterion("inject_token <=", value, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenIn(List<Integer> values) {
        addCriterion("inject_token in", values, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenNotIn(List<Integer> values) {
        addCriterion("inject_token not in", values, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenBetween(Integer value1, Integer value2) {
        addCriterion("inject_token between", value1, value2, "injectToken");
        return (Criteria) this;
    }

    public Criteria andInjectTokenNotBetween(Integer value1, Integer value2) {
        addCriterion("inject_token not between", value1, value2, "injectToken");
        return (Criteria) this;
    }
    public Criteria andCommonModuleIsNull() {
        addCriterion("common_module is null");
        return (Criteria) this;
    }

    public Criteria andCommonModuleIsNotNull() {
        addCriterion("common_module is not null");
        return (Criteria) this;
    }

    public Criteria andCommonModuleEqualTo(String value) {
        addCriterion("common_module =", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleNotEqualTo(String value) {
        addCriterion("common_module <>", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleGreaterThan(String value) {
        addCriterion("common_module >", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleGreaterThanOrEqualTo(String value) {
        addCriterion("common_module >=", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleLessThan(String value) {
        addCriterion("common_module <", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleLessThanOrEqualTo(String value) {
        addCriterion("common_module <=", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleIn(List<String> values) {
        addCriterion("common_module in", values, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleNotIn(List<String> values) {
        addCriterion("common_module not in", values, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleBetween(String value1, String value2) {
        addCriterion("common_module between", value1, value2, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleNotBetween(String value1, String value2) {
        addCriterion("common_module not between", value1, value2, "commonModule");
        return (Criteria) this;
    }
    public Criteria andCommonModuleLike(String value) {
        addCriterion("common_module like", value, "commonModule");
        return (Criteria) this;
    }

    public Criteria andCommonModuleNotLike(String value) {
        addCriterion("common_module not like", value, "commonModule");
        return (Criteria) this;
    }
    public Criteria andProjectCodeIsNull() {
        addCriterion("project_code is null");
        return (Criteria) this;
    }

    public Criteria andProjectCodeIsNotNull() {
        addCriterion("project_code is not null");
        return (Criteria) this;
    }

    public Criteria andProjectCodeEqualTo(String value) {
        addCriterion("project_code =", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeNotEqualTo(String value) {
        addCriterion("project_code <>", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeGreaterThan(String value) {
        addCriterion("project_code >", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeGreaterThanOrEqualTo(String value) {
        addCriterion("project_code >=", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeLessThan(String value) {
        addCriterion("project_code <", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeLessThanOrEqualTo(String value) {
        addCriterion("project_code <=", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeIn(List<String> values) {
        addCriterion("project_code in", values, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeNotIn(List<String> values) {
        addCriterion("project_code not in", values, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeBetween(String value1, String value2) {
        addCriterion("project_code between", value1, value2, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeNotBetween(String value1, String value2) {
        addCriterion("project_code not between", value1, value2, "projectCode");
        return (Criteria) this;
    }
    public Criteria andProjectCodeLike(String value) {
        addCriterion("project_code like", value, "projectCode");
        return (Criteria) this;
    }

    public Criteria andProjectCodeNotLike(String value) {
        addCriterion("project_code not like", value, "projectCode");
        return (Criteria) this;
    }
    }

    public static class Criteria extends GeneratedCriteria implements Serializable {
        protected Criteria() {
            super();
        }
    }

    public static class Criterion implements Serializable {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}