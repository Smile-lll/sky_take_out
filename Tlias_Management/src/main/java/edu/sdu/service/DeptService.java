package edu.sdu.service;

import edu.sdu.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

//接口不用注解 因为不加到IOC
public interface DeptService {
    ArrayList<Dept> findAll();

    int deletId(Integer id);

    int addDept(Dept dept);

    int update(Dept dept);

    Dept getInfo(Integer id);
}
