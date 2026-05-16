package edu.sdu.mapper;

import edu.sdu.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.ArrayList;

@Mapper
public interface DeptMapper {

    //    @Results({
//            @Result(column = "create_time", property = "createTime"),
//            @Result(column = "update_time", property = "updateTime")
//    })
//    @Result(column = "create_time", property = "createTime")
//    @Select("select id, name, create_time as createTime, update_time as updateTime from dept order by update_time desc")
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    public ArrayList<Dept> selectAllDept();

    @Delete("delete from dept where id=#{id}")
    public int deletId(Integer id);

    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    public int addDept(Dept dept);

    @Update("update dept set name=#{name}, update_time=#{updateTime} where id=#{id}")
    public int update(Dept dept);

    @Select("select id, name, create_time, update_time from dept where id=#{id}")
    public Dept getInfo(Integer id);
}
