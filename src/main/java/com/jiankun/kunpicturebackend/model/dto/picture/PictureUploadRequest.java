package com.jiankun.kunpicturebackend.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

/**
 * @author OfferKing
 * @version 1.0
 * @date 2025/3/27 22:29
 */
@Data
public class PictureUploadRequest implements Serializable {

    /**
     * 图片 id（用于修改）
     */
    private Long id;

    /**
     * 文件地址
     */
    private String fileUrl;

    /**
     * 图片名称
     */
    private String picName;

    /**
     * 空间 id
     */
    private Long spaceId;

    private static final long serialVersionUID = 1L;
}
