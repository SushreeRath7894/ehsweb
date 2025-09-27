package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class EHealthCardModel {

	private String eHealthCardNo;
	private String cardHldrName;
	private String date;
	private String profileImg;
	private String qrCode;
	private String stateLogo;
	private String stateName;
	private String sessionId;
	private String gender;
	private String dob;
	private String userId;
	private String mobile;
	private String abhaHealthId;
	private String patientId;
	private String countryName;
	private String distName;
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public EHealthCardModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String geteHealthCardNo() {
		return eHealthCardNo;
	}

	public void seteHealthCardNo(String eHealthCardNo) {
		this.eHealthCardNo = eHealthCardNo;
	}

	public String getCardHldrName() {
		return cardHldrName;
	}

	public void setCardHldrName(String cardHldrName) {
		this.cardHldrName = cardHldrName;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getProfileImg() {
		return profileImg;
	}

	public void setProfileImg(String profileImg) {
		this.profileImg = profileImg;
	}

	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}

	public String getStateLogo() {
		return stateLogo;
	}

	public void setStateLogo(String stateLogo) {
		this.stateLogo = stateLogo;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getAbhaHealthId() {
		return abhaHealthId;
	}

	public void setAbhaHealthId(String abhaHealthId) {
		this.abhaHealthId = abhaHealthId;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getDistName() {
		return distName;
	}

	public void setDistName(String distName) {
		this.distName = distName;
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
