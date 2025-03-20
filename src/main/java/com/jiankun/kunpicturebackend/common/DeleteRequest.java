package com.jiankun.kunpicturebackend.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/3/20 21:52
 * 通用的删除请求类
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}

