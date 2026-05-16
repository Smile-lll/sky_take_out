package edu.sdu.controller;

import edu.sdu.pojo.Dept;
import edu.sdu.pojo.Result;
import edu.sdu.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    //    @RequestMapping(value = "/depts", method = RequestMethod.GET)//get
    @GetMapping("/depts")
    public Result dept() {
        System.out.println("查询全部部门数据");
        ArrayList<Dept> arrayListDept = deptService.findAll();
        Result result = Result.success(arrayListDept);
        return result;
    }

    //    @DeleteMapping("/depts")
//    public Result delete(Integer id) { //只要名同称 就可以接收参数
//        deptService.deletId(id);
//        Result result = Result.success();
//        return result;
//    }
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest httpServletRequest) {
//        String id = httpServletRequest.getParameter("id");
//        deptService.deletId(Integer.parseInt(id));
//        Result result = Result.success();
//        return result;
//    }
    @DeleteMapping("/depts")
    public Result delete(@RequestParam("id") Integer id) {
        deptService.deletId(id);
        Result result = Result.success();
        return result;
    }

    @PostMapping("/depts") //这里的输入是Json格式
    public Result insert(@RequestBody Dept dept) { //Controller接收参数必须要@RequestBody注解
        deptService.addDept(dept);
        Result result = Result.success();
        return result;
    }

    @GetMapping("/depts/{id}") //根据占位符接收参数
    public Result getInfo(@PathVariable("id") Integer id) {
        return Result.success(deptService.getInfo(id));
    }

    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept) {
        deptService.update(dept);
        return Result.success();
    }
}
