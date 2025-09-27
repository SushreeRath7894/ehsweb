package nirmalya.aathithya.webmodule.vle.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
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
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.vle.model.VleDashboardModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ManageTestToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleBillingModel;

@Controller
@RequestMapping(value = { "vle/" })
public class VleDashboardController {
	Logger logger = LoggerFactory.getLogger(VleSchemeApplyController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("view-vle-dashboard")
	public String vleDashboard(Model model, HttpSession session) {

		logger.info("Method : vleDashboard starts");

		
		logger.info("Method : vleDashboard ends");
		return "vle/vleDashboard";
	}
	
	// Count test details
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "view-vle-dashboard-details" })
		public @ResponseBody JsonResponse<Object> getVleCountDetails(Model model, HttpSession session) {

			logger.info("Method : getVleCountDetails starts");
		
			JsonResponse<Object> resp = new JsonResponse<Object>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getVleUrl() + "rest-getVleCountDetails-vle?id=" + userId, JsonResponse.class);

			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			if (resp.getMessage() != null && resp.getMessage() != "") {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("success");
			}
			logger.info("Method : getVleCountDetails ends");
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("view-vle-dashboard-total-schemeamount")
		public @ResponseBody JsonResponse<VleDashboardModel> getSchemeAmount(
				HttpSession session) {
			
			logger.info("Method : getSchemeAmount starts");

			JsonResponse<VleDashboardModel> jsonResponse = new JsonResponse<VleDashboardModel>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				jsonResponse = restTemplate.getForObject(env.getVleUrl() + "rest-getSchemeAmount-vle?id=" + userId,
						JsonResponse.class);

			} catch (RestClientException e) {
				e.printStackTrace();
			}

			ObjectMapper mapper = new ObjectMapper();

			VleDashboardModel getAmount = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<VleDashboardModel>() {
					});
		
			jsonResponse.setBody(getAmount);
			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");

			} else {
				jsonResponse.setMessage("Success");
			}

			logger.info("Method : getSchemeAmount ends");
			return jsonResponse;
		}
		
		
		
		//add

		@SuppressWarnings("unchecked")
		@PostMapping("/view-vle-dashboard-recharge-add")
		public @ResponseBody JsonResponse<Object> addRecharge(HttpSession session,
				@RequestBody VleDashboardModel vleDashboardModel) {
			logger.info("Method : addRecharge starts" + vleDashboardModel);
			JsonResponse<Object> resp = new JsonResponse<Object>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				vleDashboardModel.setUserId(userId);
				resp = restTemplate.postForObject(env.getVleUrl() + "rest-addRecharge", vleDashboardModel,
						JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();

				List<VleDashboardModel> seat = mapper.convertValue(resp.getBody(),
						new TypeReference<List<VleDashboardModel>>() {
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
			logger.info("Method : addRecharge ends" + resp);

			return resp;
		}
}
