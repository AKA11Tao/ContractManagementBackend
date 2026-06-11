package com.contract.controller;

import com.contract.dto.ApiResponse;
import com.contract.entity.Contract;
import com.contract.service.ContractService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合同管理 REST API
 *
 * 基础路径: /api/contract
 * 对应前端 src/api/contract.ts 中的接口
 */
@RestController
@RequestMapping("/api/contract")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    /**
     * 查询合同列表（支持多条件筛选）
     * GET /api/contract/list
     */
    @GetMapping("/list")
    public ApiResponse<List<Contract>> list(
            @RequestParam(required = false) String contractNo,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String manager,
            @RequestParam(required = false) String signDate) {

        List<Contract> contracts = contractService.listContracts(
                contractNo, company, status, manager, signDate);
        return ApiResponse.success(contracts);
    }

    /**
     * 新增合同
     * POST /api/contract/add
     */
    @PostMapping("/add")
    public ApiResponse<Contract> add(@RequestBody Contract contract) {
        Contract saved = contractService.addContract(contract);
        return ApiResponse.success("新增成功", saved);
    }

    /**
     * 编辑合同
     * PUT /api/contract/update/{id}
     */
    @PutMapping("/update/{id}")
    public ApiResponse<Contract> update(@PathVariable Long id, @RequestBody Contract contract) {
        try {
            Contract updated = contractService.updateContract(id, contract);
            return ApiResponse.success("编辑成功", updated);
        } catch (RuntimeException e) {
            return ApiResponse.notFound(e.getMessage());
        }
    }

    /**
     * 删除合同
     * DELETE /api/contract/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        try {
            contractService.deleteContract(id);
            return ApiResponse.success("删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.notFound(e.getMessage());
        }
    }
}
