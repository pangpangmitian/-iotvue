package com.lnut.iotserver.controller;

import com.lnut.iotserver.mapper.DeviceMapper;
import com.lnut.iotserver.pojo.Device;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/device")
public class DeviceController {
    @Autowired
    DeviceMapper deviceMapper;
    //处理前端请求 localhost:8080/device  get ;查询所有设备
    @GetMapping
    public List<Device> select(){
        return deviceMapper.selectList();//selectList() 我们自己写的 不用传构造器
    }

}
