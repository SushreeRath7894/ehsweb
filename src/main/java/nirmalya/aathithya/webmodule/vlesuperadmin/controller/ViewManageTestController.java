package nirmalya.aathithya.webmodule.vlesuperadmin.controller;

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

import nirmalya.aathithya.webmodule.adminorganization.model.MacfosNewModel;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;
import nirmalya.aathithya.webmodule.vleadmin.model.AssignSchemeToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ViewManageTestModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "vlesuperadmin/" })
public class ViewManageTestController {
	Logger logger = LoggerFactory.getLogger(ViewManageTestController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@GetMapping("manage-test")
	public String viewMyPatient(Model model, HttpSession session) {

		logger.info("Method : viewMyScheme starts");

		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		try {
			DropDownModel[] scheme = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getSchemeList",
					DropDownModel[].class);
			List<DropDownModel> schemeList = Arrays.asList(scheme);
			model.addAttribute("schemeList", schemeList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("schemeList: " + e.getMessage());
		}
		logger.info("Method : viewMyScheme ends");
		return "vlesuperadmin/viewManageTest";
	}

	
	/*
	 * VIEW PACKAGE LIST
	 */

	
	@SuppressWarnings("unchecked")
	@GetMapping("manage-test-name-list")
	public @ResponseBody List<VleListModel> viewTestListss(HttpSession session) {

		logger.info("Method :viewTestListss starts");
		JsonResponse<List<VleListModel>> resp = new JsonResponse<List<VleListModel>>();
		try {
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-viewTestListss", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewTestListss" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleListModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :viewTestListss ends" + resp.getBody());
		return resp.getBody();
	}
	
	
	@SuppressWarnings("unchecked")
	@GetMapping("manage-test-name")
	public @ResponseBody List<VleListModel> getAllTestnameListView(HttpSession session) {

		logger.info("Method :getAllvleListView starts");
		JsonResponse<List<VleListModel>> resp = new JsonResponse<List<VleListModel>>();
		try {
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getAllTestnameListView", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAllTestnameListView" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleListModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllTestnameListView ends" + resp.getBody());
		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("manage-test-name-lists")
	public @ResponseBody List<ViewManageTestModel> getAllTestnameListsView(HttpSession session) {

		logger.info("Method :getAllTestnameListsView starts");
		JsonResponse<List<ViewManageTestModel>> resp = new JsonResponse<List<ViewManageTestModel>>();
		try {
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getAllTestnameListsView", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAllTestnameListsView" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ViewManageTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ViewManageTestModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllTestnameListsView ends" + resp.getBody());
		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")

	@PostMapping("/manage-test-add")
	public @ResponseBody JsonResponse<Object> addTestList(@RequestBody ViewManageTestModel viewManageTestModel,
			HttpSession session) {
		logger.info("Method : addTestList starts"+viewManageTestModel);

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		try {

			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-addTestList", viewManageTestModel, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addTestList ends"+resp);
		return resp;
	}
	
	// Scheme to Vle List
				@SuppressWarnings("unchecked")
				@GetMapping("manage-test-scheme-list")
				public @ResponseBody List<ViewManageTestModel> getSchemeList(HttpSession session) {

					logger.info("Method :getSchemeList starts");
					JsonResponse<List<ViewManageTestModel>> resp = new JsonResponse<List<ViewManageTestModel>>();
					try {
						resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getSchemeLists", JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
						logger.error("getSchemeList" + e.getMessage());
					}
					ObjectMapper mapper = new ObjectMapper();

					List<ViewManageTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
							new TypeReference<List<ViewManageTestModel>>() {
							});

					resp.setBody(patientHistoryModel);
					if (resp.getMessage() != "" && resp.getMessage() != null) {
						resp.setCode(resp.getMessage());
						resp.setMessage("Unsuccess");
					} else {
						resp.setMessage("Success");
					}

					logger.info("Method :getSchemeList ends" + resp.getBody());
					return resp.getBody();
				}
}
