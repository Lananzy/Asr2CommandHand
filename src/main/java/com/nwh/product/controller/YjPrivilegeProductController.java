package com.nwh.product.controller;

import com.nwh.product.entity.YjPrivilegeProduct;
import com.nwh.product.service.YjPrivilegeProductService;
import com.github.pagehelper.PageInfo;
import com.nwh.framework.base.BaseController;
import com.nwh.framework.util.page.PageQueryModel;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
import com.nwh.framework.validation.groups.New;
import com.nwh.framework.validation.groups.Update;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
 * 产品表
 */
@ApiResponse(description = "语音识别/聊天/文本命令处理/服务")
@RestController
@RequestMapping("/YjPrivilegeProduct")
public class YjPrivilegeProductController extends BaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(YjPrivilegeProductController.class);

    @Resource
    private YjPrivilegeProductService yjPrivilegeProductService;

    @Operation(summary = "删除")
    @PostMapping("/{id}/delete")
    public ResponseEntity<Long> deleteByPrimaryKey(@PathVariable("id") Long id) {
        ResponseEntity<Long> result = new ResponseEntity<>();
        int s = yjPrivilegeProductService.deleteByPrimaryKey(id);
        if (s == 0) {
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }


    @PostMapping("/insert")
    public ResponseEntity<Long> insert(@Validated({New.class}) @RequestBody YjPrivilegeProduct record, BindingResult bErrors) {
        ResponseEntity<Long> result = new ResponseEntity<>();
        if (bErrors.hasErrors()) {
            result.setCode(ResponseCode.REQUESTPARAMERROR);
            result.setMessage(doBindingResult(bErrors));
            return result;
        }
        int s = yjPrivilegeProductService.insert(record);
        if (s == 0) {
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }


    @GetMapping(value = "/list")
    public ResponseEntity<List<YjPrivilegeProduct>> selectByExample(YjPrivilegeProduct record) {
        ResponseEntity<List<YjPrivilegeProduct>> result = new ResponseEntity<>();
        List<YjPrivilegeProduct> list = yjPrivilegeProductService.selectByExample(record);
        result.setData(list);
        return result;
    }


    @GetMapping(value = "/listPage")
    public ResponseEntity<PageInfo> selectListPageByExample(YjPrivilegeProduct record, PageQueryModel pageQueryModel) {
        ResponseEntity<PageInfo> result = new ResponseEntity<>();
        PageInfo list = yjPrivilegeProductService.selectListPageByExample(record, pageQueryModel);
        result.setData(list);
        return result;
    }


    @GetMapping(value = "/{id}/view")
    public ResponseEntity<YjPrivilegeProduct> selectByPrimaryKey(@PathVariable("id") Long id) {
        ResponseEntity<YjPrivilegeProduct> result = new ResponseEntity<>();
        YjPrivilegeProduct yjPrivilegeProduct = yjPrivilegeProductService.selectByPrimaryKey(id);
        result.setData(yjPrivilegeProduct);
        return result;
    }


    @PostMapping("/{id}/update")
    public ResponseEntity<Long> updateByPrimaryKey(@PathVariable("id") Long id, @Validated({Update.class}) @RequestBody YjPrivilegeProduct record, BindingResult bErrors) {
        ResponseEntity<Long> result = new ResponseEntity<>();
        if (bErrors.hasErrors()) {
            result.setCode(ResponseCode.REQUESTPARAMERROR);
            result.setMessage(doBindingResult(bErrors));
            return result;
        }
        int s = yjPrivilegeProductService.updateByPrimaryKey(record);
        if (s == 0) {
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }


    @PostMapping("/{id}/updateSelective")
    public ResponseEntity<Long> updateByPrimaryKeySelective(@PathVariable("id") Long id, @Validated({Update.class}) @RequestBody YjPrivilegeProduct record, BindingResult bErrors) {
        ResponseEntity<Long> result = new ResponseEntity<>();
        if (bErrors.hasErrors()) {
            result.setCode(ResponseCode.REQUESTPARAMERROR);
            result.setMessage(doBindingResult(bErrors));
            return result;
        }
        int s = yjPrivilegeProductService.updateByPrimaryKeySelective(record);
        if (s == 0) {
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }



    @PostMapping("/deleteAndUpdate")
    public ResponseEntity<Integer> deleteUpdate(@RequestBody List<YjPrivilegeProduct> records) {
        ResponseEntity<Integer> result = new ResponseEntity<>();
        int count = yjPrivilegeProductService.deleteAndUpdate(records);
        if (count > 0) {
            result.setData(count);
        } else {
            result.setCode(ResponseCode.FAIL);
            result.setMessage("操作失败");
        }
        return result;
    }


    @PostMapping("/delete")
    public ResponseEntity<Long> deleteBatch(@RequestBody List<Long> id) {
        ResponseEntity<Long> result = new ResponseEntity<>();
        yjPrivilegeProductService.deleteBatch(id);
        return result;
    }

}