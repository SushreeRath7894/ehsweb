package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;

public class OrganDonationModel {
	private String donorName;
	private String donorType;
	private String typeUserName;
	private String dob;
	private String age;
	private String bldGrId;
	private String bldGr;
	private String mob;
	private String email;
	private String address;
	private String patientId;
	private String relation;
	private String fullAddress;
	private List<String> organList;
	private List<String> tissueList;
	private List<OrganDonationModel> witnessList;
	private String wittness1NameId;
	private String wittness1PersonId;
	private String relationid;
	private String wittness1ageId;
	private String wittness1emailId;
	private String wittness1mobileNoId;
	private String wittness1addressId;
	private String donorId;
	private String organId;
	private List<DropDownModel> donorListList;
	private List<DropDownModel> tissueLists;
	private String organHiddenId;
	private String parent;
	private String grpId;
	
	public String getDonorName() {
		return donorName;
	}


	public String getParent() {
		return parent;
	}


	public void setParent(String parent) {
		this.parent = parent;
	}


	public void setDonorName(String donorName) {
		this.donorName = donorName;
	}


	public String getDonorType() {
		return donorType;
	}


	public void setDonorType(String donorType) {
		this.donorType = donorType;
	}


	public String getTypeUserName() {
		return typeUserName;
	}


	public void setTypeUserName(String typeUserName) {
		this.typeUserName = typeUserName;
	}


	public String getDob() {
		return dob;
	}


	public void setDob(String dob) {
		this.dob = dob;
	}


	public String getAge() {
		return age;
	}


	public void setAge(String age) {
		this.age = age;
	}


	public String getBldGr() {
		return bldGr;
	}


	public void setBldGr(String bldGr) {
		this.bldGr = bldGr;
	}


	public String getMob() {
		return mob;
	}


	public void setMob(String mob) {
		this.mob = mob;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPatientId() {
		return patientId;
	}


	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}


	public String getRelation() {
		return relation;
	}


	public void setRelation(String relation) {
		this.relation = relation;
	}


	public String getFullAddress() {
		return fullAddress;
	}


	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}


	public List<String> getOrganList() {
		return organList;
	}


	public void setOrganList(List<String> organList) {
		this.organList = organList;
	}


	public List<String> getTissueList() {
		return tissueList;
	}


	public void setTissueList(List<String> tissueList) {
		this.tissueList = tissueList;
	}


	public List<OrganDonationModel> getWitnessList() {
		return witnessList;
	}


	public void setWitnessList(List<OrganDonationModel> witnessList) {
		this.witnessList = witnessList;
	}


	public String getWittness1NameId() {
		return wittness1NameId;
	}


	public void setWittness1NameId(String wittness1NameId) {
		this.wittness1NameId = wittness1NameId;
	}


	public String getWittness1PersonId() {
		return wittness1PersonId;
	}


	public void setWittness1PersonId(String wittness1PersonId) {
		this.wittness1PersonId = wittness1PersonId;
	}


	public String getRelationid() {
		return relationid;
	}


	public void setRelationid(String relationid) {
		this.relationid = relationid;
	}


	public String getWittness1ageId() {
		return wittness1ageId;
	}


	public void setWittness1ageId(String wittness1ageId) {
		this.wittness1ageId = wittness1ageId;
	}


	public String getWittness1emailId() {
		return wittness1emailId;
	}


	public void setWittness1emailId(String wittness1emailId) {
		this.wittness1emailId = wittness1emailId;
	}


	public String getWittness1mobileNoId() {
		return wittness1mobileNoId;
	}


	public void setWittness1mobileNoId(String wittness1mobileNoId) {
		this.wittness1mobileNoId = wittness1mobileNoId;
	}


	public String getWittness1addressId() {
		return wittness1addressId;
	}


	public void setWittness1addressId(String wittness1addressId) {
		this.wittness1addressId = wittness1addressId;
	}


	public String getDonorId() {
		return donorId;
	}


	public void setDonorId(String donorId) {
		this.donorId = donorId;
	}


	public String getOrganId() {
		return organId;
	}


	public void setOrganId(String organId) {
		this.organId = organId;
	}


	public List<DropDownModel> getDonorListList() {
		return donorListList;
	}


	public void setDonorListList(List<DropDownModel> donorListList) {
		this.donorListList = donorListList;
	}


	public List<DropDownModel> getTissueLists() {
		return tissueLists;
	}


	public void setTissueLists(List<DropDownModel> tissueLists) {
		this.tissueLists = tissueLists;
	}


	public String getOrganHiddenId() {
		return organHiddenId;
	}


	public void setOrganHiddenId(String organHiddenId) {
		this.organHiddenId = organHiddenId;
	}


	public String getBldGrId() {
		return bldGrId;
	}


	public void setBldGrId(String bldGrId) {
		this.bldGrId = bldGrId;
	}


	public String getGrpId() {
		return grpId;
	}


	public void setGrpId(String grpId) {
		this.grpId = grpId;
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
