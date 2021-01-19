package com.gergo.sb.dinnerboss.repository.customer;

import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CreateCustomerDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerProfileDO;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerSearchParams;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface CustomerDaoMapper {

    void create(CreateCustomerDO createCustomerDO);

    CustomerProfileDO getByEmail(Map<String, Object> params);

    List<CustomerProfileDO> page(@Param("page") PagedRequest page,@Param("param") CustomerSearchParams params);

    Long count(@Param("param") CustomerSearchParams params);
}
