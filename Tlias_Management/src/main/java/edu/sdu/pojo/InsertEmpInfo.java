package edu.sdu.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsertEmpInfo {
    private Integer id;
    private String name;
    private Integer gender;
    private String username;
    private String image;
    private Integer job;
    LocalDate entryDate;
    private Integer deptId;
    private String phone;
    private Integer salary;
    private List<EmpExpr> exprList;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
/*
*
* */
}
