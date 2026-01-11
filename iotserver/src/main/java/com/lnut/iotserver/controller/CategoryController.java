package com.lnut.iotserver.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lnut.iotserver.mapper.CategoryMapper;
import com.lnut.iotserver.pojo.Category;
import com.lnut.iotserver.pojo.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryMapper categoryMapper;

//    @GetMapping("/bean/{id}")
//    public Category bean(@PathVariable int id){
//        return categoryMapper.selectById(id);
//    }

    @GetMapping
    public List<Category> select(){
        QueryWrapper<Category> queryWrapper=new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        List<Category> category=categoryMapper.selectList(queryWrapper);
        return category;
    }
}
