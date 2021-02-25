package com.gergo.sb.dinnerboss.serviceapiimpl.service.storage;

import com.gergo.sb.dinnerboss.serviceapi.service.common.PagedRequest;
import com.gergo.sb.dinnerboss.serviceapi.service.common.RemoteBaseResponse;
import com.gergo.sb.dinnerboss.serviceapi.service.storage.*;

public class StorageServiceApiImpl implements StorageServiceApi {

    private StorageDao storageDao;

    public StorageServiceApiImpl(StorageDao storageDao) {
        this.storageDao = storageDao;
    }

    @Override
    public RemoteBaseResponse createStorage(Long storeId) {
        storageDao.create(storeId);
        return new RemoteBaseResponse(0);
    }

    @Override
    public void deleteStorage(Long id) {
        storageDao.delete(id);
    }

    @Override
    public RemoteBaseResponse registerCommodity(RegisterDO request) {
        storageDao.registerCommodity(request);
        return new RemoteBaseResponse(0);
    }

    @Override
    public PageRemoteCommRegistrationResponse page(PagedRequest page, PageRemoteCommRegistrationsSearch params) {
        var data = storageDao.page(page, params);
        return new PageRemoteCommRegistrationResponse(0, data.getData(), data.getTotalCount());
    }

    @Override
    public RemoteBaseResponse registerTool(RegisterDO request) {
        storageDao.registerTool(request);
        return new RemoteBaseResponse(0);
    }

    @Override
    public PageRemoteCommRegistrationResponse pageToolReg(PagedRequest page, PageRemoteCommRegistrationsSearch params) {
        var data = storageDao.pageToolReg(page, params);
        return new PageRemoteCommRegistrationResponse(0, data.getData(), data.getTotalCount());
    }

    @Override
    public ListCommodityByStorageRemoteResponse listCommodityByStorage(Long storageId) {

        var responseData = storageDao.listCommodityByStorage(storageId);
        return new ListCommodityByStorageRemoteResponse(0,responseData);
    }

    @Override
    public ListCommodityByStorageRemoteResponse listToolByStorage(Long storageId) {
        var responseData = storageDao.listToolByStorage(storageId);
        return new ListCommodityByStorageRemoteResponse(0,responseData);
    }

    @Override
    public GetAllByStoreRemoteResponse getAllByStore(Long storeId) {
        var responseData = storageDao.getAllByStore(storeId);
        return new GetAllByStoreRemoteResponse(0,responseData);
    }

    @Override
    public ListCommodityByStorageRemoteResponse getConsumableCommodities(Long storageId,Long limit) {
        var responseData = storageDao.getConsumableCommodities(storageId,limit);
        return new ListCommodityByStorageRemoteResponse(0,responseData);
    }
}
