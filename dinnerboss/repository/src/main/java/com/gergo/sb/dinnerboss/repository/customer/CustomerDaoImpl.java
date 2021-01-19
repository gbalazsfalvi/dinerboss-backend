package com.gergo.sb.dinnerboss.repository.customer;

import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedData;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CreateCustomerDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerProfileDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerSearchParams;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.customer.dao.CustomerDao;
import org.springframework.util.Assert;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CustomerDaoImpl implements CustomerDao {

    private CustomerDaoMapper customerDaoMapper;

    public CustomerDaoImpl(CustomerDaoMapper customerDaoMapper) {
        this.customerDaoMapper = customerDaoMapper;
    }

    @Override
    public void create(CreateCustomerDO customer) {
        customerDaoMapper.create(customer);
    }

    @Override
    public CustomerProfileDO getByEmail(String email) {
        Assert.notNull(email, "Email cannot be null!");
        Map<String, Object> params = Collections.singletonMap("email", email);
        return customerDaoMapper.getByEmail(params);
    }

    @Override
    public PagedData<CustomerProfileDO> page(PagedRequest page, CustomerSearchParams params) {
        Assert.notNull(page, "CustomerDaoImpl.page: page cannot be null!");
        Assert.notNull(page.getPageNumber(), "CustomerDaoImpl.page: page.pageNumber cannot be null!");
        Assert.notNull(page.getPageSize(), "CustomerDaoImpl.page: page.pageSize cannot be null!");
        var data = customerDaoMapper.page(page, params);
        var totalCount = customerDaoMapper.count(params);
        return new PagedData<>(data, totalCount);
    }
}
