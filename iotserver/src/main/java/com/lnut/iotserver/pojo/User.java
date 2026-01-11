package com.lnut.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tbl_user")
public class User {
    /*创建数据表tbl_user字段对应的属性:
     * id,username,password,user,status,mobile,photo
     * lombok:基于注解简化开发,注解可以放在类/函数/变量上;
     * @Data 包好 get/set/toString/构造函数等
     * @TableName("tbl_user") 与数据库中表的对应关系 User类关联tbl_user表 */
    @TableId(type= IdType.AUTO) //指定id为主键,并自增
    public int id;
    public String username;
    public String password;
    public String user;
    public String status;
    public String mobile;
    public String photo;

}
