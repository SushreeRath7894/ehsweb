package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;
import java.util.List;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import com.fasterxml.jackson.databind.ObjectMapper;


public class ManageTestToVleModel {
	public String stakeholderId;
	public String stkholderName;
	public String stkholderAdress;
	public String stkholderMobNo;
	public String stkholderDesignation;
	public String stkholderEmail;
	public String percentage;
	
	public String schemeId;
	public String schemeName;
	public String schemeType;
	public String status;
	

	public String country;
	public String vleName;
	public String address;
	public String state;
	
	public String vleId;
	public String pckgId;
	public String packageName;
	public String pckgPrice;
	public String packageDiscount;
	
	public String testListId;
	public String groupId;
	public String testIdScheme;
	public String genericTestId;
	public String testNameScheme;
	public String testPrice;
	
	public String countrySid;
	public String stateSid;
	public String distId;
	
	public String gender;
	public String dist;
	
	

	private String testId;
	private String ehsGenericName;
	private String testNameehs;
	public String stakeholderId1;
	private List<TestListModel> testList;
	private List<TestListModel> stakelist;
	private List<TestListModel> packageList;
	
	public String minDeposit;
	public String minBalance;
	public String percentageWarning;
	public String minimumDiscount;
	
	public ManageTestToVleModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<TestListModel> getPackageList() {
		return packageList;
	}
	public void setPackageList(List<TestListModel> packageList) {
		this.packageList = packageList;
	}

	public List<TestListModel> getTestList() {
		return testList;
	}
	public void setTestList(List<TestListModel> testList) {
		this.testList = testList;
	}
	public List<TestListModel> getStakelist() {
		return stakelist;
	}
	public void setStakelist(List<TestListModel> stakelist) {
		this.stakelist = stakelist;
	}

	public String getStakeholderId1() {
		return stakeholderId1;
	}

	public void setStakeholderId1(String stakeholderId1) {
		this.stakeholderId1 = stakeholderId1;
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
	public String getStkholderAdress() {
		return stkholderAdress;
	}
	public void setStkholderAdress(String stkholderAdress) {
		this.stkholderAdress = stkholderAdress;
	}
	public String getStkholderMobNo() {
		return stkholderMobNo;
	}
	public void setStkholderMobNo(String stkholderMobNo) {
		this.stkholderMobNo = stkholderMobNo;
	}
	public String getStkholderDesignation() {
		return stkholderDesignation;
	}
	public void setStkholderDesignation(String stkholderDesignation) {
		this.stkholderDesignation = stkholderDesignation;
	}
	public String getStkholderEmail() {
		return stkholderEmail;
	}
	public void setStkholderEmail(String stkholderEmail) {
		this.stkholderEmail = stkholderEmail;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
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
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getPckgId() {
		return pckgId;
	}
	public void setPckgId(String pckgId) {
		this.pckgId = pckgId;
	}
	public String getPackageName() {
		return packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	public String getPckgPrice() {
		return pckgPrice;
	}
	public void setPckgPrice(String pckgPrice) {
		this.pckgPrice = pckgPrice;
	}
	public String getPackageDiscount() {
		return packageDiscount;
	}
	public void setPackageDiscount(String packageDiscount) {
		this.packageDiscount = packageDiscount;
	}
	
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	public String getTestIdScheme() {
		return testIdScheme;
	}
	public void setTestIdScheme(String testIdScheme) {
		this.testIdScheme = testIdScheme;
	}
	public String getGenericTestId() {
		return genericTestId;
	}
	public void setGenericTestId(String genericTestId) {
		this.genericTestId = genericTestId;
	}
	public String getTestNameScheme() {
		return testNameScheme;
	}
	public void setTestNameScheme(String testNameScheme) {
		this.testNameScheme = testNameScheme;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}
	
	public String getTestListId() {
		return testListId;
	}
	public void setTestListId(String testListId) {
		this.testListId = testListId;
	}
	
	
	public String getCountrySid() {
		return countrySid;
	}
	public void setCountrySid(String countrySid) {
		this.countrySid = countrySid;
	}
	public String getStateSid() {
		return stateSid;
	}
	public void setStateSid(String stateSid) {
		this.stateSid = stateSid;
	}
	public String getDistId() {
		return distId;
	}
	public void setDistId(String distId) {
		this.distId = distId;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDist() {
		return dist;
	}
	public void setDist(String dist) {
		this.dist = dist;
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
	


	public String getMinDeposit() {
		return minDeposit;
	}

	public void setMinDeposit(String minDeposit) {
		this.minDeposit = minDeposit;
	}

	public String getMinBalance() {
		return minBalance;
	}

	public void setMinBalance(String minBalance) {
		this.minBalance = minBalance;
	}
	

	public String getPercentageWarning() {
		return percentageWarning;
	}

	public void setPercentageWarning(String percentageWarning) {
		this.percentageWarning = percentageWarning;
	}

	public String getMinimumDiscount() {
		return minimumDiscount;
	}

	public void setMinimumDiscount(String minimumDiscount) {
		this.minimumDiscount = minimumDiscount;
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
