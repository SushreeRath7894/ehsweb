package nirmalya.aathithya.webmodule.reception.model;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;

public class ReceptionDashboardModel {
	private String id;
	private String receptionId;
	private String receptionName;
	private String patientId;
	private String patientName;
	private String doctorId;
	private String docName;
	private String speciality;
	private String avadocName;
	private String slottime;
	private String slotfrm;
	private String startDt;
	private String status;
	private String uhId;
    private String notes;
    
    public BigInteger todayAppointment;
	public BigInteger noAppointmentCancel;
	public String noHospital;
	public String patientAdmsn;
	public String avlblDctr;
	public String avlblSlot;
	public String testReport;
    

	private List<DropDownModel> actionList = new ArrayList<DropDownModel>();

	public String getReceptionId() {
		return receptionId;
	}

	public void setReceptionId(String receptionId) {
		this.receptionId = receptionId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getReceptionName() {
		return receptionName;
	}

	public void setReceptionName(String receptionName) {
		this.receptionName = receptionName;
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

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}

	public String getAvadocName() {
		return avadocName;
	}

	public void setAvadocName(String avadocName) {
		this.avadocName = avadocName;
	}

	public String getSlottime() {
		return slottime;
	}

	public void setSlottime(String slottime) {
		this.slottime = slottime;
	}

	public String getSlotfrm() {
		return slotfrm;
	}

	public void setSlotfrm(String slotfrm) {
		this.slotfrm = slotfrm;
	}

	public String getStartDt() {
		return startDt;
	}

	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<DropDownModel> getActionList() {
		return actionList;
	}

	public void setActionList(List<DropDownModel> actionList) {
		this.actionList = actionList;
	}

	public String getUhId() {
		return uhId;
	}

	public void setUhId(String uhId) {
		this.uhId = uhId;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public BigInteger getTodayAppointment() {
		return todayAppointment;
	}

	public void setTodayAppointment(BigInteger todayAppointment) {
		this.todayAppointment = todayAppointment;
	}

	public BigInteger getNoAppointmentCancel() {
		return noAppointmentCancel;
	}

	public void setNoAppointmentCancel(BigInteger noAppointmentCancel) {
		this.noAppointmentCancel = noAppointmentCancel;
	}

	public String getNoHospital() {
		return noHospital;
	}

	public void setNoHospital(String noHospital) {
		this.noHospital = noHospital;
	}

	public String getPatientAdmsn() {
		return patientAdmsn;
	}

	public void setPatientAdmsn(String patientAdmsn) {
		this.patientAdmsn = patientAdmsn;
	}

	public String getAvlblDctr() {
		return avlblDctr;
	}

	public void setAvlblDctr(String avlblDctr) {
		this.avlblDctr = avlblDctr;
	}

	public String getAvlblSlot() {
		return avlblSlot;
	}

	public void setAvlblSlot(String avlblSlot) {
		this.avlblSlot = avlblSlot;
	}

	public String getTestReport() {
		return testReport;
	}

	public void setTestReport(String testReport) {
		this.testReport = testReport;
	}

	
}
