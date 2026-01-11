package com.lnut.iotserver.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("tbl_device")
public class Device {
    public Integer id;
    public Integer cid;
    public Integer pid;
    public String device;
    //设备编码 传感器_1235344234234543654 具有唯一性
    public String idcard;
    public Date ctime;
    @TableField(exist = false)
    public String category;
    @TableField(exist = false)
    public String product;
    //通过函数生成,唯一性字符串通过  系统毫秒值生成  1970/1/1 到现在的毫秒值 getTime();
    public void createDeviceNum(){ //     传感器_1235344234234543654
        this.idcard=device.replace("传感器","")+"_"+ctime.getTime();
    }

}
