package edu.sdu.service;

import edu.sdu.pojo.InsertEmpInfo;
import edu.sdu.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {
    PageResult showPage(String name, Integer gender, LocalDate begin, LocalDate end, Integer page, Integer pageSize);

    void insertEmp(InsertEmpInfo insertEmpInfo);
}
