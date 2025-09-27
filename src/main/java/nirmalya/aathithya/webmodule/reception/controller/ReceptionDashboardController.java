package nirmalya.aathithya.webmodule.reception.controller;

import java.util.ArrayList;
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
import nirmalya.aathithya.webmodule.doctor.model.PatientDetailDoctorDashBoardModel;
import nirmalya.aathithya.webmodule.reception.model.ReceptionDashboardModel;

@Controller
@RequestMapping(value = "reception/")
public class ReceptionDashboardController {
	Logger logger = LoggerFactory.getLogger(ReceptionDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	
	  @GetMapping("view-reception-dashboard") public String
	  viewreceptionDashboard(Model model, HttpSession session) {
	  
		  /*String userId1 = (String) session.getAttribute("USER_ID");
			try {
				ReceptionDashboardModel[] region = restTemplate.getForObject(env.getReceptionUrl() + "rest-receptionCount?id="+userId1,
						ReceptionDashboardModel[].class);
				List<ReceptionDashboardModel> receptionCount = Arrays.asList(region);
				model.addAttribute("receptionCount", receptionCount);
				System.out.println("userId1============================"+userId1);
				System.out.println("receptionCount"+receptionCount);
			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		  */
	  logger.info("Method : viewreceptionDashboard ends"); return
	  "reception/view-reception-dashboard";
	  
	  }
	  @GetMapping("view-reception-patient-consultation") public String
	  viewreceptionBookAppinment(Model model, HttpSession session) {
	  
	  
	  logger.info("Method : viewreceptionDashboard ends"); return
	  "reception/view-reception-patient-consultation";
	  
	  }

	/*
	 * View
	 * 
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-reception-dashboard-view") public @ResponseBody
	 * List<ReceptionDashboardModel> viewDashboard(HttpSession session, Model model)
	 * {
	 * 
	 * logger.info("Method : viewDashboard starts");
	 * 
	 * JsonResponse<List<ReceptionDashboardModel>> resp = new
	 * JsonResponse<List<ReceptionDashboardModel>>();
	 * 
	 * try { resp = restTemplate.getForObject(env.getReceptionUrl() +
	 * "viewDashboard", JsonResponse.class); } catch (RestClientException e) {
	 * e.printStackTrace(); }
	 * 
	 * logger.info("Method : viewDashboard ends"); return resp.getBody(); }
	 */
	
	  
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-reception-dashboard-view-reception") public @ResponseBody
	 * List<ReceptionDashboardModel> viewReceptionDashboard(HttpSession session) {
	 * 
	 * logger.info("Method :viewReceptionDashboard starts");
	 * 
	 * JsonResponse<List<ReceptionDashboardModel>> resp = new
	 * JsonResponse<List<ReceptionDashboardModel>>(); String userId=""; try { userId
	 * = (String) session.getAttribute("USER_ID"); resp =
	 * restTemplate.getForObject(env.getReceptionUrl() +
	 * "rest-viewReceptionDashboard?id="+userId, JsonResponse.class); } catch
	 * (Exception e) { e.printStackTrace(); } ObjectMapper mapper = new
	 * ObjectMapper();
	 * 
	 * List<ReceptionDashboardModel> patientHistoryModel =
	 * mapper.convertValue(resp.getBody(), new
	 * TypeReference<List<ReceptionDashboardModel>>() { });
	 * resp.setBody(patientHistoryModel); if (resp.getMessage() != "" &&
	 * resp.getMessage() != null) { resp.setCode(resp.getMessage());
	 * resp.setMessage("Unsuccess"); } else { resp.setMessage("Success"); }
	 * 
	 * logger.info("Method :viewReceptionDashboard ends"); return resp.getBody(); }
	 */
	  
	  
	  @SuppressWarnings("unchecked")
		@GetMapping("view-reception-dashboard-tomorrow")
		public @ResponseBody JsonResponse<List<ReceptionDashboardModel>> getTomorrowDate(HttpSession session,
				Model model, @RequestParam String date) {
			logger.info("Method : getTomorrowDate starts");

			JsonResponse<List<ReceptionDashboardModel>> jsonResponse = new JsonResponse<List<ReceptionDashboardModel>>();
			String userid = (String) session.getAttribute("USER_ID");
			List<DropDownModel> actionList = new ArrayList<DropDownModel>();
			try {
				DropDownModel[] actionType = restTemplate.getForObject(env.getReceptionUrl() + "getactionType",
						DropDownModel[].class);

				actionList = Arrays.asList(actionType);
				model.addAttribute("actionList", actionList);
			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			try {

				jsonResponse = restTemplate.getForObject(
						env.getReceptionUrl() + "getTomorrowDate?date=" + date + "&userid=" + userid, JsonResponse.class);
			
			} catch (Exception e) {
				e.printStackTrace();

			}

			ObjectMapper mapper = new ObjectMapper();

			List<ReceptionDashboardModel> receptionModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<ReceptionDashboardModel>>() {
					});

			for (ReceptionDashboardModel m : receptionModel) {
				m.setActionList(actionList);
			}
			
			jsonResponse.setBody(receptionModel);

			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");

			} else {
				jsonResponse.setMessage("Success");
			}
			logger.info("Method : getTomorrowDate ends");
			return jsonResponse;
		}
	  
		@SuppressWarnings("unchecked")

		@GetMapping(value = { "view-reception-dashboard-patient-details-by-id" })
		public @ResponseBody JsonResponse<ReceptionDashboardModel> getpatientDetailsById(HttpSession session,
				Model model, @RequestParam("id") String id) {
			logger.info("Method : getpatientDetailsById starts");
			JsonResponse<ReceptionDashboardModel> res = new JsonResponse<ReceptionDashboardModel>();
			try {
				res = restTemplate.getForObject(env.getReceptionUrl() + "getPatientDetailsbyid?id=" + id, JsonResponse.class);
				System.out.println("jsonResponse@@@@@@@@@@@@@@"+res);
			} catch (Exception e) {
				e.printStackTrace();
			}

			if (res.getMessage() != null) {
				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getpatientDetailsById ends");
			return res;
		}
		@SuppressWarnings("unchecked")
		@PostMapping(value = { "view-reception-dashboard-update-patient-appointment" })
		public @ResponseBody JsonResponse<Object> getpatientDetailsById(HttpSession session, Model model,
				@RequestBody DropDownModel dropdownmodel) {
			logger.info("Method : getpatientDetailsById starts");
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.postForObject(env.getReceptionUrl() + "getPatientDetails", dropdownmodel,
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
			logger.info("Method : getpatientDetailsById ends");

			return res;
		}
		/*
		 * 
		 * get DashBoardPieChart through ajax
		 * 
		 */

		@SuppressWarnings("unchecked")
		@GetMapping("view-reception-dashboard-piechart")
		public @ResponseBody JsonResponse<List<DropDownModel>> getReceptionPieChart(HttpSession session, Model model) {
			logger.info("Method : getReceptionPieChart starts");

			JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
			String userid = (String) session.getAttribute("USER_ID");
			try {
				jsonResponse = restTemplate.getForObject(env.getReceptionUrl() + "rest-getReceptionPieCharts?id=" + userid,
						JsonResponse.class);
				System.out.println("XCXFr"+userid);
			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");

			} else {
				jsonResponse.setMessage("Success");
			}
	System.out.println("getLabPieChart"+jsonResponse);
			logger.info("Method : getLabPieChart ends");
			return jsonResponse;
		}
}
