package com.lnut.iotserver.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/*@Retention(RetentionPolicy.RUNTIME) 运行时元注解 策略最强大
*
* */

@Retention(RetentionPolicy.RUNTIME)
public @interface NotNull {
    // 属性名为value时,值为""  空值;空值!=空    空值 为空字符串"";空是null;
    String value() default "";
    //属性名为filedName时,值为""
    String filedName() default "";



}
