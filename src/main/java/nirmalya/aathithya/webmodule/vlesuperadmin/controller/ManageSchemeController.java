package nirmalya.aathithya.webmodule.vlesuperadmin.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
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
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import nirmalya.aathithya.webmodule.adminorganization.model.MacfosNewModel;
import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;
import nirmalya.aathithya.webmodule.vleadmin.model.AssignSchemeToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ManageTestToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.TestListModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ViewManageTestModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "vlesuperadmin/" })
public class ManageSchemeController {
	Logger logger = LoggerFactory.getLogger(ManageSchemeController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("scheme")
	public String viewScheme(Model model, HttpSession session) {

		logger.info("Method : viewManageTestName starts");
		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists-rest",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewManageTestName ends");
		return "vlesuperadmin/scheme";
	}
	// dropdown for state list

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "schemegetStateList" })
	public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList-patientss?id=" + country,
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
		logger.info("Method : getStateList ends");
		return res;

	}

	// dropdown for District list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "schemegetDistList" })
	public @ResponseBody JsonResponse<Object> getDistLists(@RequestParam String state) {
		logger.info("Method : getDistList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList-patient?state=" + state,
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
		logger.info("Method : getDistList ends");
		return res;

	}

	/*
	 * VIEW mackfocs User
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("schemeview-through-ajax")
	public @ResponseBody List<ManageTestToVleModel> getAllSchemeView(HttpSession session) {

		logger.info("Method :getAllSchemeView starts");

		JsonResponse<List<ManageTestToVleModel>> resp = new JsonResponse<List<ManageTestToVleModel>>();
		// String userId = "";
		try {
			// userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getAllSchemeView", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ManageTestToVleModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ManageTestToVleModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllSchemeView ends" + resp.getBody());
		return resp.getBody();
	}

	/*
	 * Add mackfocs
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("schemeaddData")
	public @ResponseBody JsonResponse<Object> addAdminUser(@RequestBody MacfosNewModel Admin, HttpSession session) {
		logger.info("Method : addAdminUser starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String dateformat = "";
		try {

			dateformat = (String) (session).getAttribute("DATEFORMAT");

			if (Admin.getFromDate() != null && Admin.getFromDate() != "") {
				Admin.setFromDate(DateFormatter.inputDateFormat(Admin.getFromDate(), dateformat));
			}
			if (Admin.getToDate() != null && Admin.getToDate() != "") {
				Admin.setToDate(DateFormatter.inputDateFormat(Admin.getToDate(), dateformat));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			resp = restTemplate.postForObject(env.getAdminorganizationUrl() + "addmackfocsAdd", Admin,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<MacfosNewModel> addreq = mapper.convertValue(resp.getBody(), new TypeReference<List<MacfosNewModel>>() {
		});
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		resp.setBody(addreq);
		logger.info("resp" + resp);
		logger.info("Method : addAdminUser starts");
		return resp;
	}

	/*
	 * edit Macfos
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("schemeorganization-edit")
	public @ResponseBody JsonResponse<MacfosNewModel> getAllMacfosEdit(@RequestParam String schemeId,
			HttpSession session) {

		logger.info("Method : getAllMacfosEdit starts");

		JsonResponse<MacfosNewModel> jsonResponse = new JsonResponse<MacfosNewModel>();
		try {
			jsonResponse = restTemplate.getForObject(
					env.getAdminorganizationUrl() + "rest-getlMacfosEdis?id=" + schemeId, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		MacfosNewModel reimModel = mapper.convertValue(jsonResponse.getBody(), new TypeReference<MacfosNewModel>() {
		});

		jsonResponse.setBody(reimModel);
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : getAllMacfosEdit ends");
		return jsonResponse;
	}
	// Stakeholder Add

	@SuppressWarnings("unchecked")
	@PostMapping("scheme-stakeholder-add")
	public @ResponseBody JsonResponse<Object> addStakeholder(@RequestBody ManageTestToVleModel manageTestToVleModel,
			HttpSession session) {
		logger.info("Method : addStakeholder starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-addStakeholder", manageTestToVleModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ManageTestToVleModel> addreq = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ManageTestToVleModel>>() {
				});
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		resp.setBody(addreq);
		logger.info("resp" + resp);
		logger.info("Method : addStakeholder starts");
		return resp;
	}

	// Stakeholder List
	@SuppressWarnings("unchecked")
	@GetMapping("scheme-stakeholder-view")
	public @ResponseBody List<TestListModel> getStakeHolderView(HttpSession session) {

		logger.info("Method :getStakeHolderView starts");

		JsonResponse<List<TestListModel>> resp = new JsonResponse<List<TestListModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getStakeHolderView", JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getStakeHolderView: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<TestListModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<TestListModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getStakeHolderView ends" + resp.getBody());

		return resp.getBody();
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-edit")
	public @ResponseBody JsonResponse<ManageTestToVleModel> getStakeholderEdit(@RequestParam String stakeholderId,
			HttpSession session) {

		logger.info("Method : getStakeholderEdit starts");

		JsonResponse<ManageTestToVleModel> jsonResponse = new JsonResponse<ManageTestToVleModel>();
		try {
			jsonResponse = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-getStakeholderEdit?stakeholderId=" + stakeholderId,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		ManageTestToVleModel reimModel = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<ManageTestToVleModel>() {
				});

		jsonResponse.setBody(reimModel);
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : getStakeholderEdit ends");
		return jsonResponse;
	}

	// add

	@SuppressWarnings("unchecked")
	@PostMapping("/scheme-add")
	public @ResponseBody JsonResponse<Object> addAssignVle(HttpSession session,
			@RequestBody ManageTestToVleModel regdModel) {
		logger.info("Method : addAssignVle starts" + regdModel);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-addSchemeToVle", regdModel,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<ManageTestToVleModel> seat = mapper.convertValue(resp.getBody(),
					new TypeReference<List<ManageTestToVleModel>>() {
					});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");

		}
		logger.info("Method : addAssignVle ends" + resp);

		return resp;
	}

	// modifyAssignVle

	@SuppressWarnings("unchecked")
	@PostMapping("/scheme-modify")
	public @ResponseBody JsonResponse<Object> modifyAssignVle(HttpSession session,
			@RequestBody ManageTestToVleModel regdModel) {
		logger.info("Method : modifyAssignVle starts" + regdModel);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-modifyAssignVle", regdModel,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<ManageTestToVleModel> seat = mapper.convertValue(resp.getBody(),
					new TypeReference<List<ManageTestToVleModel>>() {
					});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");

		}
		logger.info("Method : modifyAssignVle ends" + resp);

		return resp;
	}

	// Package Add
	@SuppressWarnings("unchecked")
	@PostMapping("scheme-package-add")
	public @ResponseBody JsonResponse<Object> viewPackageAdd(Model model, HttpSession session,

			@RequestBody ManageTestToVleModel manageTestToVleModel) {

		logger.info("Method : viewPackageAdd starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			logger.info("userId" + userId);
			manageTestToVleModel.setVleId(userId);
			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-viewPackageAddVles",
					manageTestToVleModel, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		System.out.println("XXXXXXXXXXXXXxx" + resp);
		logger.info("Method : viewPackageAdd ends");
		return resp;
	}

	/*
	 * VIEW PACKAGE LIST
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-packagelist")
	public @ResponseBody List<TestListModel> viewPackageList(HttpSession session,
			@RequestParam String selectedRowsString) {

		logger.info("Method :viewPackageList starts" + selectedRowsString);

		JsonResponse<List<TestListModel>> resp = new JsonResponse<List<TestListModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-viewPackageListssVle?selectedRowsString=" + selectedRowsString,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPackageList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<TestListModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<TestListModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :viewPackageList ends");
		System.out.println("PACKAGEEEEEE++++++++++++++++++" + resp.getBody());
		return resp.getBody();
	}

	@SuppressWarnings("unchecked")

	@PostMapping("/scheme-testname-adds")
	public @ResponseBody JsonResponse<Object> addTestList(@RequestBody List<ManageTestToVleModel> viewManageTestModel,
			HttpSession session) {
		logger.info("Method : addTestList starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (ManageTestToVleModel a : viewManageTestModel) {
			logger.info("AAAAA" + a);
			a.getSchemeId();
			a.getPackageName();
			a.getPckgPrice();
			a.getPackageDiscount();
			a.setVleId(userId);
		}
		try {

			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "rest-addTestLists", viewManageTestModel,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addTestList ends" + resp);
		return resp;
	}

	/*
	 * VIEW PACKAGE LIST
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-select-test-list")
	public @ResponseBody List<ManageTestToVleModel> viewSelectTestList(HttpSession session) {

		logger.info("Method :viewSelectTestList starts");

		JsonResponse<List<ManageTestToVleModel>> resp = new JsonResponse<List<ManageTestToVleModel>>();

		try {

			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-viewSelectTestList", JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewSelectTestList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<ManageTestToVleModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ManageTestToVleModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :viewSelectTestList ends");

		return resp.getBody();
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-edit-details")
	public @ResponseBody JsonResponse<ManageTestToVleModel> getMakePakcage(@RequestParam String selectedRowsString,
			HttpSession session) {

		logger.info("Method : getMakePakcage starts" + selectedRowsString);

		JsonResponse<ManageTestToVleModel> jsonResponse = new JsonResponse<ManageTestToVleModel>();
		try {
			jsonResponse = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-getMakePakcage?selectedRowsString=" + selectedRowsString,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		ManageTestToVleModel reimModel = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<ManageTestToVleModel>() {
				});

		jsonResponse.setBody(reimModel);
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : getMakePakcage ends" + jsonResponse);
		return jsonResponse;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-editTest")
	public @ResponseBody List<TestListModel> viewTestEdit(HttpSession session,
			@RequestParam String selectedRowsString) {

		logger.info("Method : viewLabTestResult starts");

		JsonResponse<List<TestListModel>> response = new JsonResponse<List<TestListModel>>();

		try {

			response = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-viewTestEdit?selectedRowsString=" + selectedRowsString,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		List<TestListModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<TestListModel>>() {
				});
		response.setBody(testReportModel);
		logger.info("Method : viewLabTestResult ends");
		System.out.println("VIEWWWWPAKKKKKKK-----" + response.getBody());
		return response.getBody();
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-editstakeholder")
	public @ResponseBody List<ManageTestToVleModel> viewStakeholderEdit(HttpSession session,
			@RequestParam String selectedRowsString) {

		logger.info("Method : viewStakeholderEdit starts" + selectedRowsString);

		JsonResponse<List<ManageTestToVleModel>> response = new JsonResponse<List<ManageTestToVleModel>>();

		try {

			response = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-viewStakeholderEditList?selectedRowsString=" + selectedRowsString,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		List<ManageTestToVleModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<ManageTestToVleModel>>() {
				});
		response.setBody(testReportModel);
		logger.info("Method : viewStakeholderEdit ends");
		System.out.println("STACK HOLDER--------" + response.getBody());
		return response.getBody();
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-afterPackage")
	public @ResponseBody List<VleListModel> viewTestAfterPackage(HttpSession session, @RequestParam String pckgId) {

		logger.info("Method : viewTestAfterPackage starts" + pckgId);

		JsonResponse<List<VleListModel>> response = new JsonResponse<List<VleListModel>>();

		try {

			response = restTemplate.getForObject(
					env.getVlesuperadminUrl() + "rest-viewTestAfterPackage?pckgId=" + pckgId, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		List<VleListModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<VleListModel>>() {
				});
		response.setBody(testReportModel);
		logger.info("Method : viewTestAfterPackage ends");
		return response.getBody();
	}

	@SuppressWarnings("unchecked")
	@GetMapping("scheme-test-name")
	public @ResponseBody List<TestListModel> getAllTestnameListView(HttpSession session) {

		logger.info("Method :getAllvleListView starts");
		JsonResponse<List<TestListModel>> resp = new JsonResponse<List<TestListModel>>();
		try {
			resp = restTemplate.getForObject(env.getVlesuperadminUrl() + "rest-getAllTestnameListView-lists",
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAllTestnameListView" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<TestListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<TestListModel>>() {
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

// project list 
	
	
	@SuppressWarnings("unchecked")
	@GetMapping("scheme-getProjectList")
	public @ResponseBody List<TestListModel> getProjectList(HttpSession session) {

		logger.info("Method :getProjectList starts");

		JsonResponse<List<TestListModel>> resp = new JsonResponse<List<TestListModel>>();
		try {
			String apiUrl = "http://thenkg-api.nerp.in/nirmalyaRest/projects/get-project-list-api";
			resp = restTemplate.getForObject(apiUrl, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getProjectList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<TestListModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<TestListModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getProjectList ends" + resp.getBody());

		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")
	@PostMapping("/scheme-project-details-save")
	public @ResponseBody JsonResponse<Object> saveProjactDetails(@RequestBody TestListModel testModel,
			HttpSession session) {
		logger.info("Method : saveProjactDetails starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		testModel.setCreatedBy(userId);
		
		
		try {
			logger.info(env.getMasterUrl()+"saveProjactDetails?"+testModel);
			resp = restTemplate.postForObject(env.getVlesuperadminUrl() + "saveProjactDetails", testModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		if (resp.getCode().equals("success")) {
			resp.setMessage("Success");
		} else {
			resp.setMessage("Unsuccess");
		}

		logger.info("Method : saveProjactDetails ends");
		logger.info("rrrrrrrrrrrrrrrrrrrrrrrrrrrreturn" + resp);
		return resp;
	}
}
