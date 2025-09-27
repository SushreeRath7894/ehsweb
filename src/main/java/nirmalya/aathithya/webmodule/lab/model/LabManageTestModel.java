package nirmalya.aathithya.webmodule.lab.model;

import java.util.List;

import nirmalya.aathithya.webmodule.lab.model.LabManageTestListModel;

public class LabManageTestModel {
	public String groupName;
	public String testId;
	public String testName;
	public String packagelist;
	public String packagePrice;
	public String testPrice;
	public String testDiscount;
	public String labId;
	public String testDiscounts;
	public String packageId;
	public String userName;
	public String healthDate;
	public String healthTime;
	public String healthAddress;
	public String packagelistId;
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	private List<LabManageTestListModel> packageLists;
	public LabManageTestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getPackagelist() {
		return packagelist;
	}
	public void setPackagelist(String packagelist) {
		this.packagelist = packagelist;
	}
	public String getPackagePrice() {
		return packagePrice;
	}
	public void setPackagePrice(String packagePrice) {
		this.packagePrice = packagePrice;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}
	public String getTestDiscount() {
		return testDiscount;
	}
	public void setTestDiscount(String testDiscount) {
		this.testDiscount = testDiscount;
	}
	public String getLabId() {
		return labId;
	}
	public void setLabId(String labId) {
		this.labId = labId;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getTestDiscounts() {
		return testDiscounts;
	}
	public void setTestDiscounts(String testDiscounts) {
		this.testDiscounts = testDiscounts;
	}
	public List<LabManageTestListModel> getPackageLists() {
		return packageLists;
	}
	public void setPackageLists(List<LabManageTestListModel> packageLists) {
		this.packageLists = packageLists;
	}
	public String getPackageId() {
		return packageId;
	}
	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}
	public String getHealthDate() {
		return healthDate;
	}
	public void setHealthDate(String healthDate) {
		this.healthDate = healthDate;
	}
	public String getHealthTime() {
		return healthTime;
	}
	public void setHealthTime(String healthTime) {
		this.healthTime = healthTime;
	}
	public String getHealthAddress() {
		return healthAddress;
	}
	public void setHealthAddress(String healthAddress) {
		this.healthAddress = healthAddress;
	}
	public String getPackagelistId() {
		return packagelistId;
	}
	public void setPackagelistId(String packagelistId) {
		this.packagelistId = packagelistId;
	}
	
	
}
