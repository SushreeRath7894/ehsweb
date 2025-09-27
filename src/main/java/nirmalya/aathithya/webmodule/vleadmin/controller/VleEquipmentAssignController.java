package nirmalya.aathithya.webmodule.vleadmin.controller;

import java.util.List;

import javax.servlet.http.HttpSession;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ViewManageTestModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleEquipmentAssignModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "vleadmin/" })
public class VleEquipmentAssignController {
	Logger logger = LoggerFactory.getLogger(VleEquipmentAssignController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("equipment-assign")
	public String viewMyPatient(Model model, HttpSession session) {

		logger.info("Method : viewMyScheme starts");

		
		logger.info("Method : viewMyScheme ends");
		return "vleadmin/vle-equipment-assign";
	}
	//equpment view

	@SuppressWarnings("unchecked")
	@GetMapping("equipment-assign-view-assign")
	public @ResponseBody List<VleEquipmentAssignModel> getMachineListAssign(HttpSession session ) {

		logger.info("Method :getMachineListAssign starts");

		JsonResponse<List<VleEquipmentAssignModel>> resp = new JsonResponse<List<VleEquipmentAssignModel>>();
	

		try {
			resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-getMachineListAssign", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleEquipmentAssignModel> lifeHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleEquipmentAssignModel>>() {
				});
		resp.setBody(lifeHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		logger.info("Method :getMachineListAssign ends"+resp.getBody());
		return resp.getBody();
	}
	
	
//testlist view
	@SuppressWarnings("unchecked")
	@GetMapping("equipment-assign-test-view")
	public @ResponseBody List<VleEquipmentAssignModel> getAllTestnameEquipment(HttpSession session) {

		logger.info("Method :getAllTestnameEquipment starts");
		JsonResponse<List<VleEquipmentAssignModel>> resp = new JsonResponse<List<VleEquipmentAssignModel>>();
		try {
			resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-getAllTestnameEquipment", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAllTestnameEquipment" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleEquipmentAssignModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleEquipmentAssignModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllTestnameEquipment ends" + resp.getBody());
		return resp.getBody();
	}
	
	//add equipment to test
	@SuppressWarnings("unchecked")

	@PostMapping("/equipment-assign-vle-add")
	public @ResponseBody JsonResponse<Object> addequipmentAssign(@RequestBody List<VleEquipmentAssignModel> vleEquipmentAssignModel,
			HttpSession session) {
		logger.info("Method : addequipmentAssign starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

	
		try {
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (VleEquipmentAssignModel a : vleEquipmentAssignModel) {
			a.getEquipmentMachineId();
			a.getEquipmentMachineName();
			a.getEquipmentMachineAddress();
		}
		try {
System.out.println("try========="+vleEquipmentAssignModel);
			resp = restTemplate.postForObject(env.getVleadminUrl() + "rest-addequipmentAssign", vleEquipmentAssignModel,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("addequipmentAssign: " + e.getMessage());
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addequipmentAssign ends");
		
		return resp;
	}
	//view Assigned list
	
	@SuppressWarnings("unchecked")
	@GetMapping("equipment-assign-view-assignedlist")
	public @ResponseBody List<VleEquipmentAssignModel> getAssignedList(HttpSession session ) {

		logger.info("Method :getAssignedList starts");

		JsonResponse<List<VleEquipmentAssignModel>> resp = new JsonResponse<List<VleEquipmentAssignModel>>();
	

		try {
			resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-getMachineAssignedList", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleEquipmentAssignModel> lifeHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleEquipmentAssignModel>>() {
				});
		resp.setBody(lifeHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		logger.info("Method :getAssignedList ends"+resp.getBody());
		return resp.getBody();
	}
	

}
