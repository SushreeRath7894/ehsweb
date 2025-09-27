package nirmalya.aathithya.webmodule.pathologist.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.http.client.ClientProtocolException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.TestReportModel;

@Controller
@RequestMapping(value = { "pathologist/" })
public class ViewTestDetailsController {
	Logger logger = LoggerFactory.getLogger(ViewTestDetailsController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	@GetMapping("view-test-details")
	public String viewLabTestReport(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestReport starts");

		logger.info("Method : viewLabTestReport ends");
		return "pathologist/view-test-details";
	}

	// View Test Report
	@SuppressWarnings("unchecked")
	@GetMapping("view-test-details-LabTestReport")
	public @ResponseBody List<TestReportModel> viewLabTestReport(HttpSession session, @RequestParam Integer pageno) {

		logger.info("Method : viewLabTestReport starts");

		JsonResponse<List<TestReportModel>> response = new JsonResponse<List<TestReportModel>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(
					env.getLabUrl() + "rest-viewLabTestReport?id=" + userId + "&pageno=" + pageno, JsonResponse.class);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		List<TestReportModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<TestReportModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}

		for (TestReportModel a : testReportModel) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}

		}
		response.setBody(testReportModel);
		System.out.println("@#$as5" + response.getBody());
		logger.info("Method : viewLabTestReport ends");
		return response.getBody();
	}

	/**************************************
	 * start function for agGrid to get Patients list
	 *****************************/
	@GetMapping("view-test-details-LabTestReport-search")
	@ResponseBody
	List<TestReportModel> veiwSearchPatient(HttpSession session, Model model, @RequestParam String searchValue,
			@RequestParam Integer pageno) {
		logger.info("Methos : veiwSearchPatient starts");
		List<TestReportModel> resp = new ArrayList<TestReportModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			TestReportModel[] patientArray = restTemplate.getForObject(env.getLabUrl() + "rest-veiwSearchPatient?id="
					+ userId + "&pageno=" + pageno + "&searchValue=" + searchValue, TestReportModel[].class);
			resp = Arrays.asList(patientArray);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}

		for (TestReportModel a : resp) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}

		}
		logger.info("Methos : veiwSearchPatient ends");
		return resp;
	}
	
	/*
	 * approve Status 
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "view-test-details-approve" })
	public @ResponseBody JsonResponse<Object> sendReportSms(HttpSession session,
			@RequestParam String id, @RequestParam String date) {
		logger.info("Method : sendReportSms starts");
		
		
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			resp = restTemplate.getForObject(env.getPathologistUrl() + "rest-saveApprove?userid=" +userId+ "&id=" + id +
					"&date=" + date,JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		
		logger.info("Method : sendReportSms ends");
		return resp;
	}
	
	
}
