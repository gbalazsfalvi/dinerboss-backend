package com.gergo.sb.dinnerboss.serviceapiimpl.service.customer;

import com.gergo.sb.dinnerboss.serviceapi.log.Log;
import com.gergo.sb.dinnerboss.serviceapi.rc.exception.UserExistException;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.CreateRemoteAdminResponse;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.CreateRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.GetRemoteAdminResponse;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedData;
import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.*;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.customer.dao.CustomerDao;

public class CustomerServiceApiImpl implements CustomerServiceApi {

    private CustomerDao customerDao;

    public CustomerServiceApiImpl(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    @Override
    @Log
    public CreateRemoteCustomerResponse createCustomer(CreateRemoteCustomerRequest admin) {
        var checkAdmin = customerDao.getByEmail(admin.getCustomer().getEmail());
        if(checkAdmin!=null){
            throw new UserExistException();
        }
        var customer = admin.getCustomer();
        customerDao.create(customer);
        return new CreateRemoteCustomerResponse(0);
    }

    @Override
    @Log
    public GetRemoteCustomerByEmailResponse getCustomerByEmail(String email) {
        var response = customerDao.getByEmail(email);
        if(response==null){
            throw new UserExistException();
        }
        return new GetRemoteCustomerByEmailResponse(0,response);
    }

    @Override
    public PageRemoteCustomerResponse page(PagedRequest page, CustomerSearchParams params) {
        var data = customerDao.page(page,params);
        return new PageRemoteCustomerResponse(0,data.getData(),data.getTotalCount());
    }


}
