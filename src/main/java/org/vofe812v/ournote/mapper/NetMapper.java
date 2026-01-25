package org.vofe812v.ournote.mapper;

import org.apache.ibatis.annotations.*;
import org.vofe812v.ournote.pojo.Net;

import java.util.List;
@Mapper
public interface NetMapper {
    //查询全部部门数据
    //由于查询操作的sql语句较为简单，故直接通过注解方式执行查询操作
    @Select("select * from dbofournote.network")
    List<Net> list();

    @Delete("delete from dbofournote.network where id=#{id}")
    void deleteById(Long id);
}
