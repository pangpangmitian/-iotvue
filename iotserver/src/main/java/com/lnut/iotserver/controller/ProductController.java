package com.lnut.iotserver.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lnut.iotserver.mapper.CityMapper;
import com.lnut.iotserver.mapper.ProductMapper;
import com.lnut.iotserver.mapper.UserMapper;
import com.lnut.iotserver.pojo.City;
import com.lnut.iotserver.pojo.Product;
import com.lnut.iotserver.pojo.Record;
import com.lnut.iotserver.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/product")
public class ProductController {
//    产品功能
//    请求1 http://localhost:8080/product
//    请求2 http://localhost:8080/product/cid
//    请求3 http://localhost:8080/product/uid
    @Autowired
    ProductMapper productMapper;
    @Autowired
    CityMapper cityMapper;
    @Autowired
    UserMapper userMapper;

    //处理请求1
    @RequestMapping
    public List<Product> select(){
        QueryWrapper<Product> queryWrapper=new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        return productMapper.selectList(queryWrapper);
    }
    //请求2 http://localhost:8080/product/uid
    @RequestMapping("/uid")
    public Record uid(){
        Record record=new Record();
        for (User user:userMapper.selectUserList()
             ) {
            record.add("user",user.user,user.id);
        }
        return  record;
    }
    //请求3 http://localhost:8080/product/cid
    @RequestMapping("/cid")
    public Record cid(){
        Record record=new Record();
        for (City city:cityMapper.selectList(null)
        ) {
            record.add("city",city.city,city.id);
        }
        return  record;
    }


}
