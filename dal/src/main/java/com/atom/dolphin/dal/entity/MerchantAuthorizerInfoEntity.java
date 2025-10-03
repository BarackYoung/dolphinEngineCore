package com.atom.dolphin.dal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 保存商家授权信息
 *
 * @data: 2025/10/1
 * @author: yang lianhuan
 */
@Entity
@Table(name = "merchant_authorizer_info")
@Data
@EqualsAndHashCode(callSuper = true)
public class MerchantAuthorizerInfoEntity extends BasicEntity {
    private String userId;

    private String accountId;

    private String authorizerAppid;

    private String authorizerCode;

    private String nickName;

    private String headImg;

    private String authorizerAccessToken;

    private Date expiresAt;

    private String authorizerRefreshToken;

    private int status;

    private String funcInfo;
}
