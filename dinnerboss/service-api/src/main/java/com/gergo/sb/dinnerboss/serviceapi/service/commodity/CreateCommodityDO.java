package com.gergo.sb.dinnerboss.serviceapi.service.commodity;

public class CreateCommodityDO {

    private String name;

    private Long purchasePrice;

    private String unit;

    private Long warranty;

    private Long compId;

    public CreateCommodityDO() {
    }

    public CreateCommodityDO(String name, Long purchasePrice, String unit, Long warranty) {
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.unit = unit;
        this.warranty = warranty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(Long purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Long getWarranty() {
        return warranty;
    }

    public void setWarranty(Long warranty) {
        this.warranty = warranty;
    }

    public Long getCompId() {
        return compId;
    }

    public void setCompId(Long compId) {
        this.compId = compId;
    }
}
