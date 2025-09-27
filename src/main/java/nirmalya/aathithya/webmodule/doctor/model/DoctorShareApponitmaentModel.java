package nirmalya.aathithya.webmodule.doctor.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class DoctorShareApponitmaentModel {
	
	private String userid;
	private String uhidNo;
	private String doctorReceptionId;
	private String doctorReceptionName;
	private String doctorReceptionNote;
	private String currentDate;
	private String refSatus;
	private String uhidNoId;
	
	
	public String getUhidNoId() {
		return uhidNoId;
	}
	public void setUhidNoId(String uhidNoId) {
		this.uhidNoId = uhidNoId;
	}
	public String getRefSatus() {
		return refSatus;
	}
	public void setRefSatus(String refSatus) {
		this.refSatus = refSatus;
	}
	public String getCurrentDate() {
		return currentDate;
	}
	public void setCurrentDate(String currentDate) {
		this.currentDate = currentDate;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getUhidNo() {
		return uhidNo;
	}
	public void setUhidNo(String uhidNo) {
		this.uhidNo = uhidNo;
	}
	public String getDoctorReceptionId() {
		return doctorReceptionId;
	}
	public void setDoctorReceptionId(String doctorReceptionId) {
		this.doctorReceptionId = doctorReceptionId;
	}
	public String getDoctorReceptionName() {
		return doctorReceptionName;
	}
	public void setDoctorReceptionName(String doctorReceptionName) {
		this.doctorReceptionName = doctorReceptionName;
	}
	public String getDoctorReceptionNote() {
		return doctorReceptionNote;
	}
	public void setDoctorReceptionNote(String doctorReceptionNote) {
		this.doctorReceptionNote = doctorReceptionNote;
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
