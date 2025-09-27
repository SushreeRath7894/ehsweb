package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ViewManageTestModel {
	
	public String testId;
	public String schemeName;
	public String schemeType;
	public String schemePrice;
	public String testDiscount;
	public String countrys;
	public String states;
	public String districts;
	public String citys;
	public String vleName;
	public String address;
	public String groupName;
	public String testName;
	public String groupPrice;
	public String type;
	public ViewManageTestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getSchemeName() {
		return schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}
	public String getSchemeType() {
		return schemeType;
	}
	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}
	public String getSchemePrice() {
		return schemePrice;
	}
	public void setSchemePrice(String schemePrice) {
		this.schemePrice = schemePrice;
	}
	public String getTestDiscount() {
		return testDiscount;
	}
	public void setTestDiscount(String testDiscount) {
		this.testDiscount = testDiscount;
	}
	public String getCountrys() {
		return countrys;
	}
	public void setCountrys(String countrys) {
		this.countrys = countrys;
	}
	public String getStates() {
		return states;
	}
	public void setStates(String states) {
		this.states = states;
	}
	public String getDistricts() {
		return districts;
	}
	public void setDistricts(String districts) {
		this.districts = districts;
	}
	public String getCitys() {
		return citys;
	}
	public void setCitys(String citys) {
		this.citys = citys;
	}
	public String getVleName() {
		return vleName;
	}
	public void setVleName(String vleName) {
		this.vleName = vleName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getGroupPrice() {
		return groupPrice;
	}
	public void setGroupPrice(String groupPrice) {
		this.groupPrice = groupPrice;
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
