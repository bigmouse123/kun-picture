package com.jiankun.kunpicturebackend.common;

import lombok.Data;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/3/20 21:51
 * 通用得分页请求类
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int current = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认降序）
     */
    private String sortOrder = "descend";
}

