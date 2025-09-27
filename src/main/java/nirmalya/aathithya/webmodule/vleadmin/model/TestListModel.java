package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class TestListModel {
	private String stakeholderId;
	private String stkholderName;
	private String percentage;
	private String vleId;
	private String groupId;
	private String testId;
	private String ehsGenericName;
	private String testNameehs;
	private String testPrice;
	private String key;
	private String name;
	private String code;
	private String projectId;
	private String projectName;
	private String testPricePackage;
	private String createdBy;
	private String schemeId;
	private String type;
	
	private String skuId;
	private String productId;
	private String productName;
	private String brandId;
	private String categoryId;
	private String categoryName;
	private String hsn;
	private String unit;
	private String gst;
	private String modelName;
	public TestListModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getStakeholderId() {
		return stakeholderId;
	}
	public void setStakeholderId(String stakeholderId) {
		this.stakeholderId = stakeholderId;
	}
	public String getStkholderName() {
		return stkholderName;
	}
	public void setStkholderName(String stkholderName) {
		this.stkholderName = stkholderName;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getEhsGenericName() {
		return ehsGenericName;
	}
	public void setEhsGenericName(String ehsGenericName) {
		this.ehsGenericName = ehsGenericName;
	}
	public String getTestNameehs() {
		return testNameehs;
	}
	public void setTestNameehs(String testNameehs) {
		this.testNameehs = testNameehs;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}
	
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	public String getProjectId() {
		return projectId;
	}
	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getTestPricePackage() {
		return testPricePackage;
	}
	public void setTestPricePackage(String testPricePackage) {
		this.testPricePackage = testPricePackage;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	public String getSkuId() {
		return skuId;
	}
	public void setSkuId(String skuId) {
		this.skuId = skuId;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getBrandId() {
		return brandId;
	}
	public void setBrandId(String brandId) {
		this.brandId = brandId;
	}
	public String getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getHsn() {
		return hsn;
	}
	public void setHsn(String hsn) {
		this.hsn = hsn;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getGst() {
		return gst;
	}
	public void setGst(String gst) {
		this.gst = gst;
	}
	public String getModelName() {
		return modelName;
	}
	public void setModelName(String modelName) {
		this.modelName = modelName;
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
