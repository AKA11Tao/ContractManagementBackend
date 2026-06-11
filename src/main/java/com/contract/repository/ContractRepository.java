package com.contract.repository;

import com.contract.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 合同数据访问层
 *
 * JpaSpecificationExecutor 支持动态条件查询（筛选）
 */
@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>, JpaSpecificationExecutor<Contract> {

    /** 按合同编号模糊查询 */
    List<Contract> findByContractNoContaining(String contractNo);

    /** 按甲方公司模糊查询 */
    List<Contract> findByCompanyContaining(String company);

    /** 按状态精确查询 */
    List<Contract> findByStatus(String status);

    /** 按负责人模糊查询 */
    List<Contract> findByManagerContaining(String manager);

    /** 按签订日期精确查询 */
    List<Contract> findBySignDate(java.time.LocalDate signDate);
}
