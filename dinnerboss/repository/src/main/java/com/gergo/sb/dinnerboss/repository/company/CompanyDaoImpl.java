package com.gergo.sb.dinnerboss.repository.company;

import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedData;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.company.CompanyDO;
import com.gergo.sb.dinnerboss.serviceapi.service.company.CompanySearchParams;
import com.gergo.sb.dinnerboss.serviceapi.service.company.CreateCompanyDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerProfileDO;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.company.CompanyDao;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CompanyDaoImpl implements CompanyDao {

    private CompanyDaoMapper companyDaoMapper;

    public CompanyDaoImpl(CompanyDaoMapper companyDaoMapper) {
        this.companyDaoMapper = companyDaoMapper;
    }

    @Override
    public void create(CreateCompanyDO company) {
        companyDaoMapper.create(company);
    }

    @Override
    public CompanyDO getByName(String name) {
        Assert.notNull(name, "Name cannot be null!");
        Map<String, Object> params = Collections.singletonMap("name", name);
        return companyDaoMapper.getByName(params);
    }

    @Override
    public void modify(CompanyDO customer) {
        companyDaoMapper.modify(customer);
    }

    @Override
    public PagedData<CompanyDO> page(PagedRequest page, CompanySearchParams params) {
        Assert.notNull(page, "CompanyDaoImpl.page: page cannot be null!");
        Assert.notNull(page.getPageNumber(), "CompanyDaoImpl.page: page.pageNumber cannot be null!");
        Assert.notNull(page.getPageSize(), "CompanyDaoImpl.page: page.pageSize cannot be null!");
        var data = companyDaoMapper.page(page, params);
        var totalCount = companyDaoMapper.count(params);
        return new PagedData<>(data, totalCount);
    }

    @Override
    public void addCustomersToCompany(Long id, List<Long> ownerIds) {
        Assert.notNull(id, "id cannot be null!");
        Assert.notNull(ownerIds, "ownerIds cannot be null!");
        Assert.isTrue(ownerIds.size() > 0, "ownerIds cannot be empty!");
       var ids = companyDaoMapper.getOwnerIds(id);
        ids.forEach((o)->{
            companyDaoMapper.removeOwner(id,o);
        });
//        var returnIds = new ArrayList<Long>();
//        ownerIds.forEach((o) ->{
//            if (!ids.contains(o)) {
//                returnIds.add(o);
//            }
//        });
        companyDaoMapper.connectCustomerCompany(id, ownerIds);
    }

    @Override
    public List<Long> getOwnerIds(Long id) {
        Assert.notNull(id, "id cannot be null!");
        return companyDaoMapper.getOwnerIds(id);
    }

    @Override
    public List<CustomerProfileDO> getOwners(List<Long> ownerIds) {
        Assert.notNull(ownerIds, "compIds cannot be null!");
        return companyDaoMapper.getOwners(ownerIds);
    }

    @Override
    public void removeOwner(Long companyId, Long customerId) {
        Assert.notNull(companyId, "companyId cannot be null!");
        Assert.notNull(customerId, "customerId cannot be null!");
        companyDaoMapper.removeOwner(companyId,customerId);
    }

    @Override
    public void delete(Long id) {
        Assert.notNull(id, "id cannot be null!");
        companyDaoMapper.delete(id);
        companyDaoMapper.deleteOwnerRelationship(id);
    }
}
