package com.atom.dolphin.dal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 保存微信实时更新的component_verify_ticket
 *
 * @data: 2025/10/1
 * @author: yang lianhuan
 */
@Entity
@Table(name = "component_verify_info")
@Data
@EqualsAndHashCode(callSuper = true)
public class ComponentVerifyInfoEntity extends BasicEntity {
    private String appid;

    private String componentVerifyTicket;

    private Date createTime;

    private String infoType;
}
