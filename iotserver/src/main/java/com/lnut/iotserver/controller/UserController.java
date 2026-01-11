package com.lnut.iotserver.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lnut.iotserver.mapper.UserMapper;
import com.lnut.iotserver.pojo.Record;
import com.lnut.iotserver.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
* 控制器层
* 跨域问题: 访问者和服务者不同源
*       localhost:9000  localhost:8080
* @CrossOrigin 解决跨域问题
* @RestController 只返回数据不渲染
* @RequestMapping("/user")  只处理用户相关请求 localhost:8080/user
*
* */
@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {
    //@Autowired 依赖注入 UserController依赖UserMapper中的方法
    @Autowired(required = false)
    public UserMapper userMapper;

//    登录请求 localhost:8080/user/login
    @RequestMapping("/login")
    public Record login(User bean){
        //需要使用UserMapper中的getUser()函数进行数据库查询
        User user=userMapper.getUser(bean.username,bean.password);
        //2种情况 1查到(user不为空) 0未查到(user为空)
        Record record=new Record();
        if (user!=null){
            record.put("code",1);
            record.put("uid",user.id);
            record.put("status",user.status);
        }else {
            record.put("code",0);
        }
        return record;
    }//localhost:8080/user/login?username=张三&password=123

//查询所有用户  http://localhost:8080/user  get

    @GetMapping
    public List<User> select(){
//        使用MyBatis_plus中的条件构造器QueryWrapper,不写SQL条件也能实现数据库操作
        QueryWrapper<User> wrapper =new QueryWrapper<>();
        wrapper.orderByDesc("id");//根据数据表中的id,降序查询
        return userMapper.selectUserList(wrapper);//将查询的结果返回给前端
        //select * from tbl_user where status!='管理员' order by desc
    }

    /*
    *  http://localhost:8080/user/option get
    * */
    @GetMapping("/option")
    public Record option(){
        Record record=new Record();
        record.opt("status","管理员","租户");
        return record;
    }
}
