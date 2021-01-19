package com.gergo.sb.dinnerboss.springboot.config;


import com.gergo.sb.dinnerboss.repository.admin.AdminDaoImpl;
import com.gergo.sb.dinnerboss.repository.admin.AdminDaoMapper;
import com.gergo.sb.dinnerboss.repository.admin.AdminSessionDaoImpl;
import com.gergo.sb.dinnerboss.repository.admin.AdminSessionDaoMapper;
import com.gergo.sb.dinnerboss.repository.auth.AuthDaoImpl;
import com.gergo.sb.dinnerboss.repository.auth.AuthDaoMapper;
import com.gergo.sb.dinnerboss.repository.customer.CustomerDaoImpl;
import com.gergo.sb.dinnerboss.repository.customer.CustomerDaoMapper;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.AdminServiceApi;
import com.gergo.sb.dinnerboss.serviceapi.service.auth.AuthServiceApi;
import com.gergo.sb.dinnerboss.serviceapi.service.customer.CustomerServiceApi;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.dao.AdminDao;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.dao.AdminServiceApiImpl;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.auth.dao.AuthDao;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.auth.dao.AuthServiceApiImpl;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.customer.CustomerServiceApiImpl;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.customer.dao.CustomerDao;
import com.gergo.sb.dinnerboss.springboot.api.AdminApiDelegate;
import com.gergo.sb.dinnerboss.springboot.api.CustomerApiDelegate;
import com.gergo.sb.dinnerboss.springboot.api.SuperadminApiDelegate;
import com.gergo.sb.dinnerboss.springboot.service.AdminService;
import com.gergo.sb.dinnerboss.springboot.service.auth.AuthenticationService;
import com.gergo.sb.dinnerboss.springboot.service.customer.CustomerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConf {

    /*
        Service
     */
//    @Bean
//    public AdminService adminService(AccountDao accountDao, DeviceDao deviceDao) {
//        return new AccountServiceImpl(accountDao, deviceDao);
//    }

    @Bean
    SuperadminApiDelegate authApiDelegate(AuthServiceApi authServiceApi) {
        return new AuthenticationService(authServiceApi);
    }

    @Bean
    AdminApiDelegate testApiDelegate(AdminServiceApi adminServiceApi){
        return new AdminService(adminServiceApi);
    }

    @Bean
    CustomerApiDelegate customerApiDelegate(CustomerServiceApi customerServiceApi){
        return new CustomerService(customerServiceApi);
    }

    /*
        Dao
     */
    @Bean
    public AdminDao adminDao(AdminDaoMapper adminDaoMapper) {
        return new AdminDaoImpl(adminDaoMapper);
    }
    @Bean
    public CustomerDao customerDao(CustomerDaoMapper customerDaoMapper) {
        return new CustomerDaoImpl(customerDaoMapper);
    }
    @Bean
    public AuthDao authDao(AuthDaoMapper authDaoMapper) {
        return new AuthDaoImpl(authDaoMapper);
    }

    @Bean
    AdminSessionDaoImpl sessionDao(AdminSessionDaoMapper adminSessionDaoMapper) {
        return new AdminSessionDaoImpl(adminSessionDaoMapper);
    }


    /*
        End of dao
     */
    @Bean
    AdminServiceApi adminServiceApi(AdminDao adminDao) {
        return new AdminServiceApiImpl(adminDao);
    }
    @Bean
    CustomerServiceApi customerServiceApi(CustomerDao customerDao) {
        return new CustomerServiceApiImpl(customerDao);
    }
    @Bean
    AuthServiceApi authServiceApi(AuthDao authDao) {
        return new AuthServiceApiImpl(authDao);
    }
}
