package org.vofe812v.ournote.service;

import org.springframework.stereotype.Service;
import org.vofe812v.ournote.pojo.Net;

import java.util.List;

@Service
public interface NetService {


    //查询全部信息
    List<Net> list();
    //根据id删除
    void delete(Long id);
}