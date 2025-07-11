
package com.nwh.ai.controller;

import com.github.pagehelper.PageInfo;
import com.nwh.ai.entity.AiChatRag;
import com.nwh.ai.service.rag.AiChatRagService;
import com.nwh.framework.base.BaseController;
import com.nwh.framework.util.page.PageQueryModel;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
import com.nwh.framework.validation.groups.New;
import com.nwh.framework.validation.groups.Update;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
* AiChatRagcontroller
* Created by lhb on 2025/6/5.
*/
@RestController
@RequestMapping("/Ai/CommandHandRag")
@ApiResponse(description = "命令服务")
public class AiChatRagController extends BaseController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AiChatRagController.class);

    @Autowired
    private AiChatRagService aiChatRagService;


    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Long> deleteByPrimaryKey(@PathVariable("id") String id){
                    ResponseEntity<Long> result = new ResponseEntity<Long>();
        int s = aiChatRagService.deleteByPrimaryKey(id);
        if(s == 0 ){
              result.setCode(ResponseCode.FAIL);
        }

        return result;
    }

    @RequestMapping(value = "/", method = RequestMethod.POST)
    public ResponseEntity<Long> insert(@Validated({New.class}) @RequestBody AiChatRag record, BindingResult bErrors){
        ResponseEntity<Long> result = new ResponseEntity<Long>();
        if (bErrors.hasErrors()) {
            result.setCode(ResponseCode.REQUESTPARAMERROR);
            result.setMessage(doBindingResult(bErrors));
            return result;
        }
        int s = aiChatRagService.insert(record);
        if(s == 0 ){
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }

    @RequestMapping(value = "/list", method = {RequestMethod.GET,RequestMethod.POST})
    public ResponseEntity<List<AiChatRag>> selectByExample(AiChatRag record){
        ResponseEntity<List<AiChatRag>> result = new ResponseEntity<List<AiChatRag>>();
        List<AiChatRag> list = aiChatRagService.selectByExample(record);
        result.setData(list);
        return result;
    }

    @RequestMapping(value = "/listPage", method = {RequestMethod.GET,RequestMethod.POST})
    public ResponseEntity<PageInfo> selectListPageByExample(AiChatRag record, PageQueryModel pageQueryModel){
        ResponseEntity<PageInfo> result = new ResponseEntity<PageInfo>();
        PageInfo list = aiChatRagService.selectListPageByExample(record, pageQueryModel);
        result.setData(list);
        return result;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<AiChatRag> selectByPrimaryKey(@PathVariable("id") String id){
        ResponseEntity<AiChatRag> result = new ResponseEntity<AiChatRag>();
        AiChatRag aiChatRag= aiChatRagService.selectByPrimaryKey(id);
        result.setData( aiChatRag);
        return result;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.POST)
    public ResponseEntity<Long> updateByPrimaryKeySelective(@Validated({Update.class}) @RequestBody AiChatRag record, BindingResult bErrors){
        ResponseEntity<Long> result = new ResponseEntity<Long>();
        if (bErrors.hasErrors()) {
            result.setCode(ResponseCode.REQUESTPARAMERROR);
            result.setMessage(doBindingResult(bErrors));
            return result;
        }
        int s = aiChatRagService.updateByPrimaryKeySelective(record);
        if(s == 0 ){
            result.setCode(ResponseCode.FAIL);
        }
        return result;
    }

}
