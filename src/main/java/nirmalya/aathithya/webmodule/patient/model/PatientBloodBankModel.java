package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PatientBloodBankModel {
	private String id;
	private String name;
	private String patientId;
	private String date;
	private String note;
	private String bloodId;
	private String bloodNote;
	private String status;
	private String orderId;
	private String bloodGroupName;
	
	private String regdCount;
	private String reqCount;
	private String approveCount;
	private String pendingCount;
	private String completeCount;
	private String donateCount;
	private String availableCount;
	private String wastedCount;
	
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getBloodGroupName() {
		return bloodGroupName;
	}

	public void setBloodGroupName(String bloodGroupName) {
		this.bloodGroupName = bloodGroupName;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getBloodId() {
		return bloodId;
	}

	public void setBloodId(String bloodId) {
		this.bloodId = bloodId;
	}

	public String getBloodNote() {
		return bloodNote;
	}

	public void setBloodNote(String bloodNote) {
		this.bloodNote = bloodNote;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRegdCount() {
		return regdCount;
	}

	public void setRegdCount(String regdCount) {
		this.regdCount = regdCount;
	}

	public String getReqCount() {
		return reqCount;
	}

	public void setReqCount(String reqCount) {
		this.reqCount = reqCount;
	}

	public String getApproveCount() {
		return approveCount;
	}

	public void setApproveCount(String approveCount) {
		this.approveCount = approveCount;
	}

	public String getPendingCount() {
		return pendingCount;
	}

	public void setPendingCount(String pendingCount) {
		this.pendingCount = pendingCount;
	}

	public String getCompleteCount() {
		return completeCount;
	}

	public void setCompleteCount(String completeCount) {
		this.completeCount = completeCount;
	}

	public String getDonateCount() {
		return donateCount;
	}

	public void setDonateCount(String donateCount) {
		this.donateCount = donateCount;
	}

	public String getAvailableCount() {
		return availableCount;
	}

	public void setAvailableCount(String availableCount) {
		this.availableCount = availableCount;
	}

	public String getWastedCount() {
		return wastedCount;
	}

	public void setWastedCount(String wastedCount) {
		this.wastedCount = wastedCount;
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
