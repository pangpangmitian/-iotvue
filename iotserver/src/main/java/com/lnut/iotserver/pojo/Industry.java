package com.lnut.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

// select * from tbl_industry
@Data
@TableName("tbl_industry")
public class Industry {
    @TableId(type = IdType.AUTO)
    public Integer id;
    public String industry;
    public String title;
    public String content;
    public String logo;
    public Date ctime;
}
