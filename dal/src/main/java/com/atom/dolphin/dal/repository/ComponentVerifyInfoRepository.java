package com.atom.dolphin.dal.repository;

import com.atom.dolphin.dal.entity.ComponentVerifyInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * ComponentVerifyInfoEntity数据库操作
 *
 * @data: 2025/10/1
 * @author: yang lianhuan
 */
@Repository
public interface ComponentVerifyInfoRepository extends JpaRepository<ComponentVerifyInfoEntity, Long> {
}
