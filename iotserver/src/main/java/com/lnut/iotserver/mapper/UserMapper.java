package com.lnut.iotserver.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lnut.iotserver.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

//Mapper 持久层接口 标识是mybatis_plus的映射器接口
//<> 泛型 只允许的数据类型
@Mapper
public interface UserMapper extends BaseMapper<User> {

//    查询所有用户:如果说想要登录 需要匹配用户名和密码
    @Select("select * from tbl_user where username=#{username} and password=#{password}")
    User getUser(@Param("username") String username,
                 @Param("password") String password);

    @Select("select * from tbl_user where status!='管理员'")
    List<User> selectUserList(QueryWrapper<User> wrapper);

    @Select("select * from tbl_user where status!='管理员'")
    List<User> selectUserList();
}
