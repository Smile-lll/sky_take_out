package edu.sdu.mapper;

import com.github.pagehelper.Page;
import edu.sdu.pojo.EmpExpr;
import edu.sdu.pojo.InsertEmpInfo;
import edu.sdu.pojo.ShowPage;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Mapper
public interface EmpMapper {

//    @Select("select emp.name as name,emp.gender,emp.image,dept.name deptName,emp.job,emp.entry_date,emp.update_time from emp left join dept on emp.dept_id=dept.id order by emp.update_time desc limit #{index},#{size}")
//    public ArrayList<ShowPage> showPage(Integer index, Integer size);
//
//    @Select("select count(*) count from emp left join dept on emp.dept_id=dept.id;")
//    public Long getTotal();

//    @Select("select emp.name as name, emp.gender, emp.image, dept.name deptName, emp.job, emp.entry_date, emp.update_time from emp left join dept on emp.dept_id = dept.id where emp.name like #{name} and emp.gender = #{gender} and (emp.entry_date between #{begin} and #{end}) order by emp.update_time desc")
     public Page<ShowPage> showPage(String name, Integer gender, LocalDate begin, LocalDate end);

     @Options(useGeneratedKeys = true, keyProperty = "id")
     void insertEmp(InsertEmpInfo insertEmpInfo);

     void insertEmpExpr(List<EmpExpr> empExprList);
}
