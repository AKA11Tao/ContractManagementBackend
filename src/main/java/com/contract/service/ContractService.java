package com.contract.service;

import com.contract.entity.Contract;
import com.contract.repository.ContractRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 合同业务逻辑层
 */
@Service
public class ContractService {

    private final ContractRepository contractRepository;

    public ContractService(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    /**
     * 查询合同列表（支持多条件组合筛选）
     *
     * @param contractNo 合同编号（模糊）
     * @param company    甲方公司（模糊）
     * @param status     合同状态（精确）
     * @param manager    合同负责人（模糊）
     * @param signDate   签订时间（精确）
     * @return 合同列表
     */
    public List<Contract> listContracts(String contractNo,
                                         String company,
                                         String status,
                                         String manager,
                                         String signDate) {
        Specification<Contract> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (contractNo != null && !contractNo.isEmpty()) {
                predicates.add(cb.like(root.get("contractNo"), "%" + contractNo + "%"));
            }
            if (company != null && !company.isEmpty()) {
                predicates.add(cb.like(root.get("company"), "%" + company + "%"));
            }
            if (status != null && !status.isEmpty()) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (manager != null && !manager.isEmpty()) {
                predicates.add(cb.like(root.get("manager"), "%" + manager + "%"));
            }
            if (signDate != null && !signDate.isEmpty()) {
                predicates.add(cb.equal(root.get("signDate"), LocalDate.parse(signDate)));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return contractRepository.findAll(spec);
    }

    /**
     * 根据 ID 查询合同
     */
    public Optional<Contract> getContractById(Long id) {
        return contractRepository.findById(id);
    }

    /**
     * 新增合同
     */
    public Contract addContract(Contract contract) {
        contract.setId(null); // 确保新增
        return contractRepository.save(contract);
    }

    /**
     * 编辑合同
     */
    public Contract updateContract(Long id, Contract updated) {
        Contract existing = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("合同不存在，ID: " + id));

        existing.setContractNo(updated.getContractNo());
        existing.setCompany(updated.getCompany());
        existing.setStatus(updated.getStatus());
        existing.setManager(updated.getManager());
        existing.setSignDate(updated.getSignDate());

        return contractRepository.save(existing);
    }

    /**
     * 删除合同
     */
    public void deleteContract(Long id) {
        if (!contractRepository.existsById(id)) {
            throw new RuntimeException("合同不存在，ID: " + id);
        }
        contractRepository.deleteById(id);
    }
}
