package nirmalya.aathithya.webmodule.vlelab.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PackageListModel {

	private String packageId;
	private String packageName;
	private String genericTestName;
	private String ehsTestName;
	private String price;
	private String vleid;
	

	private String testId;
	private String GroupName;
	private String testName;
	private String testPrice;
	public String getPackageId() {
		return packageId;
	}
	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}
	public String getPackageName() {
		return packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	public String getGenericTestName() {
		return genericTestName;
	}
	public void setGenericTestName(String genericTestName) {
		this.genericTestName = genericTestName;
	}
	public String getEhsTestName() {
		return ehsTestName;
	}
	public void setEhsTestName(String ehsTestName) {
		this.ehsTestName = ehsTestName;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getVleid() {
		return vleid;
	}
	public void setVleid(String vleid) {
		this.vleid = vleid;
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getGroupName() {
		return GroupName;
	}
	public void setGroupName(String groupName) {
		GroupName = groupName;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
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
