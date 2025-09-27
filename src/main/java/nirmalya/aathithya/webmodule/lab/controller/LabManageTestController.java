package nirmalya.aathithya.webmodule.lab.controller;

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
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;

@Controller
@RequestMapping(value = { "lab/" })
public class LabManageTestController {
	Logger logger = LoggerFactory.getLogger(LabDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	/*
	 * Get Mapping for manage test
	 */

	@GetMapping("view-manage-test")
	public String labDashboard(Model model, HttpSession session) {

		logger.info("Method : labDashboard starts");

		try {
			DropDownModel[] country = restTemplate.getForObject(env.getLabUrl() + "rest-getPackage-list",
					DropDownModel[].class);
			List<DropDownModel> packageList = Arrays.asList(country);
			model.addAttribute("packageList", packageList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("packageList: " + e.getMessage());
		}
		logger.info("Method : labDashboard ends");
		return "lab/view-manage-test";
	}

	// dropdown for test name list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "view-manage-test-name" })
	public @ResponseBody JsonResponse<Object> getestList(@RequestParam String packagelist) {
		logger.info("Method : getestList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getLabUrl() + "rest-getestList?packagelist=" + packagelist,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getestList: " + e.getMessage());
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getestList ends" + res);
		return res;

	}

	/*
	 * ADD FOR LAB TEST
	 */

	/*
	 * VIEW PACKAGE LIST
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-manage-test-packagelist")
	public @ResponseBody List<LabManageTestModel> viewPackageList(HttpSession session) {

		logger.info("Method :viewPackageList starts");

		JsonResponse<List<LabManageTestModel>> resp = new JsonResponse<List<LabManageTestModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getLabUrl() + "rest-viewPackageListss?id=" + userId,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPackageList: " + e.getMessage());

		}
		ObjectMapper mapper = new ObjectMapper();

		List<LabManageTestModel> labManageTestModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<LabManageTestModel>>() {
				});

		resp.setBody(labManageTestModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		logger.info("Method :viewPackageList ends");

		return resp.getBody();
	}

	@SuppressWarnings("unchecked")

	@PostMapping("/view-manage-test-add")
	public @ResponseBody JsonResponse<Object> addLabTest(@RequestBody List<LabManageTestModel> goalMasterModel,
			HttpSession session) {
		logger.info("Method : addLabTest starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (LabManageTestModel a : goalMasterModel) {
			a.getTestName();
			a.getPackagelist();
			a.getTestPrice();
			a.getTestDiscount();
			a.setLabId(userId);

		}
		try {

			resp = restTemplate.postForObject(env.getLabUrl() + "rest-addLabTest", goalMasterModel, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addLabTest ends");
		return resp;
	}
	//Package Add
	@SuppressWarnings("unchecked")
	@PostMapping("view-manage-test-package-add")
	public @ResponseBody JsonResponse<Object> viewPackageAdd(Model model, HttpSession session,

			@RequestBody LabManageTestModel labManageTestModel) {

		logger.info("Method : viewPackageAdd starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			labManageTestModel.setLabId(userId);
			resp = restTemplate.postForObject(env.getLabUrl() + "rest-viewPackageAdd", labManageTestModel,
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
		System.out.println("XXXXXXXXXXXXXxx"+resp);
		logger.info("Method : viewPackageAdd ends");
		return resp;
	}

}
