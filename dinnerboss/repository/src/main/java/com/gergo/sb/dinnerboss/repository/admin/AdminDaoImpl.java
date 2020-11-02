package com.gergo.sb.dinnerboss.repository.admin;


import com.gergo.sb.dinnerboss.serviceapi.service.admin.CreateAdminDO;
import com.gergo.sb.dinnerboss.serviceapiimpl.service.admin.dao.AdminDao;

public class AdminDaoImpl implements AdminDao {
    private AdminDaoMapper adminDaoMapper;

    public AdminDaoImpl(AdminDaoMapper adminDaoMapper) {
        this.adminDaoMapper = adminDaoMapper;
    }

    @Override
    public void create(CreateAdminDO createAdminDO) {
        adminDaoMapper.create(createAdminDO);
    }
}
