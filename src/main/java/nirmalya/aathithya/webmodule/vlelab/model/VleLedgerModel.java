package nirmalya.aathithya.webmodule.vlelab.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VleLedgerModel {
	private String patientName;
	private String patientId;
	private String labTechName;
	private String mobNo;
	private String credit;
	private String debit;
	private String payMode;
	private String transactionId;
	private String slNo;
	private String vleId;
	private String transactionType;
	private String transactionDetails;
	private String vleName;
	private String date;
	private String gender;
	private String age;
	private String testName;
	private String packageOrTest;
	
	private Integer slNumber;
	private String orgName;
	
	public VleLedgerModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getSlNo() {
		return slNo;
	}

	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}

	public String getVleId() {
		return vleId;
	}

	public void setVleId(String vleId) {
		this.vleId = vleId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getTransactionDetails() {
		return transactionDetails;
	}

	public void setTransactionDetails(String transactionDetails) {
		this.transactionDetails = transactionDetails;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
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
	
	public String getLabTechName() {
		return labTechName;
	}
	public void setLabTechName(String labTechName) {
		this.labTechName = labTechName;
	}
	public String getMobNo() {
		return mobNo;
	}
	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}
	public String getCredit() {
		return credit;
	}
	public void setCredit(String credit) {
		this.credit = credit;
	}
	public String getDebit() {
		return debit;
	}
	public void setDebit(String debit) {
		this.debit = debit;
	}
	
	public String getPayMode() {
		return payMode;
	}

	public void setPayMode(String payMode) {
		this.payMode = payMode;
	}
	

	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	public String getVleName() {
		return vleName;
	}
	public void setVleName(String vleName) {
		this.vleName = vleName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getPackageOrTest() {
		return packageOrTest;
	}
	public void setPackageOrTest(String packageOrTest) {
		this.packageOrTest = packageOrTest;
	}

	public Integer getSlNumber() {
		return slNumber;
	}
	public void setSlNumber(Integer slNumber) {
		this.slNumber = slNumber;
	}
	
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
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
