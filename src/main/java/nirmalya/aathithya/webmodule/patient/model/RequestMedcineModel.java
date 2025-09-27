package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RequestMedcineModel {
	private String srlno;
	private String srno;
	private String chemistid;
	private String patientId;
	private String medicineids;
	private String patientNote;
	private String orderquantityprice;
	private String totalprice;
	
	
	public String getSrlno() {
		return srlno;
	}
	public void setSrlno(String srlno) {
		this.srlno = srlno;
	}
	public String getSrno() {
		return srno;
	}
	public void setSrno(String srno) {
		this.srno = srno;
	}
	public String getChemistid() {
		return chemistid;
	}
	public void setChemistid(String chemistid) {
		this.chemistid = chemistid;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getMedicineids() {
		return medicineids;
	}
	public void setMedicineids(String medicineids) {
		this.medicineids = medicineids;
	}
	public String getPatientNote() {
		return patientNote;
	}
	public void setPatientNote(String patientNote) {
		this.patientNote = patientNote;
	}
	
	public String getOrderquantityprice() {
		return orderquantityprice;
	}
	public void setOrderquantityprice(String orderquantityprice) {
		this.orderquantityprice = orderquantityprice;
	}
	
	public String getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(String totalprice) {
		this.totalprice = totalprice;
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
