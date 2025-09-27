package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class InvoiceModel {
	private String organizationName;
	private String name;
	private String userid;
	private String mob;
	private String date;
	private String medicineName;
	private String stripPrice;;
	private String quantityAssigned;
	private String pill;
	private String orderQuantity;
	private String availableStrip;
	private String discount;
	private String totalPrice;
	private String orderId;
	private String uhid;
	
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getUhid() {
		return uhid;
	}
	public void setUhid(String uhid) {
		this.uhid = uhid;
	}
	public String getOrganizationName() {
		return organizationName;
	}
	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getMedicineName() {
		return medicineName;
	}
	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}
	public String getStripPrice() {
		return stripPrice;
	}
	public void setStripPrice(String stripPrice) {
		this.stripPrice = stripPrice;
	}
	
	public String getQuantityAssigned() {
		return quantityAssigned;
	}
	public void setQuantityAssigned(String quantityAssigned) {
		this.quantityAssigned = quantityAssigned;
	}
	public String getPill() {
		return pill;
	}
	public void setPill(String pill) {
		this.pill = pill;
	}
	public String getOrderQuantity() {
		return orderQuantity;
	}
	public void setOrderQuantity(String orderQuantity) {
		this.orderQuantity = orderQuantity;
	}
	public String getAvailableStrip() {
		return availableStrip;
	}
	public void setAvailableStrip(String availableStrip) {
		this.availableStrip = availableStrip;
	}
	public String getDiscount() {
		return discount;
	}
	public void setDiscount(String discount) {
		this.discount = discount;
	}
	public String getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(String totalPrice) {
		this.totalPrice = totalPrice;
	}
	
	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}
}
