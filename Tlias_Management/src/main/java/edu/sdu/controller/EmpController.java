package edu.sdu.controller;

import edu.sdu.pojo.Emp;
import edu.sdu.pojo.InsertEmpInfo;
import edu.sdu.pojo.Result;
import edu.sdu.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    EmpService empService;


    @GetMapping
    public Result showPage(String name, Integer gender, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end, @RequestParam(value = "page", defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("分页查询员工数据"+begin);
        return Result.success(empService.showPage(name, gender, begin, end, page, pageSize));
    }

    @PostMapping
    public Result insert(@RequestBody InsertEmpInfo insertEmpInfo) {
        log.info("添加员工数据"+insertEmpInfo);
        empService.insertEmp(insertEmpInfo);
        return Result.success();
    }


}
