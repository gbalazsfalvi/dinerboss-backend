package com.gergo.sb.dinnerboss.serviceapiimpl.service.customer.dao;

import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedData;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CreateCustomerDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerProfileDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerSearchParams;

import java.util.List;

public interface CustomerDao {
    void create(CreateCustomerDO customer);

    CustomerProfileDO getByEmail(String email);

    PagedData<CustomerProfileDO> page(PagedRequest page, CustomerSearchParams params);
}
