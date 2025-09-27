package nirmalya.aathithya.webmodule.chemist.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ChemistManageMedicineModel {
	private String pharmacyId;
	private String medicineId;
	private String medicine;
	private String batchNo;
	private String stripPrice;
	private String discount;
	private String medicineStock;
	private String manufacturingDate;
	private String manufacturingNo;
	private String expiryDate;
	private String stripQuantity;
	
	public String getPharmacyId() {
		return pharmacyId;
	}
	public void setPharmacyId(String pharmacyId) {
		this.pharmacyId = pharmacyId;
	}
	public String getMedicine() {
		return medicine;
	}
	public void setMedicine(String medicine) {
		this.medicine = medicine;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public String getStripPrice() {
		return stripPrice;
	}
	public void setStripPrice(String stripPrice) {
		this.stripPrice = stripPrice;
	}
	public String getDiscount() {
		return discount;
	}
	public void setDiscount(String discount) {
		this.discount = discount;
	}
	public String getMedicineStock() {
		return medicineStock;
	}
	public void setMedicineStock(String medicineStock) {
		this.medicineStock = medicineStock;
	}
	public String getManufacturingDate() {
		return manufacturingDate;
	}
	public void setManufacturingDate(String manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}
	public String getManufacturingNo() {
		return manufacturingNo;
	}
	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}
	public String getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getStripQuantity() {
		return stripQuantity;
	}
	public void setStripQuantity(String stripQuantity) {
		this.stripQuantity = stripQuantity;
	}
	
	public String getMedicineId() {
		return medicineId;
	}
	public void setMedicineId(String medicineId) {
		this.medicineId = medicineId;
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
