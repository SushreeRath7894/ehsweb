package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VleEquipmentAssignModel {
	private String machineId;
	private String machineName;
	private String machineAddress;
	private String groupId;
	private String groupName;
	private String testId;
	private String testName;
	private String testPrice;
	private String id;
	private String equipmentMachineId;
	private String equipmentMachineName;
	private String equipmentMachineAddress;
	private String date;
	public VleEquipmentAssignModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getMachineId() {
		return machineId;
	}
	public void setMachineId(String machineId) {
		this.machineId = machineId;
	}
	public String getMachineName() {
		return machineName;
	}
	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}
	public String getMachineAddress() {
		return machineAddress;
	}
	public void setMachineAddress(String machineAddress) {
		this.machineAddress = machineAddress;
	}
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}
	
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	public String getEquipmentMachineId() {
		return equipmentMachineId;
	}
	public void setEquipmentMachineId(String equipmentMachineId) {
		this.equipmentMachineId = equipmentMachineId;
	}
	public String getEquipmentMachineName() {
		return equipmentMachineName;
	}
	public void setEquipmentMachineName(String equipmentMachineName) {
		this.equipmentMachineName = equipmentMachineName;
	}
	public String getEquipmentMachineAddress() {
		return equipmentMachineAddress;
	}
	public void setEquipmentMachineAddress(String equipmentMachineAddress) {
		this.equipmentMachineAddress = equipmentMachineAddress;
	}
	
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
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
