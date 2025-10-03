package com.atom.dolphin.dal.repository;

import com.atom.dolphin.dal.entity.MerchantAuthorizerInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * MerchantAuthorizerInfoEntity实体操作
 *
 * @data: 2025/10/1
 * @author: yang lianhuan
 */
@Repository
public interface MerchantAuthorizerInfoRepository extends JpaRepository<MerchantAuthorizerInfoEntity, Long> {
}
