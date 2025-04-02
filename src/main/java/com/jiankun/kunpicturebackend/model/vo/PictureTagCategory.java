package com.jiankun.kunpicturebackend.model.vo;

import lombok.Data;

import java.util.List;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/4/2 17:39
 */

/**
 * 图片标签分类列表视图
 */
@Data
public class PictureTagCategory {
    /**
     * 标签列表
     */
    private List<String> tagList;

    /**
     * 分类列表
     */
    private List<String> categoryList;
}
