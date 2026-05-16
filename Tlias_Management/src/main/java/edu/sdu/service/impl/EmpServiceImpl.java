package edu.sdu.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import edu.sdu.mapper.EmpExprMapper;
import edu.sdu.mapper.EmpMapper;
import edu.sdu.pojo.EmpExpr;
import edu.sdu.pojo.InsertEmpInfo;
import edu.sdu.pojo.PageResult;
import edu.sdu.pojo.ShowPage;
import edu.sdu.service.EmpService;
import org.apache.ibatis.annotations.Options;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    EmpMapper empMapper;

//    @Override
//    public PageResult showPage(Integer page, Integer pageSize) {
//        PageResult<ShowPage> pageResult = new PageResult();
//        pageResult.setRows(empMapper.showPage((page-1)*pageSize, pageSize));
//        pageResult.setTotal(empMapper.getTotal());
//        return pageResult;
//    }

    @Override
    public PageResult showPage(String name, Integer gender, LocalDate begin, LocalDate end, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);
        Page<ShowPage> p = empMapper.showPage(name, gender, begin, end);
        return new PageResult<ShowPage>(p.getTotal(), p.getResult());
    }

    @Transactional(rollbackFor = Exception.class) //---> MySQL的事务控制 ==start transaction; begin; commit;/roolback;
    @Override
    public void insertEmp(InsertEmpInfo insertEmpInfo) {
        insertEmpInfo.setCreateTime(LocalDateTime.now());
        insertEmpInfo.setUpdateTime(LocalDateTime.now());


        empMapper.insertEmp(insertEmpInfo);

        List<EmpExpr> exprList=insertEmpInfo.getExprList();
        for (EmpExpr empExpr : exprList) {
            empExpr.setEmpId(insertEmpInfo.getId());
        }
        if(!exprList.isEmpty()){
            empMapper.insertEmpExpr(exprList);
        }

    }
}
