package com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.authentication.loginaction;

import com.gergo.sb.dinnerboss.serviceapi.rc.exception.UserExistException;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.Admin;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.AdminDetails;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.CreateAdminDO;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.dao.AdminDao;

import java.util.Optional;

public class AdminAuthenticationImpl implements AdminAuthenticator {
    private AdminDao adminDao;

    public AdminAuthenticationImpl(AdminDao adminDao) {
        this.adminDao = adminDao;
    }

    @Override
    public Optional<AdminDetails> authenticate(String adminId, String password) {
       return null;
    }

    public AdminDetails authenticateAdmin(AdminDetails request) {
    return null;

    }




}