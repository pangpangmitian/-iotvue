package com.lnut.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("tbl_product")
public class Product {
    @TableId(type = IdType.AUTO)
    public Integer id;
    public Integer cid;
    public Integer uid;
    public String product;
    public String devip; //设备ip
    public Date ctime;
    /*数据库只有这6个字段
    * 实际查询的数据包含用户(tbl user:user)和城市(tbl city:city)
    来自于另外的表,在我们将数据返回给前端时,
    * @TableField(exist = false) 指定user和city不与当前表交互*/
    @TableField(exist = false)
    public String user;
    @TableField(exist = false)
    public String city;
}
