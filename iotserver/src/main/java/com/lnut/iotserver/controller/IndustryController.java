package com.lnut.iotserver.controller;

import com.lnut.iotserver.mapper.IndustryMapper;
import com.lnut.iotserver.pojo.Industry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/industry")
public class IndustryController {
    @Autowired
    IndustryMapper industryMapper;

    @GetMapping
    public List<Industry> select(){
        //需要条件构造器,可以给null;没有条件  select * from tbl_industry;没有where
        return industryMapper.selectList(null);
    }
}
