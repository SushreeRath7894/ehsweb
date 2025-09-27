package nirmalya.aathithya.webmodule.dashboard.controller;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.master.controller.ExcelLocationReport;
import nirmalya.aathithya.webmodule.master.model.LocationMasterModel;
import nirmalya.aathithya.webmodule.user.controller.AccessController;
import nirmalya.aathithya.webmodule.user.model.CmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.DashboardCountBoxModel;
import nirmalya.aathithya.webmodule.user.model.DmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.HighRiskDashboardModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;

/**
 * @author Nirmalya Labs
 *
 */
@Controller
public class DMDashboardController {

	Logger logger = LoggerFactory.getLogger(DMDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRolesAndModuleIdModel userModel;

	@GetMapping("/dmdashboard")
	public String cmDashboard(Model model, HttpSession session) {
		logger.info("Method : user starts");
		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			DmDashboardModel[] region = restTemplate.getForObject(env.getUserUrl() + "dmDashboardGetIdd?id=" + userId1,
					DmDashboardModel[].class);

			List<DmDashboardModel> dmDashboardGetIdd = Arrays.asList(region);
			model.addAttribute("dmDashboardGetIdd", dmDashboardGetIdd);
			model.addAttribute("logo", dmDashboardGetIdd.get(0).getLogo());
			model.addAttribute("cm", dmDashboardGetIdd.get(0).getImage());
			model.addAttribute("name", dmDashboardGetIdd.get(0).getName());
			model.addAttribute("dmName", dmDashboardGetIdd.get(0).getDmName());
			model.addAttribute("countryId", dmDashboardGetIdd.get(0).getCountryId());
			model.addAttribute("distName", dmDashboardGetIdd.get(0).getDistName());
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}
		session.setAttribute("USER_ID", userId1);
		
		try {
			DropDownModel[] month = restTemplate.getForObject(env.getUserUrl() + "get-month-list",
					DropDownModel[].class);
			List<DropDownModel> monthList = Arrays.asList(month);
			model.addAttribute("monthList", monthList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		
		try {
			DropDownModel[] year = restTemplate.getForObject(env.getUserUrl() + "get-year-list",
					DropDownModel[].class);
			List<DropDownModel> yearList = Arrays.asList(year);
			model.addAttribute("yearList", yearList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : user ends");
		return "user/dmDashboard";
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-currentdatedate" })
	public @ResponseBody JsonResponse<Object> getCountTotalRegYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountTotalRegYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountTotalRegYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountTotalRegYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-currentdatedate-tested" })
	public @ResponseBody JsonResponse<Object> getCountTestcurrentdatedate(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountTestcurrentdatedate starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountTestcurrentdatedate?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountTestcurrentdatedate ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-normalYear" })
	public @ResponseBody JsonResponse<Object> getnormalYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getnormalYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getnormalYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getnormalYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-BothScreeningYear" })
	public @ResponseBody JsonResponse<Object> getBothScreeningYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate,HttpSession session) {

		logger.info("Method : getBothScreeningYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getBothScreeningYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getBothScreeningYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-HighRiskYear" })
	public @ResponseBody JsonResponse<Object> getHighRiskYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getHighRiskYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHighRiskYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getHighRiskYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-TodayRegYear" })
	public @ResponseBody JsonResponse<Object> getTodayRegYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getTodayRegYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTodayRegYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getTodayRegYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-ScreeningYear" })
	public @ResponseBody JsonResponse<Object> getCountScreeningYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountScreeningYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountScreeningYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountScreeningYear ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-ChkupYear" })
	public @ResponseBody JsonResponse<Object> getCountChkupYear(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountChkupYear starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountChkupYear?district=" + district
					+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountChkupYear ends"+resp);
		return resp;
	}
// Gender wise Patient number
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-genderWise-patientno" })
	public @ResponseBody JsonResponse<Object> getgenderwisePatientNo(Model model, @RequestParam("district") String encodedistrict,
			@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getPatientNo starts");

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "genderWise-patientnodm?district=" + district + "&fromDate="
					+ fromDate + "&toDate=" + toDate, JsonResponse.class);

		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("getgenderwisePatientNo"+e.getMessage());
		}

		if (resp.getMessage() != null && resp.getMessage() != "") {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("success");
		}
		logger.info("Method : getPatientNo ends"+resp);
		return resp;
	}
	// Gender wise Patient number
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-genderWise-patientno-after" })
		public @ResponseBody JsonResponse<Object> getgenderwisePatientNoAfter(Model model, @RequestParam("district") String encodedistrict,
				@RequestParam String fromDate,
				@RequestParam String currentDate, HttpSession session) {

			logger.info("Method : getgenderwisePatientNoAfter starts");

			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getgenderwisePatientNoAfter?district=" + district + "&fromDate="
						+ fromDate + "&currentDate=" + currentDate, JsonResponse.class);

			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				logger.error("getgenderwisePatientNoAfter"+e.getMessage());
			}

			if (resp.getMessage() != null && resp.getMessage() != "") {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("success");
			}
			logger.info("Method : getgenderwisePatientNoAfter ends"+resp);
			return resp;
		}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-areaWise-patientno" })
	public @ResponseBody JsonResponse<Object> getAreaPatientNo(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAreaPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "areWise-patientnodm?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getAreaPatientNo ends"+resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-ageWise-patientno" })
	public @ResponseBody JsonResponse<Object> getAgePatientNo(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAgePatientNo starts"+fromDate);
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "ageWise-patientnodm?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getAgePatientNo ends"+resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-diseaseWise-patientno" })
	public @ResponseBody JsonResponse<Object> getDiseaseMaleFemalePatientNo(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAgePatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "diseaseWise-patientnodm?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getDiseasePatientNo ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-high-risk-data-location-wise" })
	public @ResponseBody JsonResponse<Object> getHighRiskLocationWise(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAreaPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHighRiskLocationWise-dms?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getHighRiskLocationWise ends"+resp);
		return resp;
	}
	// Total Health Checkup Status

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-health-checkup-statuss" })
	public @ResponseBody JsonResponse<Object> getTotalHealthCheckup(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalHealthCheckup starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-totalHealthCheckupdm?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTotalHealthCheckup ends"+resp);
		return resp;
	}

	// Total Health Checkup Status Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-healthchkup-status-drilldown" })
	public @ResponseBody JsonResponse<Object> getHlthChkStatusDrkdwn(Model model,
			@RequestParam("district") String encodestate, @RequestParam("value") String encodevalue,
			@RequestParam("gender1") String encodegender1, HttpSession session) {

		logger.info("Method : getHlthChkStatusDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodegender1.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		String gender1 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHlthChkStatusDrkdwn-dm?district=" + district
					+ "&value=" + value + "&gender1=" + gender1, JsonResponse.class);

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
		logger.info("Method : getHlthChkStatusDrkdwn ends" + resp);
		return resp;
	}

	// Total Health Checkup Status Disease Wise Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-healthchkup-diseasewise-drilldown" })
	public @ResponseBody JsonResponse<Object> getHlthChkStatusDiseasewisedrilldwn(Model model,
			@RequestParam("district") String encodestate, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHlthChkStatusDiseasewisedrilldwn-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);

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
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn ends" + resp);
		return resp;
	}

	// Total Health Checkup Status Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-view-healthChkupStatusagGrid")
	public @ResponseBody List<CmDashboardModel> healthChkupStatusagGrid(Model model,
			@RequestParam("district") String encodestate, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : healthChkupStatusagGrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-healthChkupStatusagGrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : healthChkupStatusagGrid ends");
		return patientDetails.getBody();
	}

	// Disese wise total patient no
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-dieaseWise-patientno" })
	public @ResponseBody JsonResponse<Object> getDiseaseWisePatientNo(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getDiseaseWisePatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "dieaseWise-patientnodm?district=" + district + "&fromDate="
					+ fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getDiseaseWisePatientNo ends");
		return resp;
	}

	// treanding disease

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-top-treanding-disease" })
	public @ResponseBody JsonResponse<Object> getreandingDisease(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getreandingDisease starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "treanding-diseasedm?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getreandingDisease ends");
		return resp;
	}

	// Count test details
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-testDetails" })
	public @ResponseBody JsonResponse<Object> getCountTestDetails(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountTestDetails starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-count-TestDetailsdm?district=" + district
					+ "&fromDate=" + fromDate + "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountTestDetails ends"+resp);
		return resp;
	}

/*	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-testDetails-normal" })
	public @ResponseBody JsonResponse<Object> getCountTestDetails1(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getCountTestDetails1 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-count-TestDetailsdm1?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getCountTestDetails1 ends"+resp);
		return resp;
	}*/
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-tested" })
	public @ResponseBody JsonResponse<Object> getCounttested(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCounttested starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounttested?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCounttested ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-normal" })
	public @ResponseBody JsonResponse<Object> getCountnormal(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountnormal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountnormal?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountnormal ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-bothscreeningchckup" })
	public @ResponseBody JsonResponse<Object> getCountbothscreeningchckup(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountbothscreeningchckup starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountbothscreeningchckup?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountbothscreeningchckup ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-highrisk" })
	public @ResponseBody JsonResponse<Object> getCounthighrisk(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCounthighrisk starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounthighrisk?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCounthighrisk ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-todayregd" })
	public @ResponseBody JsonResponse<Object> getCounttodayregd(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCounttodayregd starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounttodayregd?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCounttodayregd ends"+resp);
		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-screening" })
	public @ResponseBody JsonResponse<Object> getCountscreening(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountscreening starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountscreening?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountscreening ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-count-chkup" })
	public @ResponseBody JsonResponse<Object> getCountchkup(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate
			, @RequestParam String currentdatedate, HttpSession session) {

		logger.info("Method : getCountchkup starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		
		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountchkup?district=" + district
					+ "&fromDate=" + fromDate+ "&currentdatedate=" + currentdatedate, JsonResponse.class);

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
		logger.info("Method : getCountchkup ends"+resp);
		return resp;
	}
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/dmdashboard-disease-lists" })
	public @ResponseBody JsonResponse<Object> dashboardDiseaseList(@RequestParam String district) {
		logger.info("Method : dashboardDiseaseList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-countTestDisease-dist?district=" + district,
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
		logger.info("Method : dashboardDiseaseList ends" + res);
		return res;

	}

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "dmdashboard-areaWise-bodyanalyzer" })
	public @ResponseBody JsonResponse<Object> getDiseaseBodyAnalyser(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("diease") String encodediease) {
		logger.info("Method : getDistList starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
		String district = (new String(encodeByte1));
		String diease = (new String(encodeByte2));
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "areWise-getDiseaseBodyAnalyser-dist?district=" + district + "&diease=" + diease,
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
		logger.info("Method : getDiseaseBodyAnalyser ends");
		return res;

	}

	// Total Coronary Heart Disease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalCopronaryDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalCoronary(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalCoronary starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCoronary?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalCoronary ends");
		return res;

	}

	// Total Heart Disease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalHeartDisease" })
	public @ResponseBody JsonResponse<List<Object>> getHeartDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getTotalCoronary starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getHeartDiseaseTotal?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getHeartDiseaseTotal ends");
		return res;

	}

	// Total Kidney Disease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalKidney" })
	public @ResponseBody JsonResponse<List<Object>> getKidneyDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getKidneyDiseaseTotal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();

		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getKidneyDiseaseTotals?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getKidneyDiseaseTotal ends");
		return res;

	}

	// Total Liver Disease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalLiverDisease" })
	public @ResponseBody JsonResponse<List<Object>> getLiverDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getLiverDiseaseTotal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getLiverDiseaseTotal?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getLiverDiseaseTotal ends");
		return res;

	}

	// Total Kidney Disease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-thyroid-disease" })
	public @ResponseBody JsonResponse<List<Object>> getThyroidDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getThyroidDiseaseTotal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getThyroidDiseaseTotal?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getThyroidDiseaseTotal ends");
		return res;

	}

	// Total BP
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-bp-piechart" })
	public @ResponseBody JsonResponse<List<Object>> getBpDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getBpDiseaseTotal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getBpDiseaseTotal?district=" + district + "&fromDate="
					+ fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getBpDiseaseTotal ends");
		return res;

	}

	// Total Bmi
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-bmi-piechart" })
	public @ResponseBody JsonResponse<List<Object>> getBmiDiseaseTotal(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getBmiDiseaseTotal starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getBmiDiseaseTotals?district=" + district + "&fromDate="
					+ fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getBmiDiseaseTotal ends");
		return res;

	}

	// Total getTotalCardioVascularDisease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalCardioVascularDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalCardio(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalBmi6 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCardio?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalCardio ends");
		return res;

	}
	//Download aggrid Data
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-view-regd")
	public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardTotalRegd(Model model, HttpSession session,
			@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
			, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

		logger.info("Method : viewcmDashboardTotalRegd starts"+typeId);
		logger.info("fromDate"+fromDate);
		logger.info("currentdatedate"+currentdatedate +beforeDate +afterDate);

		JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

		try {

			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-dmDashboardViewRegds?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
					+"&currentdatedate="+currentdatedate+"&beforeDate="+beforeDate+"&afterDate="+afterDate,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewdmDashboardTotalRegd"+e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
				new TypeReference<List<DashboardCountBoxModel>>() {
				});
		for(DashboardCountBoxModel m :patientDetail) {
			Base64.Encoder encoder = Base64.getEncoder();  
			String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
			String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
		
			m.setReport(url1);
		}
		logger.info("Method : viewdmDashboardTotalRegd ends");
		return patientDetail;
	}

 @SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-view-regd-totaltested")
	public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardTotalRegdTested(Model model, HttpSession session,
			@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
			, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

		logger.info("Method : viewdmDashboardTotalRegdTested starts"+typeId);
		logger.info("fromDate"+fromDate);
		logger.info("currentdatedate"+currentdatedate);
		logger.info("beforeDate"+beforeDate);
		logger.info("afterDate"+afterDate);

		JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

		try {

			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewdmDashboardTotalRegdTested?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
					+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewdmDashboardTotalRegd"+e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
				new TypeReference<List<DashboardCountBoxModel>>() {
				});
		for(DashboardCountBoxModel m :patientDetail) {
			Base64.Encoder encoder = Base64.getEncoder();  
			String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
			String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
		
			m.setReport(url1);
		}
		logger.info("Method : viewdmDashboardTotalRegdTested ends");
		return patientDetail;
	}
 @SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-view-regd-year")
	public @ResponseBody List<CmDashboardModel> viewdmDashboardTotalRegd1(Model model, HttpSession session,
			@RequestParam String district, @RequestParam String typeId, @RequestParam String currentdatedate) {

		logger.info("Method : viewcmDashboardTotalRegd starts"+typeId);
		logger.info("fromDate"+currentdatedate);

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-dmDashboardViewRegds-year?district=" + district + "&typeId=" + typeId +"&currentdatedate="+currentdatedate,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewdmDashboardTotalRegd"+e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<CmDashboardModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
				new TypeReference<List<CmDashboardModel>>() {
				});
		for(CmDashboardModel m :patientDetail) {
			Base64.Encoder encoder = Base64.getEncoder();  
			String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
			String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
		
			m.setReport(url1);
		}
		logger.info("Method : viewdmDashboardTotalRegd ends");
		return patientDetail;
	}

	// Total getTotalSugar
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalSugar" })
	public @ResponseBody JsonResponse<List<Object>> getTotalSugar(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getTotalSugar starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalSugar-dm?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalSugar ends");
		return res;

	}

	// Total getTotalMyeloma
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalMyeloma" })
	public @ResponseBody JsonResponse<List<Object>> getTotalMyeloma(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getTotalBmi1 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalMyeloma-dm?district=" + district + "&fromDate="
					+ fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalThyroid ends");
		return res;

	}

	// Area Wise Total Health Checkup Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-areaWise-hlthchkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getAreaHlthChkDrkdwn(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getAreaHlthChkDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getAreaHlthChkDrkdwn-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getAreaHlthChkDrkdwn ends");
		return resp;
	}

	// Area Wise Total Health Checkup Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-view-arawiseHealthChkupagGrid")
	public @ResponseBody List<CmDashboardModel> arawiseHealthChkupagGrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : arawiseHealthChkupagGrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		logger.info("value1"+value1);
		logger.info("value2"+value2);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-arawiseHealthChkupagGrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : arawiseHealthChkupagGrid ends"+patientDetails.getBody());
		return patientDetails.getBody();
	}

	// Age Wise Total Health Check-Up Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-agewise-total-healthchkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getAgeWiseTotalHealthDrkdwn(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getAgeWiseTotalHealthDrkdwn-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getAgeWiseTotalHealthDrkdwn ends");
		return resp;
	}

//							Age Wise Total Health Check-Up Ag grid
	@SuppressWarnings("unchecked")

	@GetMapping("dmdashboard-ageWise-health-aggrid")
	public @ResponseBody List<CmDashboardModel> getAgeWiseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAgeWiseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getAgeWiseAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getAgeWiseAggrid ends");
		return patientDetails.getBody();
	}

//							Total Health Check-Up Ag grid
	@SuppressWarnings("unchecked")

	@GetMapping("dmdashboard-view-ageWise-healthchkup-aggrid")
	public @ResponseBody List<CmDashboardModel> agewiseHealthchkupAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : agewiseHealthchkupAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-agewiseHealthchkupAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : agewiseHealthchkupAggrid ends");
		return patientDetails.getBody();
	}

	// High Risk Data Location Wise Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-high-risk-data-location-wise-drilldown" })
	public @ResponseBody JsonResponse<Object> getHighRiskdataDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getHighRiskdataDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
logger.info("value"+value);
logger.info("fromDate"+fromDate);
logger.info("toDate"+toDate);
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getHighRiskDataDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getHighRiskdataDrilldown ends");
		return resp;
	}

	// High Risk Data Location Wise Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-high-risk-data-location-wise-aggrid")
	public @ResponseBody List<CmDashboardModel> getHighRiskAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getHighRiskAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getHighRiskAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getHighRiskAggrid ends");
		return patientDetails.getBody();
	}

//							Test Wise Health Check-Up Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-testwise-health-checkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getTestWiseHealthChkupDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTestWiseHealthChkupDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTestWiseHealthChkupDrilldown-dm?district="
					+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTestWiseHealthChkupDrilldown ends");
		return resp;
	}

	// Test Wise Health Check-Up Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-testwise-health-checkup-aggrid")
	public @ResponseBody List<CmDashboardModel> getTestWiseHealthChkupAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTestWiseHealthChkupAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate
					.getForObject(env.getUserUrl() + "rest-getTestWiseHealthChkupAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2
							+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTestWiseHealthChkupAggrid ends");
		return patientDetails.getBody();
	}

	// Top Trending Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-top-trending-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTopTrendingDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTopTrendingDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTopTrendingDiseaseDrilldown-dm?district="
					+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTopTrendingDiseaseDrilldown ends");
		return resp;
	}

	// Top Trending Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-top-trending-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTopTrendingAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTopTrendingAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTopTrendingAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTopTrendingAggrid ends");
		return patientDetails.getBody();
	}

	// Total BP Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_bp_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalBpDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalBpDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBpDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getTotalBpDrilldown ends");
		return resp;
	}

	// Total BP Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-bp-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalBpAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalBpAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalBpAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalBpAggrid ends");
		return patientDetails.getBody();
	}

	// Total BMI Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_bmi_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalBmiDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalBmiDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBmiDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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

		logger.info("Method : getTotalBmiDrilldown ends");
		return resp;
	}

	// Total BMI Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-bmi-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalBmiAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalBmiAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalBmiAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalBmiAggrid ends");
		return patientDetails.getBody();
	}

	// Total Cardiovascular Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_cardiovascular_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalCardioVascularDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalCardioVascularDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalCardioVascularDrilldown-dm?district="
					+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTotalCardioVascularDrilldown ends");
		return resp;
	}

	// Total Cardiovascular Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total_cardiovascular-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalCardioVascularAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalCardioVascularAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate
					.getForObject(env.getUserUrl() + "rest-getTotalCardioVascularAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalCardioVascularAggrid ends");
		return patientDetails.getBody();
	}

	// Total Coronary Heart Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_coronary-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalCoronaryDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalCoronaryDiseaseDrilldown-dm?district="
					+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTotalCoronaryDiseaseDrilldown ends");
		return resp;
	}

	// Total Coronary Heart Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-coronary-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalCoronaryDiseaseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalCoronaryDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {

			patientDetails = restTemplate
					.getForObject(env.getUserUrl() + "rest-getTotalCoronaryDiseaseAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalCoronaryDiseaseAggrid ends");
		return patientDetails.getBody();
	}

//							Total Heart Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_heart-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalHeartDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalHeartDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalHeartDiseaseDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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

		logger.info("Method : getTotalHeartDiseaseDrilldown ends");
		return resp;
	}

	// Total Heart Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-heart-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalHeartDiseaseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalHeartDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalHeartDiseaseAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalHeartDiseaseAggrid ends");

		return patientDetails.getBody();
	}

	// Total Kidney Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_kidney-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalKidneyDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue	, @RequestParam String fromDate,@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getTotalKidneyDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalKidneyDiseaseDrilldown-dm?district="
					+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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

		logger.info("Method : getTotalKidneyDiseaseDrilldown ends");
		return resp;
	}

	// Total Kidney Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-kidney-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalHKidneyDiseaseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalHKidneyDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {

			patientDetails = restTemplate
					.getForObject(env.getUserUrl() + "rest-getTotalHKidneyDiseaseAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalHKidneyDiseaseAggrid ends");

		return patientDetails.getBody();
	}

	// Total Liver Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_liver-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalLiverDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,
			@RequestParam String toDate,HttpSession session) {

		logger.info("Method : getTotalLiverDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalLiverDiseaseDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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

		logger.info("Method : getTotalLiverDiseaseDrilldown ends");
		return resp;
	}

	// Total Liver Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-liver-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalLiverDiseaseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalLiverDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalLiverDiseaseAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalLiverDiseaseAggrid ends");
		return patientDetails.getBody();
	}

	// Total Thyroid Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total_thyroid-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalThyroidDiseaseDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,
			@RequestParam String fromDate,
			@RequestParam String toDate,HttpSession session) {

		logger.info("Method : getTotalThyroidDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalThyroidDiseaseDrilldown-dm?district="
					+ district + "&value=" + value	+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getTotalThyroidDiseaseDrilldown ends");
		return resp;
	}

	// Total Thyroid Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-total-thyroid-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalThyroidDiseaseAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalThyroidDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate
					.getForObject(env.getUserUrl() + "rest-getTotalThyroidDiseaseAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalThyroidDiseaseAggrid ends");
		return patientDetails.getBody();
	}

	// Gender Wise No Of Patient Drill down

			@SuppressWarnings("unchecked")
			@GetMapping(value = { "dmdashboard-gender-patient-drilldown" })
			public @ResponseBody JsonResponse<Object> getGenderPatientDrilldown(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam("value1") String encodevalue1,
					HttpSession session) {

				logger.info("Method : getAgewiseHlthChkupDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue1.getBytes());

				String district = (new String(encodeByte1));
				String value = (new String(encodeByte2));
				String value1 = (new String(encodeByte3));

				JsonResponse<Object> resp = new JsonResponse<Object>();

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getGenderPatientDrilldown-dm?district=" + district + "&value=" + value+ "&value1=" + value1,
							JsonResponse.class);

				} catch (RestClientException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					logger.error("getGenderPatientDrilldown"+e.getMessage());
				}

				if (resp.getMessage() != null && resp.getMessage() != "") {
					resp.setCode(resp.getMessage());
					resp.setMessage("Unsuccess");
				} else {
					resp.setMessage("success");
				}
				logger.info("Method : getGenderPatientDrilldown ends");
				return resp;
			}

			// Gender Wise No Of Patient Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("dmdashboard-gender-patient-aggrid")
			public @ResponseBody List<CmDashboardModel> getGenderPatientAggrid(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
					@RequestParam("value2") String encodevalue2, HttpSession session) {

				logger.info("Method : getGenderPatientAggrid starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
				String district = (new String(encodeByte1));
				String value1 = (new String(encodeByte2));
				String value2 = (new String(encodeByte3));
				JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

				try {
					patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getGenderPatientAggrid-dm?district="
							+ district + "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
					logger.error("getGenderPatientAggrid"+e.getMessage());
				}

				logger.info("Method : getGenderPatientAggrid ends"+patientDetails);
				return patientDetails.getBody();
			}
	// Disease Male/Female Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-disease-male/female-drilldown" })
	public @ResponseBody JsonResponse<Object> getDiseaseMaleFemaleDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,
			@RequestParam("gender1") String encodegender1, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getDiseaseMaleFemaleDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodegender1.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		String gender1 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getDiseaseMaleFemaleDrilldown-dm?district="
					+ district + "&value=" + value + "&gender1=" + gender1+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
		logger.info("Method : getDiseaseMaleFemaleDrilldown ends" + resp);
		return resp;
	}
	// Disease Male/Female Ag grid

	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-disease-male/female-aggrid")
	public @ResponseBody List<CmDashboardModel> getDiseaseMaleFemaleAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getDiseaseMaleFemaleAggrid starts");

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		logger.info("value1" + value1);
		logger.info("value1" + value2);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getDiseaseMaleFemaleAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseMaleFemaleAggrid ends" + patientDetails.getBody());
		return patientDetails.getBody();
	}

	// Sugar Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-sugar-drilldown" })
	public @ResponseBody JsonResponse<Object> getSugarDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,
			@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getSugarDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
logger.info("value"+value);
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getSugarDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getSugarDrilldown ends");
		return resp;
	}

	// Sugar Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-sugar-aggrid")
	public @ResponseBody List<CmDashboardModel> getSugarAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getSugarAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());

		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getSugarAggrid-dm?district=" + district
					+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getSugarAggrid ends"+patientDetails.getBody());
		return patientDetails.getBody();
	}

	// Myeloma Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-myeloma-drilldown" })
	public @ResponseBody JsonResponse<Object> getMyelomaDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,
			@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getMyelomaDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		logger.info("value"+value);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getMyelomaDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,JsonResponse.class);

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
		logger.info("Method : getMyelomaDrilldown ends"+resp);
		return resp;
	}

	// Myeloma Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-myeloma-aggrid")
	public @ResponseBody List<CmDashboardModel> getMyelomaAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getMyelomaAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getMyelomaAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getMyelomaAggrid ends");
		return patientDetails.getBody();
	}

	// Total getTotalMalnutrition
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalMalnutrition" })
	public @ResponseBody JsonResponse<List<Object>> getTotalMalnutrition(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getTotalMalnutrition starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalMalnutrition-dm?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalMalnutrition ends");
		return res;

	}

	// Total getTotalDehydration
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-total-getTotalDehydration" })
	public @ResponseBody JsonResponse<List<Object>> getTotalDehydration(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {
		logger.info("Method : getTotalDehydration starts");
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		logger.info("Method : getTotalDehydration starts");
		String district = (new String(encodeByte1));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalDehydration-dms?district=" + district
					+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<Object> datalist = mapper.convertValue(res.getBody(), new TypeReference<List<Object>>() {
			});
			res.setBody(datalist);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getTotalDehydration ends" + res);
		return res;

	}

	// Malnutrition Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-malnutrition-drilldown" })
	public @ResponseBody JsonResponse<Object> getMalnutritionDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,
			@RequestParam String fromDate,@RequestParam String toDate,HttpSession session) {

		logger.info("Method : getMalnutritionDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getMalnutritionDrilldown-dm?district=" + district + "&value=" + value
					+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getMalnutritionDrilldown ends");
		return resp;
	}

	// getMalnutrition Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-malnutrition-aggrid")
	public @ResponseBody List<CmDashboardModel> getMalnutritionAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2	, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getMalnutritionAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getMalnutritionAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2	+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getMalnutritionAggrid ends");
		return patientDetails.getBody();
	}

	// Total Dehydration Disease Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-dehydration-drilldown" })
	public @ResponseBody JsonResponse<Object> getDehydrationDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue	, @RequestParam String fromDate,
			@RequestParam String toDate,
			HttpSession session) {

		logger.info("Method : getDehydrationDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getDehydrationDrilldown-dm?district=" + district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate,
					JsonResponse.class);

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
		logger.info("Method : getDehydrationDrilldown ends");
		return resp;
	}

	// getDehydration Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dmdashboard-dehydration-aggrid")
	public @ResponseBody List<CmDashboardModel> getDehydrationAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, @RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getDehydrationAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String district = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getDehydrationAggrid-dm?district="
					+ district + "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getDehydrationAggrid ends"+patientDetails.getBody());
		return patientDetails.getBody();
	}
// Gender Wise Sidenav
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dmdashboard-genderWise-sidenav" })
	public @ResponseBody JsonResponse<Object> getDiseaseGenderSidenav(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("diease") String encodediease,
			@RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getDistList starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
		String district = (new String(encodeByte1));
		String diease = (new String(encodeByte2));
		
		logger.info("diease"+diease);
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getDiseaseGenderSidenav?district=" + district + "&diease=" + diease 
					+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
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
		logger.info("Method : getDiseaseBodyAnalyser ends"+res);
		return res;

	}

	// Area Wise Sidenav
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-areaWise-sidenav" })
		public @ResponseBody JsonResponse<Object> getAreaWiseSidenav(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("diease") String encodediease,
				@RequestParam String fromDate,@RequestParam String toDate) {
			logger.info("Method : getAreaWiseSidenav starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
			String district = (new String(encodeByte1));
			String diease = (new String(encodeByte2));
			
			logger.info("diease"+diease);
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.getForObject(
						env.getUserUrl() + "rest-getAreaWiseSidenav?district=" + district + "&diease=" + diease 
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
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
			logger.info("Method : getAreaWiseSidenav ends"+res);
			return res;

		}
		// Age Wise Sidenav
	
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-ageWise-sidenavs" })
		public @ResponseBody JsonResponse<Object> getAgeWiseSidenav(Model model,
				@RequestParam("district") String encodedistrict , @RequestParam("diease") String encodediease,
				@RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getAgeWiseSidenav starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
			String district = (new String(encodeByte1));
			String diease = (new String(encodeByte2));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(
						env.getUserUrl() + "rest-getAgeWiseSidenav?district=" + district + "&diease=" + diease 
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
						JsonResponse.class);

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
			logger.info("Method : getAgeWiseSidenav ends"+resp);
			return resp;
		}
		// High Risk Data Sidenav
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-highriskdata-sidenav" })
		public @ResponseBody JsonResponse<Object> getHighRiskDataSidenav(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("diease") String encodediease,@RequestParam String fromDate,@RequestParam String toDate) {
			logger.info("Method : getHighRiskDataSidenav starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
			String district = (new String(encodeByte1));
			String diease = (new String(encodeByte2));
			
			logger.info("diease"+diease);
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.getForObject(
						env.getUserUrl() + "rest-getHighRiskDataSidenav?district=" + district + "&diease=" + diease+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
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
			logger.info("Method : getHighRiskDataSidenav ends"+res);
			return res;

		}
		
		// Gender Wise No Of Patient Drill down

		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-gender-patient-drilldown-sidenav" })
		public @ResponseBody JsonResponse<Object> getGenderPatientDrilldownsidenav(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,
				HttpSession session) {

			logger.info("Method : getAgewiseHlthChkupDrilldown starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

			String district = (new String(encodeByte1));
			String value = (new String(encodeByte2));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(
						env.getUserUrl() + "rest-getGenderPatientDrilldown-dm-sidenav?district=" + district + "&value=" + value,
						JsonResponse.class);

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
			logger.info("Method : getGenderPatientDrilldown ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-ageWise-patientno-agewisesidenav" })
		public @ResponseBody JsonResponse<Object> getAgeWiseSidenavs(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("diease") String encodediease,@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getAgePatientNo starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
			String district = (new String(encodeByte1));
			String diease = (new String(encodeByte2));
			logger.info("district"+district);
			logger.info("fromDate"+fromDate);
			logger.info("toDate"+toDate);
			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(
						env.getUserUrl() + "rest-getAgeWiseSidenav?district=" + district + "&diease=" + diease 
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
						JsonResponse.class);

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
			logger.info("Method : getAgeWiseSidenav ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-high-risk" })
		public @ResponseBody JsonResponse<Object> getHighRisk(Model model,
				@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getHighRisk starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			String district = (new String(encodeByte1));
			logger.info("district"+district);
			logger.info("fromDate"+fromDate);
			logger.info("toDate"+toDate);
			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(
						env.getUserUrl() + "rest-getHighRisks?district=" + district 
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate,
						JsonResponse.class);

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
			logger.info("Method : getHighRisk ends"+resp);
			return resp;
		}
		
		
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-all" })
		public @ResponseBody JsonResponse<Object> getCountTotalAll(Model model,
				@RequestParam("district") String encodedistrict,  HttpSession session) {

			logger.info("Method : getCountTotalAll starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountTotalAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getCountTotalAll ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-all-tested" })
		public @ResponseBody JsonResponse<Object> getCountTestAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getCountTestAll starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountTestAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getCountTestAll ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-normalall" })
		public @ResponseBody JsonResponse<Object> getnormalAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getnormalAll starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getnormalAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getnormalAll ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-BothScreeningAll" })
		public @ResponseBody JsonResponse<Object> getBothScreeningAll(Model model,
				@RequestParam("district") String encodedistrict,HttpSession session) {

			logger.info("Method : getBothScreeningAll starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getBothScreeningAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getBothScreeningAll ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-HighRiskAll" })
		public @ResponseBody JsonResponse<Object> getHighRiskAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getHighRiskAll starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHighRiskAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getHighRiskAll ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-TodayRegAll" })
		public @ResponseBody JsonResponse<Object> getTodayRegAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getTodayRegYear starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTodayRegAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getTodayRegYear ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-ScreeningAll" })
		public @ResponseBody JsonResponse<Object> getScreeningAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getCountScreeningYear starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getScreeningAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getCountScreeningYear ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-ChkupAll" })
		public @ResponseBody JsonResponse<Object> getCountChkupAll(Model model,
				@RequestParam("district") String encodedistrict, HttpSession session) {

			logger.info("Method : getCountChkupYear starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));
		
			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountChkupAll?district=" + district, JsonResponse.class);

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
			logger.info("Method : getCountChkupAll ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")

		@GetMapping(value = { "/dmdashboard-getMonthonchangeList" })
		public @ResponseBody JsonResponse<Object> getMonthLists(@RequestParam Integer yearId) {
			logger.info("Method : getMonthLists starts");
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.getForObject(env.getUserUrl() + "rest-getMonthLists?id=" + yearId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (res.getMessage() != null) {
				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getMonthLists ends"+res);
			return res;

		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-totalnormal")
		public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardTotalRegdNormal(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

			logger.info("Method : viewdmDashboardTotalRegdNormal starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardTotalRegdNormal?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<DashboardCountBoxModel>>() {
					});
			for(DashboardCountBoxModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardTotalRegdNormal ends");
			return patientDetail;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-bothscreeningchkup")
		public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardBothscrngchkup(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

			logger.info("Method : viewdmDashboardBothscreeningchkup starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardBothscrngchkup?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<DashboardCountBoxModel>>() {
					});
			for(DashboardCountBoxModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardBothscreeningchkup ends");
			return patientDetail;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-totalhighrisk")
		public @ResponseBody List<HighRiskDashboardModel> viewdmDashboardTotalRegdHighrisk(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

			logger.info("Method : viewdmDashboardTotalRegdHighrisk starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<HighRiskDashboardModel>> patientDetails = new JsonResponse<List<HighRiskDashboardModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardTotalRegdHighrisk?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<HighRiskDashboardModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<HighRiskDashboardModel>>() {
					});
			for(HighRiskDashboardModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardTotalRegdHighrisk ends");
			return patientDetail;
		}
	
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-todayregd")
		public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardTodayRegd(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate) {

			logger.info("Method : viewdmDashboardTodayRegd starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardTodayRegd?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<DashboardCountBoxModel>>() {
					});
			for(DashboardCountBoxModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardTodayRegd ends");
			return patientDetail;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-healthscreening")
		public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardHealthScreening(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

			logger.info("Method : viewdmDashboardHealthScreening starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardHealthScreening?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<DashboardCountBoxModel>>() {
					});
			for(DashboardCountBoxModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardHealthScreening ends");
			return patientDetail;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-view-regd-healthchkup")
		public @ResponseBody List<DashboardCountBoxModel> viewdmDashboardHealthCheckup(Model model, HttpSession session,
				@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
				, @RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {

			logger.info("Method : viewdmDashboardHealthCheckup starts"+typeId);
			logger.info("fromDate"+fromDate);
			logger.info("currentdatedate"+currentdatedate);

			JsonResponse<List<DashboardCountBoxModel>> patientDetails = new JsonResponse<List<DashboardCountBoxModel>>();

			try {

				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-viewdmDashboardHealthCheckup?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
						+"&currentdatedate="+currentdatedate + "&beforeDate=" + beforeDate+ "&afterDate=" + afterDate,
						JsonResponse.class);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("viewdmDashboardTotalRegd"+e.getMessage());
			}
			ObjectMapper mapper = new ObjectMapper();

			List<DashboardCountBoxModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
					new TypeReference<List<DashboardCountBoxModel>>() {
					});
			for(DashboardCountBoxModel m :patientDetail) {
				Base64.Encoder encoder = Base64.getEncoder();  
				String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
				String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
			
				m.setReport(url1);
			}
			logger.info("Method : viewdmDashboardHealthCheckup ends");
			return patientDetail;
		}
		
		
		//Total Health Checkup Status 
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-totalhealthcheckupstatus-highrisk" })
		public @ResponseBody JsonResponse<Object> getTotalHealthCheckupStatus(Model model,
				@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getTotalHealthCheckupStatus starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalHealthCheckupStatus?district=" + district + "&fromDate="
						+ fromDate + "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getTotalHealthCheckupStatus ends");
			return resp;
		}
		//	Bpo Drill down
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-totalhealthcheckupstatus-highrisk-drilldown" })
		public @ResponseBody JsonResponse<Object> getTotalHealthCheckupStatusDrilldown(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue, @RequestParam String fromDate,@RequestParam String toDate,
				HttpSession session) {

			logger.info("Method : getTotalHealthCheckupStatusDrilldown starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

			String district = (new String(encodeByte1));
			String value = (new String(encodeByte2));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalHealthCheckupStatusDrilldown-dm?district="
						+ district + "&value=" + value+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getTotalHealthCheckupStatusDrilldown ends");
			return resp;
		}
		
		//	Bpo Dashboard Ag grid
		@SuppressWarnings("unchecked")
		@GetMapping("dmdashboard-totalhealthcheckupstatus-highrisk-aggrid")
		public @ResponseBody List<CmDashboardModel> getTotalHealthCheckupStatusAggrid(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
				@RequestParam("value2") String encodevalue2	, @RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getTotalHealthCheckupStatusAggrid starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
			byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
			String district = (new String(encodeByte1));
			String value1 = (new String(encodeByte2));
			String value2 = (new String(encodeByte3));
			JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
			try {
				patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalHealthCheckupStatusAggrid?district="
						+ district + "&value1=" + value1 + "&value2=" + value2	+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : getTotalHealthCheckupStatusAggrid ends");
			return patientDetails.getBody();
		}
		
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-testDetails-after" })
		public @ResponseBody JsonResponse<Object> getCountTestDetailsAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCountTestDetailsAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountTestDetailsAfter?district=" + district
						+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCountTestDetailsAfter ends"+resp);
			return resp;
		}

	
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-tested-after" })
		public @ResponseBody JsonResponse<Object> getCounttestedAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCounttestedAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounttestedAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCounttestedAfter ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-normal-after" })
		public @ResponseBody JsonResponse<Object> getCountnormalAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCountnormalAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountnormalAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCountnormalAfter ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-bothscreeningchckup-after" })
		public @ResponseBody JsonResponse<Object> getCountbothscreeningchckupAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCountbothscreeningchckupAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountbothscreeningchckupAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCountbothscreeningchckupAfter ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-highrisk-after" })
		public @ResponseBody JsonResponse<Object> getCounthighriskAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCounthighriskAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounthighriskAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCounthighriskAfter ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-todayregd-after" })
		public @ResponseBody JsonResponse<Object> getCounttodayregdAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCounttodayregdAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCounttodayregdAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCounttodayregdAfter ends"+resp);
			return resp;
		}
		
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-screening-after" })
		public @ResponseBody JsonResponse<Object> getCountscreeningAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCountscreeningAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountscreeningAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCountscreeningAfter ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dmdashboard-count-chkup-after" })
		public @ResponseBody JsonResponse<Object> getCountchkupAfter(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam String fromDate
				, @RequestParam String toDate, HttpSession session) {

			logger.info("Method : getCountchkupAfter starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			
			String district = (new String(encodeByte1));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCountchkupAfter?district=" + district
						+ "&fromDate=" + fromDate+ "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getCountchkupAfter ends"+resp);
			return resp;
		}
}
