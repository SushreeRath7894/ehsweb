package nirmalya.aathithya.webmodule.vle.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VleBookingListModel {
	
	private String bookingId;
	private String patientId;
	private String patientName;
	private String bookingDate;
	private String bookingTime;
	private String priceOne;
	private String priceTwo;
	private String totalprice;
	
	private String testWise;
	private String testName;
	
	private String status;
	private String packageId;
	private String vleId;
	private String vleName;
	private String minimumSchemeDiscount;
	private String billDiscount;
	private String discountStatus;
	
	private List<PackageListModel> packageList;
	
	public VleBookingListModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}
	public String getBookingTime() {
		return bookingTime;
	}
	public void setBookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
	}
	public String getPriceOne() {
		return priceOne;
	}
	public void setPriceOne(String priceOne) {
		this.priceOne = priceOne;
	}
	public String getPriceTwo() {
		return priceTwo;
	}
	public void setPriceTwo(String priceTwo) {
		this.priceTwo = priceTwo;
	}
	
	public String getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(String totalprice) {
		this.totalprice = totalprice;
	}
	
	public String getTestWise() {
		return testWise;
	}
	public void setTestWise(String testWise) {
		this.testWise = testWise;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getPackageId() {
		return packageId;
	}
	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}
	
	public List<PackageListModel> getPackageList() {
		return packageList;
	}
	public void setPackageList(List<PackageListModel> packageList) {
		this.packageList = packageList;
	}
	
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getVleName() {
		return vleName;
	}
	public void setVleName(String vleName) {
		this.vleName = vleName;
	}
	
	public String getMinimumSchemeDiscount() {
		return minimumSchemeDiscount;
	}
	public void setMinimumSchemeDiscount(String minimumSchemeDiscount) {
		this.minimumSchemeDiscount = minimumSchemeDiscount;
	}
	
	public String getBillDiscount() {
		return billDiscount;
	}
	public void setBillDiscount(String billDiscount) {
		this.billDiscount = billDiscount;
	}
	
	public String getDiscountStatus() {
		return discountStatus;
	}
	public void setDiscountStatus(String discountStatus) {
		this.discountStatus = discountStatus;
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
