package edu.sdu.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowPage {
    private String name;
    private Integer gender;
    private String image;
    private String deptName;
    private Integer job;
    private LocalDate entryDate;
    private LocalDateTime updateTime;
}
