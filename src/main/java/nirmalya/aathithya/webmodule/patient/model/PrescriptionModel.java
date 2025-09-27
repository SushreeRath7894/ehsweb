package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PrescriptionModel {
	private BigInteger userId;
	private String doctorId;
	private String doctorName;
	private String doctorAddress;
	private String doctorEducation;
	private String doctorMobno;
	private String prescriptionDate;
	private String patientName;
	private String age;
	private String medicineName;
	private String medicingTiming;
	private String medicineType;
	private String dosage;
	private String remark;
	
	private String finalAddress;
	
	private String testName;
	private String testDate;
	private String testGroup;
	
	private String type;
	private String dsign;
	private String pmob;
	private String pgendr;
	private String pdob;
	private String apnt_no;
	private String opd_ids;
	
	public BigInteger getUserId() {
		return userId;
	}

	public void setUserId(BigInteger userId) {
		this.userId = userId;
	}

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getDoctorAddress() {
		return doctorAddress;
	}

	public void setDoctorAddress(String doctorAddress) {
		this.doctorAddress = doctorAddress;
	}

	public String getDoctorEducation() {
		return doctorEducation;
	}

	public void setDoctorEducation(String doctorEducation) {
		this.doctorEducation = doctorEducation;
	}

	public String getDoctorMobno() {
		return doctorMobno;
	}

	public void setDoctorMobno(String doctorMobno) {
		this.doctorMobno = doctorMobno;
	}

	public String getPrescriptionDate() {
		return prescriptionDate;
	}

	public void setPrescriptionDate(String prescriptionDate) {
		this.prescriptionDate = prescriptionDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getMedicineName() {
		return medicineName;
	}

	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}

	public String getMedicineType() {
		return medicineType;
	}

	public void setMedicineType(String medicineType) {
		this.medicineType = medicineType;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getMedicingTiming() {
		return medicingTiming;
	}

	public void setMedicingTiming(String medicingTiming) {
		this.medicingTiming = medicingTiming;
	}

	public String getFinalAddress() {
		return finalAddress;
	}

	public void setFinalAddress(String finalAddress) {
		this.finalAddress = finalAddress;
	}
	
	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestDate() {
		return testDate;
	}

	public void setTestDate(String testDate) {
		this.testDate = testDate;
	}

	public String getTestGroup() {
		return testGroup;
	}

	public void setTestGroup(String testGroup) {
		this.testGroup = testGroup;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDsign() {
		return dsign;
	}

	public void setDsign(String dsign) {
		this.dsign = dsign;
	}

	public String getPmob() {
		return pmob;
	}

	public void setPmob(String pmob) {
		this.pmob = pmob;
	}

	public String getPgendr() {
		return pgendr;
	}

	public void setPgendr(String pgendr) {
		this.pgendr = pgendr;
	}

	public String getPdob() {
		return pdob;
	}

	public void setPdob(String pdob) {
		this.pdob = pdob;
	}

	public String getApnt_no() {
		return apnt_no;
	}

	public void setApnt_no(String apnt_no) {
		this.apnt_no = apnt_no;
	}

	public String getOpd_ids() {
		return opd_ids;
	}

	public void setOpd_ids(String opd_ids) {
		this.opd_ids = opd_ids;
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
