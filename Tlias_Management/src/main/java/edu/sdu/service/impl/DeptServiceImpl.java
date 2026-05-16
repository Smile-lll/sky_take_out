package edu.sdu.service.impl;

import edu.sdu.mapper.DeptMapper;
import edu.sdu.pojo.Dept;
import edu.sdu.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public ArrayList<Dept> findAll() {
        return deptMapper.selectAllDept();
    }

    @Override
    public int deletId(Integer id) {
        return deptMapper.deletId(id);
    }

    @Override
    public int addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        return deptMapper.addDept(dept);
    }

    @Override
    public int update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        return deptMapper.update(dept);
    }

    @Override
    public Dept getInfo(Integer id) {
        return deptMapper.getInfo(id);
    }
}
