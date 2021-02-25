package com.gergo.sb.dinnerboss.serviceapi.service.storage;

import java.util.List;

public class GetAllByStoreRemoteResponse {

    private Integer rc;
    private List<Long> storeIds = null;

    public GetAllByStoreRemoteResponse() {
    }

    public GetAllByStoreRemoteResponse(Integer rc, List<Long> storeIds) {
        this.rc = rc;
        this.storeIds = storeIds;
    }

    public Integer getRc() {
        return rc;
    }

    public void setRc(Integer rc) {
        this.rc = rc;
    }

    public List<Long> getStoreIds() {
        return storeIds;
    }

    public void setStoreIds(List<Long> storeIds) {
        this.storeIds = storeIds;
    }
}
