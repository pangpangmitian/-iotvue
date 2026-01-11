package com.lnut.iotserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lnut.iotserver.pojo.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    //由于涉及到了多表查询,为了提升效率,使用视图(临时的表,用于储存多表查询的结果),直接查视图即可

    //1 查询所有产品
    @Select("select * from v_product order by id desc")
    List<Product> selectList();
    //2 根据uid查询  localhost:8080/user/login?uid=314159
    @Select("select * from v_product where uid=#{uid} order by id desc")
    List<Product> selectProduct(@Param("uid") int uid);
    //3 查询devip/product中指定的数据
    @Select("select * from v_product where devip=#{devip} or product=#{devip}")
    List<Product> singleProduct(@Param("devip") String devip);
}
