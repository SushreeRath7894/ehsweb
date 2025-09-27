package nirmalya.aathithya.webmodule.patient.controller;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.List;

import nirmalya.aathithya.webmodule.chemist.model.ChemistPrescriptionModel;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.lab.model.HealthCheckUpModel;
import nirmalya.aathithya.webmodule.lab.model.LabManageTestModel;
import nirmalya.aathithya.webmodule.patient.model.MedicationCemistModel;
import nirmalya.aathithya.webmodule.patient.model.PatientBloodBankModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDashboardModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;
import nirmalya.aathithya.webmodule.patient.model.PatientRequestAmbulanceModel;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;

@Controller
@RequestMapping(value = { "user/" })
public class PatientDashboardController {
	Logger logger = LoggerFactory.getLogger(PatientDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	/*
	 * Get Mapping for view-my-dashboard
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard")
	public String viewMyDashboard(Model model, HttpSession session) {

		logger.info("Method : viewMyDashboard starts");
		
		 
		// Dashboard Medication
		String userId = (String) session.getAttribute("USER_ID");
	
		try {
			PatientDashboardModel[] region1 = restTemplate.getForObject(env.getUserUrl() + "getBooking1?id=" + userId,
					PatientDashboardModel[].class);
			List<PatientDashboardModel> RegiontList1 = Arrays.asList(region1);
			model.addAttribute("bookinngList1", RegiontList1);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			MedicationCemistModel[] region12 = restTemplate.getForObject(env.getUserUrl() + "rest-getlab?id=" + userId,
					MedicationCemistModel[].class);
			List<MedicationCemistModel> bookinngList12 = Arrays.asList(region12);
			model.addAttribute("bookinngList12", bookinngList12);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Appointment Count

		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			PatientDashboardModel[] region = restTemplate
					.getForObject(env.getUserUrl() + "appointmentCount?id=" + userId1, PatientDashboardModel[].class);
			List<PatientDashboardModel> appointmentCount = Arrays.asList(region);
			model.addAttribute("appointmentCount", appointmentCount);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// List<String> modlist = (List<String>) session.getAttribute("MODULELIST");
		//
		// session.setAttribute("moduleId", modlist.get(0));

		// alergy name drop down
		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allerName-Dashboard-list",
					DropDownModel[].class);
			List<DropDownModel> alernameList = Arrays.asList(allerName);

			model.addAttribute("alernameList", alernameList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		// alergy type drop down
		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allertype-Dashboard-list",
					DropDownModel[].class);
			List<DropDownModel> alertypeList = Arrays.asList(allerName);

			model.addAttribute("alertypeList", alertypeList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {
			DropDownModel[] BloodGroup = restTemplate.getForObject(env.getUserUrl() + "getbloodgroupListnew",
					DropDownModel[].class);
			List<DropDownModel> bloodgroupList = Arrays.asList(BloodGroup);
			model.addAttribute("bloodgroupList", bloodgroupList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		try {
			DropDownModel[] findAndBook = restTemplate.getForObject(env.getUserUrl() + "getDoctorName",
					DropDownModel[].class);
			List<DropDownModel> getDoctorList = Arrays.asList(findAndBook);

			model.addAttribute("doctorList", getDoctorList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		model.addAttribute("pId", userId1);
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists-govtscheme",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		
		
		
		logger.info("Method : viewMyDashboard ends");
		return "patient/patientDashboard";
	}

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-profile")
	public @ResponseBody JsonResponse<PatientDashboardModel> editDashBoardProfile(HttpSession session) {

		logger.info("Method : editDashBoardProfile starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "editDashBoardProfile?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		String profile = null;
		if (customer.getPatImage() != null && customer.getPatImage() != "" && !customer.getPatImage().equals("null")) {

			profile = env.getBaseURL() + "document/profile/" + customer.getPatImage();
			customer.setPatImage(profile);
		}

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : editDashBoardProfile ends");
		return response;
	}

	// Emergency Contact
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-emergency-contact-profile")
	public @ResponseBody JsonResponse<PatientDashboardModel> editDashBoardEmergencyContact(HttpSession session) {

		logger.info("Method : editDashBoardEmergencyContact starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "editDashBoardEmergencyContact?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : editDashBoardEmergencyContact ends");
		return response;
	}

	// Appointment Dashboard


	@SuppressWarnings("unchecked")

	@GetMapping("view-my-dashboard-appointment")
	public @ResponseBody JsonResponse<List<PatientDashboardModel>> dashboardAppointment(HttpSession session) {

		logger.info("Method : dashboardAppointment starts");

		JsonResponse<List<PatientDashboardModel>> response = new JsonResponse<List<PatientDashboardModel>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardAppointment?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDashboardModel> customer = mapper.convertValue(response.getBody(),
				new TypeReference<List<PatientDashboardModel>>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : dashboardAppointment ends");
		return response;
	}

	// Insurance Dashboard

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-ainsurance")
	public @ResponseBody JsonResponse<PatientDashboardModel> dashboardInsurance(HttpSession session) {

		logger.info("Method : dashboardInsurance starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardInsurance?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : dashboardInsurance ends");
		return response;
	}

	// Allergy Dashboard
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-aallergy")
	public @ResponseBody JsonResponse<PatientDashboardModel> dashboardAllergy(HttpSession session) {

		logger.info("Method : dashboardAllergy starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardAllergy?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : dashboardAllergy ends");
		return response;
	}

	// Test Report Name Dashboard

	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-my-dashboard-test-report-name") public @ResponseBody
	 * JsonResponse<PatientDashboardModel> dashboardTestReportn(HttpSession session)
	 * {
	 * 
	 * logger.info("Method : dashboardTestReportn starts");
	 * 
	 * JsonResponse<PatientDashboardModel> response = new
	 * JsonResponse<PatientDashboardModel>(); String userId = ""; try {
	 * 
	 * userId = (String) session.getAttribute("USER_ID");
	 * 
	 * response = restTemplate.getForObject(env.getUserUrl() +
	 * "dashboardTestReportn?id=" + userId, JsonResponse.class); } catch (
	 * 
	 * RestClientException e) { e.printStackTrace(); } ObjectMapper mapper = new
	 * ObjectMapper();
	 * 
	 * PatientDashboardModel customer = mapper.convertValue(response.getBody(), new
	 * TypeReference<PatientDashboardModel>() { });
	 * 
	 * 
	 * response.setBody(customer); if (response.getMessage() != null &&
	 * response.getMessage() != "") { response.setCode(response.getMessage());
	 * response.setMessage("Unsuccess");
	 * 
	 * } else { response.setMessage("Success"); }
	 * logger.info("Method : dashboardTestReportn ends"); return response; }
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("view-my-dashboard-test-report-name")
	public @ResponseBody JsonResponse<List<PatientDashboardModel>> dashboardTestReportn(HttpSession session) {

		logger.info("Method : dashboardTestReportn starts");

		JsonResponse<List<PatientDashboardModel>> response = new JsonResponse<List<PatientDashboardModel>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardTestReportn?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDashboardModel> customer = mapper.convertValue(response.getBody(),
				new TypeReference<List<PatientDashboardModel>>() {
				});
		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}


		logger.info("Method : dashboardTestReportn ends");
		return response;
	}
	 
	

	// Patient Family Doctors Dashboard
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-family-doctors")
	public @ResponseBody JsonResponse<PatientDashboardModel> dashboardFamilyDoctors(HttpSession session) {

		logger.info("Method : dashboardFamilyDoctors starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardFamilyDoctors?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : dashboardFamilyDoctors ends");
		return response;
	}

	// Patient MedCondition Name Dashboard
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-med-condition-name")
	public @ResponseBody JsonResponse<PatientDashboardModel> dashboardMedCondtnName(HttpSession session) {

		logger.info("Method : dashboardMedCondtnName starts");

		JsonResponse<PatientDashboardModel> response = new JsonResponse<PatientDashboardModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "dashboardMedCondtnName?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		PatientDashboardModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDashboardModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : dashboardMedCondtnName ends");
		return response;
	}

	/*
	 * VIEW alergy
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-alergy-through-ajax")
	public @ResponseBody List<PatientDetailsNewModel> allergyDashboardView(HttpSession session) {

		logger.info("Method :allergyDashboardView starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "allergyDashboardView?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :allergyDashboardView ends");
		return resp.getBody();
	}

	/*
	 * Allergy Save
	 * 
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-my-dashboard-alergy-save")
	public @ResponseBody JsonResponse<Object> savedpatallergyDashboard(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savedpatallergyDashboard starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "savedpatallergyDashboard", patientDetailsNewModel,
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

		logger.info("Method : savedpatallergyDashboard starts");
		return resp;
	}

	/*
	 * view vital sign
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-edit-vitalsign")
	public @ResponseBody List<PatientDetailsNewModel> editpatientvitalsignnew(HttpSession session) {

		logger.info("Method :editpatientvitalsignnew starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "editpatientvitalsignnew-dashboard?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editpatientvitalsignnew ends");
		return resp.getBody();
	}

	/*
	 * vitals Save
	 * 
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-my-dashboard-alergy-vitals-add")
	public @ResponseBody JsonResponse<Object> savevitalsDashboard(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savevitalsDashboard starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "savevitalsDashboard", patientDetailsNewModel,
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
		logger.info("Method : savevitalsDashboard starts");
		return resp;
	}
	/*
	 * AutoSearch For Ambulance
	 */

	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-my-dashboard-ambulance-get-list" })
	public @ResponseBody JsonResponse<PatientRequestAmbulanceModel> getFamilyListAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getAmbulanceListAutoSearch starts");

		JsonResponse<PatientRequestAmbulanceModel> res = new JsonResponse<PatientRequestAmbulanceModel>();

		try {
			res = restTemplate.getForObject(env.getUserUrl() + "getAmbulanceListAutoSearch?id=" + searchValue,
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

		logger.info("Method : getAmbulanceListAutoSearch ends");
		return res;
	}
	/*
	 * save patient Family Request
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-my-dashboard-ambulanceRequest-save")
	public @ResponseBody JsonResponse<Object> savepatientAmbulanceRequest(
			@RequestBody PatientRequestAmbulanceModel patientRequestAmbulanceModel, HttpSession session) {
		logger.info("Method : savepatientAmbulanceRequest starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		// String roleId = "";

		// ArrayList<String> demo = new ArrayList<String>();

		try {
			userId = (String) session.getAttribute("USER_ID");
			// demo = (ArrayList<String>) session.getAttribute("USER_ROLES");

		} catch (Exception e) {
			e.printStackTrace();
		}
		String pId = new String(userId);
		patientRequestAmbulanceModel.setPatientId(pId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-savepatientAmbulanceRequest",
					patientRequestAmbulanceModel, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : savepatientAmbulanceRequest starts");
		return resp;
	}

	/*
	 * view Ambulane Request
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-ambulance-request")
	public @ResponseBody List<PatientRequestAmbulanceModel> viewAmbulancaRequest(HttpSession session,
			@RequestParam String place) {

		logger.info("Method :viewAmbulancaRequest starts");

		JsonResponse<List<PatientRequestAmbulanceModel>> resp = new JsonResponse<List<PatientRequestAmbulanceModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewAmbulancaRequest?id=" + userId + "&place=" + place,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientRequestAmbulanceModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientRequestAmbulanceModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :viewAmbulancaRequest ends");
		return resp.getBody();
	}

	/*
	 * view emergency contact
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-edit-emercontact")
	public @ResponseBody List<PatientDetailsNewModel> editpatientemercontactnew(HttpSession session) {

		logger.info("Method :editpatientemercontactnew starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "patientemercontactDashboard?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :editpatientemercontactnew ends");
		return resp.getBody();
	}

	/*
	 * view family doctor
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-edit-famdoc")
	public @ResponseBody List<PatientDetailsNewModel> editpatientfamdocnew(HttpSession session) {

		logger.info("Method :editpatientfamdocnew starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "editpatientfamdocDashboard?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editpatientfamdocnew ends");
		return resp.getBody();
	}

	/*
	 * AutoSearch For Blood Bank
	 */

	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-my-dashboard-BloodBank-get-list" })
	public @ResponseBody JsonResponse<PatientBloodBankModel> getBloodBankAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getBloodBankAutoSearch starts");

		JsonResponse<PatientBloodBankModel> res = new JsonResponse<PatientBloodBankModel>();

		try {
			res = restTemplate.getForObject(env.getUserUrl() + "getBloodBankListAutoSearch?id=" + searchValue,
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

		logger.info("Method : getBloodBankAutoSearch ends");
		return res;
	}
	/*
	 * save patient Blood Request
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-my-dashboard-BloodRequest-save")
	public @ResponseBody JsonResponse<List<Object>> savepatientBloodRequest(
			@RequestBody PatientBloodBankModel patientBloodBankModel, HttpSession session) {
		logger.info("Method : savepatientBloodRequest starts");
		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();
		String userId = "";
		String dateFormat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (patientBloodBankModel.getDate() != null && patientBloodBankModel.getDate() != "") {
			patientBloodBankModel.setDate(DateFormatter.inputDateFormat(patientBloodBankModel.getDate(), dateFormat));
		}
		patientBloodBankModel.setPatientId(userId);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-savepatientBloodRequest", patientBloodBankModel,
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

		logger.info("Method : savepatientBloodRequest starts");
		return resp;
	}

	/*
	 * view patient blood request
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-BloodRequest-view")
	public @ResponseBody JsonResponse<List<PatientBloodBankModel>> viewBloodRequest(HttpSession session) {
		logger.info("Method : viewBloodRequest starts");

		JsonResponse<List<PatientBloodBankModel>> resp = new JsonResponse<List<PatientBloodBankModel>>();
		String userId = "";
		String dateFormat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-viewPatientBloodRequest?userId=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientBloodBankModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientBloodBankModel>>() {
				});
		for (PatientBloodBankModel a : patientHistoryModel) {

			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}
				
		}
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : viewBloodRequest starts");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("view-my-dashboard-timeline")
	public @ResponseBody JsonResponse<List<PatientDetailsNewModel>> getPatientTimeline(HttpSession session) {

		logger.info("Method : getPatientTimeline starts");

		JsonResponse<List<PatientDetailsNewModel>> response = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "rest-getPatientTimeline?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> customer = mapper.convertValue(response.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}


		logger.info("Method : getPatientTimeline ends");
		return response;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-my-dashboard-nearest-place" })
	public @ResponseBody JsonResponse<List<DropDownModel>> getAllDetails(Model model, @RequestParam String drid, @RequestParam String type,
			 @RequestParam String place,
			HttpSession session) {
		logger.info("Method :getAllDetails starts");
		
		/*
		 * System.out.println("doctor id "+drid);
		 * System.out.println(drid.getClass().getSimpleName());
		 * System.out.println("type id "+type);
		 * System.out.println(type.getClass().getSimpleName());
		 * System.out.println("place name "+place);
		 * System.out.println(place.getClass().getSimpleName());
		 */

		JsonResponse<List<DropDownModel>> res = new JsonResponse<List<DropDownModel>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getFullDetails?drid=" + drid +"&type="+type+"&place="+place 					,JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		ObjectMapper mapper = new ObjectMapper();
		List<DropDownModel> customerNewModel = mapper.convertValue(res.getBody(),
				new TypeReference<List<DropDownModel>>() {
				});
		String drProfDoc = null;
		for(int i = 0 ;i<customerNewModel.size();i++) {
			//customerNewModel.get(i).getImage();
			if (customerNewModel.get(i).getImage() != null && customerNewModel.get(i).getImage() != ""
					&& !customerNewModel.get(i).getImage().equals("null")) {

				drProfDoc = env.getBaseURL() + "document/drProfDoc/" + customerNewModel.get(i).getImage();
				customerNewModel.get(i).setImage(drProfDoc);
			}

		}
		
		res.setBody(customerNewModel);
		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}

		logger.info("Method : getAllDetails  ends");
		return res;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-my-dashboard-getdoctor-type" })
	public @ResponseBody JsonResponse<List<DropDownModel>> getDoctorType(Model model, @RequestParam String id,
			HttpSession session) {
		logger.info("Method : getDoctorTypet starts");

		JsonResponse<List<DropDownModel>> res = new JsonResponse<List<DropDownModel>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getPropertyType?id=" + id,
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
		logger.info("Method : get getDoctorType  ends");
		return res;
	}
	// Package list view
	
		@SuppressWarnings("unchecked")

		@GetMapping("view-my-dashboard-package-list")
		public @ResponseBody List<LabManageTestModel> viewPackageList(HttpSession session, Model model,@RequestParam Integer id) {

			logger.info("Method :viewPackageList starts");
			JsonResponse<List<LabManageTestModel>> resp = new JsonResponse<List<LabManageTestModel>>();
		
			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-viewPackageList-health?id=" + id,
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
		 
		
		/*
		 * @SuppressWarnings("unchecked")
		 * 
		 * @GetMapping(value = { "view-my-dashboard-package-list" })
		 * public @ResponseBody JsonResponse<Object> viewPackageList(@RequestParam
		 * Integer packageId) { logger.info("Method : viewPackageList starts");
		 * JsonResponse<Object> res = new JsonResponse<Object>(); try { res =
		 * restTemplate.getForObject(env.getUserUrl() +
		 * "rest-viewPackageList-health?id=" + packageId, JsonResponse.class); } catch
		 * (Exception e) { e.printStackTrace(); } if (res.getMessage() != null) {
		 * res.setCode(res.getMessage()); res.setMessage("Unsuccess"); } else {
		 * res.setMessage("success"); }
		 * logger.info("Method : viewPackageList ends"+res); return res;
		 * 
		 * }
		 */
		/*
		 * Organization Name autoSearch
		 */
		
		@SuppressWarnings("unchecked")
		@PostMapping(value = { "view-my-dashboard-autosearch" })
		public @ResponseBody JsonResponse<HealthCheckUpModel> getDashboardSearchList(Model model,
				@RequestBody String searchValue, BindingResult result) {
			logger.info("Method : getDashboardSearchList starts");
			JsonResponse<HealthCheckUpModel> res = new JsonResponse<HealthCheckUpModel>();

			try {
				res = restTemplate.getForObject(env.getUserUrl() + "rest-getOrganizationSearchList-health?id=" + searchValue,
						JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("getDashboardSearchList: " + e.getMessage());
			}

			if (res.getMessage() != null) {

				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getDashboardSearchList ends");
			return res;
		}

		@SuppressWarnings("unchecked")

		@GetMapping("view-my-dashboard-locationwise-lab")
		public @ResponseBody JsonResponse<List<MedicationCemistModel>> veiwChemistForMedicine(HttpSession session, Model model, @RequestParam String place) {

			logger.info("Method : veiwChemistForMedicine starts");
			JsonResponse<List<MedicationCemistModel>> response = new JsonResponse<List<MedicationCemistModel>>();
			String userId = "";
			try {

				userId = (String) session.getAttribute("USER_ID");

				response = restTemplate.getForObject(env.getUserUrl() + "rest-labLists?place=" + place,
						JsonResponse.class);
			} catch (

			RestClientException e) {
				e.printStackTrace();
				logger.error("veiwChemistForMedicine: " + e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<MedicationCemistModel> customer = mapper.convertValue(response.getBody(),
					new TypeReference<List<MedicationCemistModel>>() {
					});

			response.setBody(customer);
			if (response.getMessage() != null && response.getMessage() != "") {
				response.setCode(response.getMessage());
				response.setMessage("Unsuccess");
			} else {
				response.setMessage("Success");
			}
			response.setBody(customer);
			logger.info("Method : veiwChemistForMedicine ends"+response);
			return response;
		}

		@SuppressWarnings("unchecked")

		@GetMapping(value = { "view-my-dashboard-ehealth-users" })
		public @ResponseBody JsonResponse<Object> getEhealthUser(@RequestParam String id,HttpSession session) {
			logger.info("Method : getEhealthUser starts");
			JsonResponse<Object> res = new JsonResponse<Object>();
			String userId ="";
			try {
				userId = (String) session.getAttribute("USER_ID");
				res = restTemplate.getForObject(env.getUserUrl() + "rest-ehealthUserNames?id=" + userId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("getEhealthUser: " + e.getMessage());
			}
			if (res.getMessage() != null) {
				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getEhealthUser ends");
			return res;

		}
		
		@SuppressWarnings("unchecked")

		@PostMapping("/view-my-dashboard-add-healthPrevent")
		public @ResponseBody JsonResponse<Object> addhealthPrevent(@RequestBody List<LabManageTestModel> goalMasterModel,
				HttpSession session) {
			logger.info("Method : addhealthPrevent starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();

			String userId = "";

			try {
				userId = (String) session.getAttribute("USER_ID");
			} catch (Exception e) {
				e.printStackTrace();
			}
			for (LabManageTestModel a : goalMasterModel) {
				a.getPackagePrice();
				a.getGroupName();
				a.getTestDiscounts();
				a.setLabId(userId);

			}
			try {

				resp = restTemplate.postForObject(env.getUserUrl() + "rest-addhealthPrevent", goalMasterModel,
						JsonResponse.class);

			} catch (RestClientException e) {
				e.printStackTrace();
				logger.error("addhealthPrevent: " + e.getMessage());
			}

			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method : addhealthPrevent ends");
			
			return resp;
		}


		@SuppressWarnings("unchecked")

		@GetMapping("view-my-dashboard-healthprevent-family")
		public @ResponseBody JsonResponse<List<LabManageTestModel>> healthPreventFamily(HttpSession session) {

			logger.info("Method : healthPreventFamily starts");

			JsonResponse<List<LabManageTestModel>> response = new JsonResponse<List<LabManageTestModel>>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				response = restTemplate.getForObject(env.getUserUrl() + "rest-healthPreventFamily?id=" + userId,
						JsonResponse.class);
			} catch (RestClientException e) {
				e.printStackTrace();
				logger.error("healthPreventFamily: " + e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<LabManageTestModel> customer = mapper.convertValue(response.getBody(),
					new TypeReference<List<LabManageTestModel>>() {
					});
			response.setBody(customer);
			if (response.getMessage() != null && response.getMessage() != "") {
				response.setCode(response.getMessage());
				response.setMessage("Unsuccess");

			} else {
				response.setMessage("Success");
			}
			logger.info("Method : healthPreventFamily ends");
			return response;
		}
		

}
