package com.lnut.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.lnut.iotserver.util.NotNull;
import lombok.Data;

@Data
@TableName("tbl_city")
public class City {
//    id,city,address
    @TableId(type= IdType.AUTO)
    public Integer id;
    @NotNull
    public String city;
    public String address;
}
