package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;


public class LabTestReportModel {
	private String patientId;
	private String patientName;
	private String patientAge;
	private String age;
	private String gender;
	private String weight;
	private String height;
	private String testDate;
	private String phc;
	private String mob;
	private String address;
	private String bloodGrp;
	private String digital_signature;
	private String approvedBy;
	
	private String grpOrder;
	private String grpName;
	private String testName;
	private String testUnit;
	private String range;
	private String actualValue;
	private String adhaar;
	private String healthImage;
	private String regNo;
	private String nadiSts;
	private String spiroSts;
	public LabTestReportModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getGrpOrder() {
		return grpOrder;
	}
	public void setGrpOrder(String grpOrder) {
		this.grpOrder = grpOrder;
	}
	public String getGrpName() {
		return grpName;
	}
	public void setGrpName(String grpName) {
		this.grpName = grpName;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getTestUnit() {
		return testUnit;
	}
	public void setTestUnit(String testUnit) {
		this.testUnit = testUnit;
	}
	public String getRange() {
		return range;
	}
	public void setRange(String range) {
		this.range = range;
	}

	public String getActualValue() {
		return actualValue;
	}
	public void setActualValue(String actualValue) {
		this.actualValue = actualValue;
	}

	private List<PatientTestNameModel> testgroup;

	public List<PatientTestNameModel> getTestgroup() {
		return testgroup;
	}
	public void setTestgroup(List<PatientTestNameModel> testgroup) {
		this.testgroup = testgroup;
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
	
	public String getPatientAge() {
		return patientAge;
	}

	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}

	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getHeight() {
		return height;
	}
	public void setHeight(String height) {
		this.height = height;
	}
	public String getTestDate() {
		return testDate;
	}
	public void setTestDate(String testDate) {
		this.testDate = testDate;
	}
	public String getPhc() {
		return phc;
	}
	public void setPhc(String phc) {
		this.phc = phc;
	}
	
	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBloodGrp() {
		return bloodGrp;
	}

	public void setBloodGrp(String bloodGrp) {
		this.bloodGrp = bloodGrp;
	}

	public String getAdhaar() {
		return adhaar;
	}

	public void setAdhaar(String adhaar) {
		this.adhaar = adhaar;
	}

	public String getHealthImage() {
		return healthImage;
	}

	public void setHealthImage(String healthImage) {
		this.healthImage = healthImage;
	}

	public String getDigital_signature() {
		return digital_signature;
	}

	public void setDigital_signature(String digital_signature) {
		this.digital_signature = digital_signature;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public String getNadiSts() {
		return nadiSts;
	}

	public void setNadiSts(String nadiSts) {
		this.nadiSts = nadiSts;
	}

	public String getSpiroSts() {
		return spiroSts;
	}

	public void setSpiroSts(String spiroSts) {
		this.spiroSts = spiroSts;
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
