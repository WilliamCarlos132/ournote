package org.vofe812v.ournote.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import org.vofe812v.ournote.pojo.Net;
import org.vofe812v.ournote.pojo.Result;
import org.vofe812v.ournote.service.NetService;


import java.util.List;

@Slf4j
@RestController
public class NetController {
    @Autowired
    private NetService netService;


    @GetMapping("/nets")
    public Result list(){

        log.info("查询全部部门数据");

        List<Net> netList= netService.list();

        return Result.success(netList);
    }


    @DeleteMapping("/nets/{id}")
    //需要在该方法中声明一个参数来接收{id}这一路径变量,由于id是Integer类型，故声明一个Integer的变量
    //并标识我们需要获取路径变量中的id,然后绑定给这个id参数，故需要在前面加上一个注解@PathVariable
    public Result delete(@PathVariable Long id){
        //输出一句日志，并设置参数占位符，以供id替换
        log.info("根据id删除部门:{}",id);
        //调用service来删除部门
        //使用快捷方法在service接口中创建方法，用于删除部门
        netService.delete(id);
        //添加一个返回值
        return Result.success();
    }

}
