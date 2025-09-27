package nirmalya.aathithya.webmodule.ehsadmin.controller;

import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpSession;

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

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;
import nirmalya.aathithya.webmodule.ehsadmin.model.EquipmentConfigurationModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ManageTestToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "ehsadmin/" })
public class EquipmentConfigurationController {
	Logger logger = LoggerFactory.getLogger(EquipmentConfigurationController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("equipment-configuration")
	public String viewEquipmentConfiguration(Model model, HttpSession session) {

		logger.info("Method : viewEquipmentConfiguration starts");
		// drop down for vle list
		try {
			DropDownModel[] vle = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getvleList",
					DropDownModel[].class);
			List<DropDownModel> vleList = Arrays.asList(vle);
			model.addAttribute("vleList", vleList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		// drop down for Vendor list
		try {
			DropDownModel[] vendor = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getVendorList-equipment",
					DropDownModel[].class);
			List<DropDownModel> vendorList = Arrays.asList(vendor);
			model.addAttribute("vendorList", vendorList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		//drop down for alacrt test
		
		/*
		 * try { DropDownModel[] alacart =
		 * restTemplate.getForObject(env.getEhsadminUrl() + "rest-getAlacartTestList",
		 * DropDownModel[].class); List<DropDownModel> alacartTest =
		 * Arrays.asList(alacart); model.addAttribute("alacartTest", alacartTest); }
		 * catch (RestClientException e) { e.printStackTrace(); }
		 */
		
		logger.info("Method : viewEquipmentConfiguration ends");
		return "ehsadmin/equipment-configuration";
	}

	// dropdown for Scheme list

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "equipment-configuration-schemelist" })
	public @ResponseBody JsonResponse<Object> getSchemeList(@RequestParam String vleId) {
		logger.info("Method : getSchemeList starts" + vleId);
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getSchemeLists-equipment?id=" + vleId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getSchemeList ends" + res);
		return res;

	}

	// dropdown for Package list

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "equipment-configuration-packagelist" })
	public @ResponseBody JsonResponse<Object> getPackageList(@RequestParam String packageId,@RequestParam String vleIds) {
		logger.info("Method : getPackageList starts" + packageId);
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getPackageList-equipment?id=" + packageId + "&vleIds="+vleIds,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getPackageList ends" + res);
		return res;

	}

	@SuppressWarnings("unchecked")

	@GetMapping("equipment-configuration-testLists")
	public @ResponseBody List<EquipmentConfigurationModel> viewTestList(HttpSession session, Model model,
			@RequestParam String id,@RequestParam String vleIds) {

		logger.info("Method :viewTestList starts");
		JsonResponse<List<EquipmentConfigurationModel>> resp = new JsonResponse<List<EquipmentConfigurationModel>>();

		try {
			resp = restTemplate.getForObject(env.getEhsadminUrl() + "rest-viewTestList-equipment?id=" + id + "&vleIds="+vleIds,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewTestList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<EquipmentConfigurationModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<EquipmentConfigurationModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :viewTestList ends");

		return resp.getBody();
	}

	@SuppressWarnings("unchecked")

	@PostMapping("/equipment-configuration-testLists-add")
	public @ResponseBody JsonResponse<Object> addEquipmentTest(
			@RequestBody List<EquipmentConfigurationModel> equipmentConfigurationModel, HttpSession session) {
		logger.info("Method : addEquipmentTest starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (EquipmentConfigurationModel a : equipmentConfigurationModel) {
			a.getTestName();

		}
		try {

			resp = restTemplate.postForObject(env.getEhsadminUrl() + "rest-addEquipment-config",
					equipmentConfigurationModel, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addEquipmentTest ends");
		return resp;
	}

	/*
	 * VIEW Equipment configuration
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("equipment-configuration-total-list")
	public @ResponseBody List<EquipmentConfigurationModel> getViewEquipmentConfiguration(HttpSession session) {

		logger.info("Method :getViewEquipmentConfiguration starts");

		JsonResponse<List<EquipmentConfigurationModel>> resp = new JsonResponse<List<EquipmentConfigurationModel>>();

		try {
			resp = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getEquipmentConfiguration_list",
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<EquipmentConfigurationModel> equipmentConfigurationModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<EquipmentConfigurationModel>>() {
				});

		resp.setBody(equipmentConfigurationModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getViewEquipmentConfiguration ends" + resp.getBody());
		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("equipment-configuration-wise-testlist")
	public @ResponseBody List<EquipmentConfigurationModel> viewEquipmentWiseTestList(HttpSession session, @RequestParam String packageId) {

		logger.info("Method : viewEquipmentWiseTestList starts"+packageId);

		JsonResponse<List<EquipmentConfigurationModel>> response = new JsonResponse<List<EquipmentConfigurationModel>>();

		try {

		
				response = restTemplate.getForObject(
						env.getEhsadminUrl() + "rest-viewEquipmentWiseTestList?packageId=" + packageId,
						JsonResponse.class);
		
		} catch (
		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		List<EquipmentConfigurationModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<EquipmentConfigurationModel>>() {
				});
		response.setBody(testReportModel);
		logger.info("Method : viewEquipmentWiseTestList ends");
		return response.getBody();
	}
	

	
	
	@SuppressWarnings("unchecked")

	@GetMapping("equipment-configuration-alacart-scheme-list")
	public @ResponseBody List<EquipmentConfigurationModel> getAlacartList(HttpSession session, Model model,
			@RequestParam String schemeIds,@RequestParam String vleIds) {

		logger.info("Method :getAlacartList starts");
		JsonResponse<List<EquipmentConfigurationModel>> resp = new JsonResponse<List<EquipmentConfigurationModel>>();

		try {
			resp = restTemplate.getForObject(env.getEhsadminUrl() +  "rest-getAlacartTestList?id=" + schemeIds + "&vleIds="+vleIds,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAlacartList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<EquipmentConfigurationModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<EquipmentConfigurationModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getAlacartList ends"+resp.getBody());

		return resp.getBody();
	}
	
}
