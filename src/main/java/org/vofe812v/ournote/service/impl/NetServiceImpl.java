package org.vofe812v.ournote.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.vofe812v.ournote.mapper.NetMapper;
import org.vofe812v.ournote.pojo.Net;
import org.vofe812v.ournote.service.NetService;

import java.util.List;

@Service
public class NetServiceImpl implements NetService {

    //Service中要操作数据库，还需要调用mapper接口中的方法，故在此处注入一个mapper接口：是部门管理的mapper接口deptMapper,并在上面加上一个@Autowired注解
    @Autowired
    private NetMapper netMapper;

    @Override
    public List<Net> list() {
        //在此处调用deptMapper中的list方法来查询全部的部门信息(光标悬浮其上，选择create method "list" in "DeptMapper",以快速生成list方法)
        return netMapper.list();
    }


    @Override
    public void delete(Long id) {
        netMapper.deleteById(id);
    }
}