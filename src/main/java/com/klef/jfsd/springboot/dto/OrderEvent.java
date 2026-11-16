package com.klef.jfsd.springboot.dto;
public class OrderEvent {
    private Long productId;
    private Integer quantity;
    private String status;

    public OrderEvent() {}

    public OrderEvent(Long productId, Integer quantity, String status) {
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "OrderEvent{productId=" + productId + ", quantity=" + quantity + ", status='" + status + "'}";
    }
}
