package com.lnut.iotserver.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lnut.iotserver.mapper.CityMapper;
import com.lnut.iotserver.pojo.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/city")
public class CityController {

    @Autowired
    CityMapper cityMapper;

    @GetMapping
    public List<City> select(){
        //使用条件构造器,根据id降序排序 当前无需编写SQL
        QueryWrapper<City> queryWrapper=new QueryWrapper<>();
        queryWrapper.orderByDesc("id");//order by desc
        return cityMapper.selectList(queryWrapper);//select * from tbl_city

    }

}
