package com.jiankun.kunpicturebackend.annotation;

import org.mapstruct.TargetType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/3/24 14:04
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AuthCheck {
    /**
     * 必须有权限
     */
    String mustRole() default "";
}


