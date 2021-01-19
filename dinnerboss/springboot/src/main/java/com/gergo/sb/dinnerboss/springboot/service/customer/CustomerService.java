package com.gergo.sb.dinnerboss.springboot.service.customer;

import com.gergo.sb.dinnerboss.serviceapi.service.customer.CreateRemoteCustomerRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerServiceApi;
import com.gergo.sb.dinnerboss.springboot.api.CustomerApiDelegate;
import com.gergo.sb.dinnerboss.springboot.model.*;
import com.gergo.sb.dinnerboss.springboot.service.common.PagingMapper;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class CustomerService implements CustomerApiDelegate {

    private CustomerServiceApi customerServiceApi;

    public CustomerService(CustomerServiceApi customerServiceApi) {
        this.customerServiceApi = customerServiceApi;
    }

    @Override
    public ResponseEntity<CreateCustomerResponse> createCustomer(CreateCustomerRequest request) {
        var admin = new CreateRemoteCustomerRequest(CustomerMapper.INSTANCE.map(request.getCustomer()));
        var response = customerServiceApi.createCustomer(admin);
        return ResponseEntity.ok(CustomerMapper.INSTANCE.map(response));
    }

    @Override
    public ResponseEntity<GetCustomerByEmailResponse> getCustomerByEmail(GetCustomerByEmailRequest request) {
        var response = customerServiceApi.getCustomerByEmail(request.getEmail());
        return ResponseEntity.ok(CustomerMapper.INSTANCE.map(response));
    }

    @Override
    public ResponseEntity<PageCustomersResponse> pageCustomers(PageCustomersRequest pageCustomersRequest){
        var response = customerServiceApi.page(
                PagingMapper.INSTANCE.map(pageCustomersRequest.getPage()),
                CustomerMapper.INSTANCE.map(pageCustomersRequest.getSearch()));
        var data = response.getData().stream()
                .map(CustomerMapper.INSTANCE::map)
                .collect(Collectors.toList());
        return ResponseEntity.ok(CustomerMapper.INSTANCE.map(response));
    }
}
