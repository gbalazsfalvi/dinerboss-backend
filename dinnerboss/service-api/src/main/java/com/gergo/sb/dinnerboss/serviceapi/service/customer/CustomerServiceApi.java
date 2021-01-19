package com.gergo.sb.dinnerboss.serviceapi.service.customer;


import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedData;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;

public interface CustomerServiceApi {
    CreateRemoteCustomerResponse createCustomer(CreateRemoteCustomerRequest admin);

    GetRemoteCustomerByEmailResponse getCustomerByEmail(String email);

    PageRemoteCustomerResponse page(PagedRequest page,CustomerSearchParams params);

}
