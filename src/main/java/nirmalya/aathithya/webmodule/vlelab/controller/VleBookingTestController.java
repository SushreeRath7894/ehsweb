package nirmalya.aathithya.webmodule.vlelab.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.MedicationCemistModel;
import nirmalya.aathithya.webmodule.vle.model.VleBokingTestModel;
import nirmalya.aathithya.webmodule.vle.model.VleDashboardModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ManageTestToVleModel;

@Controller
@RequestMapping(value = { "vlelab/" })
public class VleBookingTestController {
	Logger logger = LoggerFactory.getLogger(VleBookingTestController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("view-vle-booking-test")
	public String vleDashboard(Model model, HttpSession session) {

		logger.info("Method : vleDashboard starts");
		
		String userId = (String) session.getAttribute("USER_ID");
		try {
			MedicationCemistModel[] region12 = restTemplate.getForObject(env.getUserUrl() + "rest-getlab?id=" + userId,
					MedicationCemistModel[].class);
			List<MedicationCemistModel> bookinngList12 = Arrays.asList(region12);
			model.addAttribute("bookinngList12", bookinngList12);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


		
		logger.info("Method : vleDashboard ends");
		return "vlelab/vle-bookingtest";
	}
	
	/*
	 * VIEW regd User list
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-vle-booking-test-list-through-ajax")
	public @ResponseBody List<VleBokingTestModel> getAllRegdListView(HttpSession session) {

		logger.info("Method :getAllRegdListView starts");

		JsonResponse<List<VleBokingTestModel>> resp = new JsonResponse<List<VleBokingTestModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			logger.info("Vleid"+userId);
			resp = restTemplate.getForObject(
					env.getVlelabUrl() + "rest-getAllRegdListView?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleBokingTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleBokingTestModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (VleBokingTestModel a : patientHistoryModel) {

			if (a.getRegDate() != null && a.getRegDate() != "") {
				a.setRegDate(DateFormatter.dateFormat(a.getRegDate(), dateFormat));
			}

		}
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllRegdListView ends"+resp.getBody());
		return resp.getBody();
	}
	
	//view package list 
	@SuppressWarnings("unchecked")
	@GetMapping("view-vle-booking-test-packagelist")
	public @ResponseBody List<VleBokingTestModel> getPackageTestWiseList(HttpSession session) {

		logger.info("Method :getPackageTestWiseList starts");

		JsonResponse<List<VleBokingTestModel>> resp = new JsonResponse<List<VleBokingTestModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-getPackageTestWiseList?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleBokingTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleBokingTestModel>>() {
				});
		
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (VleBokingTestModel a : patientHistoryModel) {

			if (a.getRegDate() != null && a.getRegDate() != "") {
				a.setRegDate(DateFormatter.dateFormat(a.getRegDate(), dateFormat));
			}

		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPackageTestWiseList ends"+resp.getBody());
		return resp.getBody();
	}
	//view test list
	@SuppressWarnings("unchecked")
	@GetMapping("view-vle-booking-test-name-lists")
	public @ResponseBody List<VleBokingTestModel> getAllTestsList(HttpSession session,
			@RequestParam String id) {

		logger.info("Method :getAllTestsList starts");
		JsonResponse<List<VleBokingTestModel>> resp = new JsonResponse<List<VleBokingTestModel>>();
		try {
			resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-getAllTestsList?id=" + id, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getAllTestsList" + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleBokingTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleBokingTestModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllTestsList ends" + resp.getBody());
		return resp.getBody();
	}
	//add test
	@SuppressWarnings("unchecked")

	@PostMapping("view-vle-booking-test-add")
	public @ResponseBody JsonResponse<Object> addBookingTestVle(@RequestBody VleBokingTestModel vlleBokingTestModel,
			HttpSession session) {
		logger.info("Method : addBookingTestVle starts"+vlleBokingTestModel);

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		vlleBokingTestModel.setVleid(userId);
		
		/*
		 * for (VleBokingTestModel a : vlleBokingTestModel) { logger.info("AAAAA"+a);
		 * a.getPatientId(); a.getFromTime(); a.getFormDate(); a.getHealthAddress();
		 * a.setVleid(userId);
		 * 
		 * }
		 */
		try {

			resp = restTemplate.postForObject(env.getVlelabUrl() + "rest-addBookingTestVle", vlleBokingTestModel, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleBokingTestModel> seat = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleBokingTestModel>>() {
				});

		resp.setBody(seat);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addBookingTestVle ends"+resp);
		return resp;
	}
	
	//view package test list 
		@SuppressWarnings("unchecked")
		@GetMapping("view-vle-booking-test-alltest-list")
		public @ResponseBody List<VleBokingTestModel> getAllTestWiseList(@RequestParam String pakId,HttpSession session) {

			logger.info("Method :getAllTestWiseList starts");

			JsonResponse<List<VleBokingTestModel>> resp = new JsonResponse<List<VleBokingTestModel>>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-getAllTestWiseList?id=" + userId
						+"&pakId=" + pakId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<VleBokingTestModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<VleBokingTestModel>>() {
					});
			
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {

			}
			for (VleBokingTestModel a : patientHistoryModel) {

				if (a.getRegDate() != null && a.getRegDate() != "") {
					a.setRegDate(DateFormatter.dateFormat(a.getRegDate(), dateFormat));
				}

			}

			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getAllTestWiseList ends"+resp.getBody());
			return resp.getBody();
		}
	
		@SuppressWarnings("unchecked")
		@GetMapping("view-vle-booking-test-price")
		public @ResponseBody JsonResponse<DropDownModel> getPrice(@RequestParam String id,
				HttpSession session) {
			
			logger.info("Method : getPrice starts"+id);

			JsonResponse<DropDownModel> jsonResponse = new JsonResponse<DropDownModel>();
			try {
				jsonResponse = restTemplate.getForObject(env.getVlelabUrl() + "rest-getPrice?id=" + id,
						JsonResponse.class);

			} catch (RestClientException e) {
				e.printStackTrace();
			}

			ObjectMapper mapper = new ObjectMapper();

			DropDownModel reimModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<DropDownModel>() {
					});
		
			jsonResponse.setBody(reimModel);
			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");

			} else {
				jsonResponse.setMessage("Success");
			}

			logger.info("Method : getPrice ends"+jsonResponse);
			return jsonResponse;
		}	
		
	//check testname 
		
		@SuppressWarnings("unchecked")

		@GetMapping(value = { "view-vle-booking-test-check" })
		public @ResponseBody JsonResponse<Object> checktestname(@RequestParam String testprice,
				@RequestParam String testname, @RequestParam String pacakgeId) {
			logger.info("Method : checktestname starts");
			
			logger.info(pacakgeId);
			logger.info("testname"+testname);
			logger.info("bookingId"+testprice);
			JsonResponse<Object> res = new JsonResponse<Object>();
			
			String[] packList = pacakgeId.split(",");   
			
			String[] testList = testname.split("\\$");  
			
			String[] bookingIdList = testprice.split(",");
			
			for (int i = 0; i < bookingIdList.length; i++) {
				logger.info("testname"+testList);
		
				try {
					res = restTemplate.getForObject(
							env.getVlelabUrl() + "checktestname-vlelab?packList=" + packList[i] + "&testList=" + testList[i],
							JsonResponse.class);

				} catch (RestClientException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if (res.getMessage() != "" && res.getMessage() != null) {
					res.setCode(res.getMessage());
					logger.info(res.getMessage());
					logger.info(res.getCode());
					res.setMessage("Success");
				} else {
					res.setMessage("Unsuccess");

				}
		
			}

			logger.info("Method : checktestname ends"+res);
			return res;
		}
		
}
