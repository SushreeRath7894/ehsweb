package nirmalya.aathithya.webmodule.doctor.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.doctor.model.DoctorDashboardCountModel;
import nirmalya.aathithya.webmodule.doctor.model.DoctorDashboardPatientModel;
import nirmalya.aathithya.webmodule.doctor.model.DoctorShareApponitmaentModel;
import nirmalya.aathithya.webmodule.doctor.model.PatientDetailDoctorDashBoardModel;
import nirmalya.aathithya.webmodule.patient.model.PatientConsultantModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;

@Controller
@RequestMapping(value = { "doctor" })
public class DoctorDashBoardController {
	Logger logger = LoggerFactory.getLogger(DoctorDashBoardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@Autowired
	PasswordEncoder psw;

	/*
	 * Get Mapping for view-doctor-dashboard
	 */

	@GetMapping("view-doctor-dashboard")
	public String viewDocDashboard(Model model, HttpSession session) {

		logger.info("Method : viewDocDashboard starts");

		String userId = (String) session.getAttribute("USER_ID");

		// View doctor dashboard details

		/*
		 * try { DoctorDashboardCountModel[] dashboardregion =
		 * restTemplate.getForObject( env.getDoctorUrl() + "getdashboardBooking?id=" +
		 * userId, DoctorDashboardCountModel[].class); List<DoctorDashboardCountModel>
		 * DashboardRegiontList = Arrays.asList(dashboardregion);
		 * model.addAttribute("dashboardbookingList", DashboardRegiontList);
		 * 
		 * } catch (RestClientException e) { // TODO Auto-generated catch block
		 * e.printStackTrace(); }
		 */
		
		//view UHID No Through Share Appointment
		String userid ="";
		
		try {
			userid = (String) session.getAttribute("USER_ID");
			
			
			DropDownModel[] country = restTemplate.getForObject(env.getDoctorUrl() + "getuhidNo-docReception?id=" + userid,
					DropDownModel[].class);
			
			List<DropDownModel> uhidtypeList = Arrays.asList(country);
			model.addAttribute("uhidtypeList", uhidtypeList);
			System.out.println("CCCDDD"+uhidtypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
	

		logger.info("Method : viewDocDashboard ends");
		return "doctor/doctorDashboard";
	}

	/*
	 * 
	 * get dashboard table date through ajax
	 * 
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-dashboard-tomorrow")
	public @ResponseBody JsonResponse<List<DoctorDashboardPatientModel>> getTomorrowDate(HttpSession session,
			Model model, @RequestParam String date) {
		logger.info("Method : getTomorrowDate starts");
		System.out.println("#######"+date);
		JsonResponse<List<DoctorDashboardPatientModel>> jsonResponse = new JsonResponse<List<DoctorDashboardPatientModel>>();
		String userid = (String) session.getAttribute("USER_ID");
		List<DropDownModel> actionList = new ArrayList<DropDownModel>();
		try {
			DropDownModel[] actionType = restTemplate.getForObject(env.getDoctorUrl() + "getactionType",
					DropDownModel[].class);

			actionList = Arrays.asList(actionType);
			model.addAttribute("actionList", actionList);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {

			jsonResponse = restTemplate.getForObject(
					env.getDoctorUrl() + "getTomorrowDate?date=" + date + "&userid=" + userid, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();

		}

		ObjectMapper mapper = new ObjectMapper();

		List<DoctorDashboardPatientModel> doctorPatientModel = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<List<DoctorDashboardPatientModel>>() {
				});

		for (DoctorDashboardPatientModel m : doctorPatientModel) {
			m.setActionList(actionList);
		}
		
		jsonResponse.setBody(doctorPatientModel);

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}
		logger.info("Method : getTomorrowDate ends");
		return jsonResponse;
	}
	/*
	 * 
	 * get DashBoardPieChart through ajax
	 * 
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-dashboard-piechart")
	public @ResponseBody JsonResponse<List<DropDownModel>> getDashBoardPieChart(HttpSession session, Model model) {
		logger.info("Method : getDashBoardPieChart starts");

		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		String userid = (String) session.getAttribute("USER_ID");
		try {
			jsonResponse = restTemplate.getForObject(env.getDoctorUrl() + "getdashboardPiechart?id=" + userid,
					JsonResponse.class);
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

		logger.info("Method : getDashBoardPieChart ends");
		return jsonResponse;
	}

	/*
	 * doctor dashboard update patient appointment
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-doctor-dashboard-update-patient-appointment" })
	public @ResponseBody JsonResponse<Object> getpatientDetailsById(HttpSession session, Model model,
			@RequestBody DropDownModel dropdownmodel) {
		logger.info("Method : getpatientDetailsById starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.postForObject(env.getDoctorUrl() + "getPatientDetails", dropdownmodel,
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

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "view-doctor-dashboard-patient-details-by-id" })
	public @ResponseBody JsonResponse<PatientDetailDoctorDashBoardModel> getpatientDetailsById(HttpSession session,
			Model model, @RequestParam("id") String id) {
		logger.info("Method : getpatientDetailsById starts");
		JsonResponse<PatientDetailDoctorDashBoardModel> res = new JsonResponse<PatientDetailDoctorDashBoardModel>();
		try {
			res = restTemplate.getForObject(env.getDoctorUrl() + "getPatientDetails?id=" + id, JsonResponse.class);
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
	/****************************** Emergency Access *********************************/
	/**
	 * Function for generate otp
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/view-doctor-dashboard-generate-otp")
	public @ResponseBody JsonResponse<Object> generateOtp(HttpSession session, @RequestBody DropDownModel dropDownModel) {
		logger.info("Method : generateOtp starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String usermob = (String) session.getAttribute("USER_MOBILE");
		System.out.println("usermob==="+usermob);
		dropDownModel.setCode(usermob);
		try {

			resp = restTemplate.postForObject(env.getDoctorUrl() + "emergency-access-get-otp", dropDownModel,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}

		if (resp.getCode() == "" && resp.getCode() == null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");

		}
		System.out.println("resp==="+resp);
		logger.info("Method : generateOtp ends");

		return resp;
	}


 	@SuppressWarnings("unchecked")

	@GetMapping(value = { "view-doctor-dashboard-show-emr" })
	public @ResponseBody JsonResponse<DropDownModel> getpatientPasswordById(Model model, HttpSession session, @RequestParam("id") String id,
			@RequestParam("pw") String pw) {
		logger.info("Method : getpatientPasswordById starts");
		JsonResponse<DropDownModel> res = new JsonResponse<DropDownModel>();
		Boolean data = false;
		byte[] decodedId = Base64.getDecoder().decode(id);
		String decodedString1 = new String(decodedId);
		session.setAttribute("PATIENT_ID", decodedString1);

		byte[] decodepw = Base64.getDecoder().decode(pw);
		String decodedString2 = new String(decodepw);
		
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "get-password-patient?id=" + decodedString1, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(res);
		if(res.getBody()!=null) {			//checks if body is null or not
			ObjectMapper mapper = new ObjectMapper();
			DropDownModel pwOfPatient = mapper.convertValue(res.getBody(),
					new TypeReference<DropDownModel>() {
					});
			
			if(!pwOfPatient.getName().equals("") || pwOfPatient.getName() != null) {						//checks if this list isempty or not
				data = psw.matches(decodedString2, pwOfPatient.getName());
				if (data == true) {
					res.setMessage("success");
				}else {
						res.setMessage("Incorrect Password");
				}
			}else { 
				if(res.getMessage() != null) {
					res.setCode(res.getMessage());
					res.setMessage("Incorrect Password");
				}
			}
		}else {
			res.setMessage("Invalid UserID");
		}
		logger.info("Method : getpatientPasswordById ends");
		System.out.println(res);
		return res;
	}
 // post mapping for addding data
 	@SuppressWarnings("unchecked")
	public String getDoctorUserAccountnt(String userid) {
 		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
 		try {
 			resp = restTemplate.getForObject(env.getDoctorUrl() + "getDoctor-account?userid=" + userid,
 					 JsonResponse.class);
 		} catch (RestClientException e) {
 			e.printStackTrace();
 		}
 		ObjectMapper mapper = new ObjectMapper();

		DropDownModel quotationNewModel = mapper.convertValue(resp.getBody(),
				new TypeReference<DropDownModel>() {
				});
 		return quotationNewModel.getName();
 	}
 	@SuppressWarnings("unchecked")
 	@PostMapping("/view-doctor-dashboard-consultant-add")
 	public @ResponseBody JsonResponse<DropDownModel> addPatientConsultant(Model model, HttpSession session,
 			@RequestBody PatientConsultantModel patientConsultantModel) {
 		logger.info("Method : addPatientConsultant starts");
 		String userid = (String) session.getAttribute("USER_ID");
 		//System.out.println("octorId :"+userid);
 		session.setAttribute("doctor_account", getDoctorUserAccountnt(userid));
 		patientConsultantModel.setDoctor((String) session.getAttribute("doctor_account"));
 		//System.out.println(patientConsultantModel);
 		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();

 		try {
 			resp = restTemplate.postForObject(env.getDoctorUrl() + "doctor-patientConsultantAdd?userid=" + userid,
 					patientConsultantModel, JsonResponse.class);
 		} catch (RestClientException e) {
 			e.printStackTrace();
 		}
 		if (resp.getMessage() != "" && resp.getMessage() != null) {
 			resp.setCode(resp.getMessage());
 			resp.setMessage("Unsuccess");
 		} else {
 			resp.setMessage("Success");
 		}

 		logger.info("Method : addPatientConsultant ends");
 		return resp;
 	}
 	/*
	 * autosearch of doctor/reception for Share Appointment 
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-doctor-dashboard-doctor-reception-list" })
	public @ResponseBody JsonResponse<DoctorShareApponitmaentModel> getDoctorReceptionListAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getDoctorReceptionAutoSearch starts");

		JsonResponse<DoctorShareApponitmaentModel> res = new JsonResponse<DoctorShareApponitmaentModel>();

		try {
			res = restTemplate.getForObject(env.getDoctorUrl() + "getDoctorReceptionListAutoSearch?id=" + searchValue,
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

		logger.info("Method : getDoctorReceptionAutoSearch ends");
		return res;
	}
/*
 * Save Share Appointment
 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-doctor-dashboard-share-appointment")
	public @ResponseBody JsonResponse<Object> shareAppointmentsave(Model model, HttpSession session,

			@RequestBody DoctorShareApponitmaentModel shareApponitmaentModel) {

		logger.info("Method : addpersonalsave starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		//BigInteger pId = new BigInteger(userId);

		shareApponitmaentModel.setUserid(userId);
		
	
		try {
			resp = restTemplate.postForObject(env.getDoctorUrl()+ "shareAppointmentsave", shareApponitmaentModel,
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

		logger.info("Method : addpersonalsave ends");

		return resp;
	}
	/*
	 * get dashboard count
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "view-doctor-dashboard-count" })
	public @ResponseBody JsonResponse<DoctorDashboardCountModel> getDashboardCount(HttpSession session,Model model, @RequestParam String date) {
		logger.info("Method : getpatientDetailsById starts");
		String userid = (String) session.getAttribute("USER_ID");
		JsonResponse<DoctorDashboardCountModel> res = new JsonResponse<DoctorDashboardCountModel>();
		try {
			res = restTemplate.getForObject(env.getDoctorUrl() + "getDashboardCount?date="+ date + "&userid="+userid, JsonResponse.class);
			System.out.println("@@@@@@@@@@@@@@@@@@@@"+res);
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
}
