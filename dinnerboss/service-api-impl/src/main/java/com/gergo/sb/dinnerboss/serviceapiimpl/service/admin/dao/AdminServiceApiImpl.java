package com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.dao;

import com.gergo.sb.dinnerboss.serviceapi.log.Log;
import com.gergo.sb.dinnerboss.serviceapi.service.admin.*;


public class AdminServiceApiImpl implements AdminServiceApi {

    private AdminDao adminDao;

    public AdminServiceApiImpl(AdminDao adminDao) {
        this.adminDao = adminDao;
    }

    @Override
    @Log
    public CreateRemoteAdminResponse createAdmin(CreateRequest request) {
        var admin = request.getAdmin();
        adminDao.create(admin);
        return new CreateRemoteAdminResponse(0);
    }



}
