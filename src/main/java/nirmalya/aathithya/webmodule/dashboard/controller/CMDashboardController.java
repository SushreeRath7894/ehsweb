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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.user.controller.AccessController;
import nirmalya.aathithya.webmodule.user.model.CmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;

/**
 * @author Nirmalya Labs
 *
 */
@Controller
public class CMDashboardController {

	Logger logger = LoggerFactory.getLogger(AccessController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRolesAndModuleIdModel userModel;

	@GetMapping("/cmdashboard")
	public String cmDashboard(Model model, HttpSession session) {
		logger.info("Method : user starts");

		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			CmDashboardModel[] region = restTemplate.getForObject(env.getUserUrl() + "cmDashboardGetIdds?id=" + userId1,
					CmDashboardModel[].class);
			List<CmDashboardModel> cmDashboardGetIdd = Arrays.asList(region);
			model.addAttribute("cmDashboardGetIdd", cmDashboardGetIdd);
			model.addAttribute("logo", cmDashboardGetIdd.get(0).getLogo());
			model.addAttribute("cm", cmDashboardGetIdd.get(0).getImage());
			model.addAttribute("name", cmDashboardGetIdd.get(0).getName());
			model.addAttribute("cmName", cmDashboardGetIdd.get(0).getCmName());
			//System.out.println("cmDashboardGetIdd@@@@@@@" + cmDashboardGetIdd);
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Method : user ends");
		return "user/cm-dashboard";
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-genderWise-patientno" })
	public @ResponseBody JsonResponse<Object> getPatientNo(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "genderWise-patientnocm?state=" + state + "&date=" + date + "&type=" + type,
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
		//System.out.println("Genderrrrrrrrrrrrrrrrrrr"+resp);
		logger.info("Method : getPatientNo ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-areaWise-patientno" })
	public @ResponseBody JsonResponse<Object> getAreaPatientNo(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getAreaPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "areWise-patientnocm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getAreaPatientNo ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-ageWise-patientno" })
	public @ResponseBody JsonResponse<Object> getAgePatientNo(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getAgePatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "ageWise-patientnocm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getAgePatientNo ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-diseaseWise-patientno" })
	public @ResponseBody JsonResponse<Object> getDiseaseMaleFemalePatientNo(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getAgePatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "diseaseWise-patientnocm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getDiseasePatientNo ends");
		return resp;
	}

	// High Risk Data Location Wise

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-high-risk-data-location-wise" })
	public @ResponseBody JsonResponse<Object> getHighRiskLocationWise(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getHighRiskLocationWise starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHighRiskLocationWisecm?state=" + state
					+ "&date=" + date + "&type=" + type, JsonResponse.class);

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
		logger.info("Method : getHighRiskLocationWise ends");
		return resp;
	}

	// Total Health Checkup Status

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-health-checkup-status" })
	public @ResponseBody JsonResponse<Object> getTotalHealthCheckup(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getAreaPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-totalHealthCheckupcm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getAreaPatientNo ends");
		return resp;
	}

	// Total Health Checkup Status Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-healthchkup-status-drilldown" })
	public @ResponseBody JsonResponse<Object> getHlthChkStatusDrkdwn(Model model,
			@RequestParam("state") String encodestate, @RequestParam("value") String encodevalue,
			@RequestParam("gender1") String encodegender1, HttpSession session) {

		logger.info("Method : getHlthChkStatusDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodegender1.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		String gender1 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHlthChkStatusDrkdwn?state=" + state + "&value="
					+ value + "&gender1=" + gender1, JsonResponse.class);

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
		logger.info("Method : getHlthChkStatusDrkdwn ends");
		return resp;
	}

	// Total Health Checkup Status Disease Wise Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-healthchkup-diseasewise-drilldown" })
	public @ResponseBody JsonResponse<Object> getHlthChkStatusDiseasewisedrilldwn(Model model,
			@RequestParam("state") String encodestate, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHlthChkStatusDiseasewisedrilldwn?state="
					+ state + "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);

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
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn ends");
		return resp;
	}

	// Total Health Checkup Status Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-view-healthChkupStatusagGrid")
	public @ResponseBody List<CmDashboardModel> healthChkupStatusagGrid(Model model,
			@RequestParam("state") String encodestate, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : healthChkupStatusagGrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		//System.out.println(state + " " + value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-healthChkupStatusagGrid?state=" + state
					+ "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : healthChkupStatusagGrid ends");
		return patientDetails.getBody();
	}

	// Disese wise total patient no
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-dieaseWise-patientno" })
	public @ResponseBody JsonResponse<Object> getDiseaseWisePatientNo(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getDiseaseWisePatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "dieaseWise-patientnocm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getDiseaseWisePatientNo ends");
		return resp;
	}

	// treanding disease

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-top-treanding-disease" })
	public @ResponseBody JsonResponse<Object> getreandingDisease(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getreandingDisease starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "treanding-diseasecm?state=" + state + "&date=" + date + "&type=" + type,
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
	@GetMapping(value = { "cmdashboard-count-testDetails" })
	public @ResponseBody JsonResponse<Object> getCountTestDetails(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getCountTestDetails starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-countTestDetailscm?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getCountTestDetails ends");
		return resp;
	}

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "cmdashboard-areaWise-bodyanalyzer" })
	public @ResponseBody JsonResponse<Object> getDiseaseBodyAnalyser(Model model,
			@RequestParam("state") String encodestate, @RequestParam("diease") String encodediease) {
		logger.info("Method : getDistList starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodediease.getBytes());
		String state = (new String(encodeByte1));
		String diease = (new String(encodeByte2));
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "areWise-getDiseaseBodyAnalyser?state=" + state + "&diease=" + diease,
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

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-disease-lists" })
	public @ResponseBody JsonResponse<Object> dashboardDiseaseList(@RequestParam String state) {
		logger.info("Method : dashboardDiseaseList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
	//	JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-countTestDisease?state=" + state,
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
		logger.info("Method : dashboardDiseaseList ends");
		return res;

	}

	// Total Bp
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-bp-piechart" })
	public @ResponseBody JsonResponse<List<Object>> getTotalBp(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBp starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			// res = restTemplate.getForObject(env.getUserUrl() +
			// "rest-getTotalBpPie?state=" + state, JsonResponse.class);

			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBpPie?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalBp ends");
		return res;

	}

	// Total Bmi
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-bmi-piechart" })
	public @ResponseBody JsonResponse<List<Object>> getTotalBmi(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBp starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBmi?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalBmi ends");
		return res;

	}

	// Total getTotalThyroid
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalThyroid" })
	public @ResponseBody JsonResponse<List<Object>> getTotalThyroid(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBmi1 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalThyroid?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalThyroid ends");
		return res;

	}

	// Total getTotalLiverDisease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalLiverDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalLiverDisease(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalLiverDisease starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalLiverDisease?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalLiverDisease ends");
		return res;

	}

	// Total getTotalKidney
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalKidney" })
	public @ResponseBody JsonResponse<List<Object>> getTotalBmi3(Model model, @RequestParam("state") String encodestate,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalKidney starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalKidney?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalKidney ends");
		return res;

	}

	// Total getTotalHeartDisease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalHeartDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalHeartDisease(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBmi4 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalHeartDisease?state=" + state + "&date=" + date + "&type=" + type,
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
		
		//System.out.println("HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH"+res);
		logger.info("Method : getTotalHeartDisease ends");
		return res;

	}

	// Total getTotalCopronaryDisease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalCopronaryDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalCopronaryDisease(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalCopronaryDisease starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalCopronaryDisease?state=" + state + "&date="
					+ date + "&type=" + type, JsonResponse.class);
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
		logger.info("Method : getTotalCopronaryDisease ends");
		return res;

	}

	// Total getTotalCardioVascularDisease
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalCardioVascularDisease" })
	public @ResponseBody JsonResponse<List<Object>> getTotalCardioVascularDisease(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBmi6 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		// JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalCardioVascularDisease?state=" + state
					+ "&date=" + date + "&type=" + type, JsonResponse.class);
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
		//System.out.println("getTotalCardioVascularDisease" + res.getBody());
		logger.info("Method : getTotalCardioVascularDisease ends");
		return res;

	}

	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-view-regd")
	public @ResponseBody List<CmDashboardModel> viewcmDashboardTotalRegd(Model model, HttpSession session,
			@RequestParam String stateId, @RequestParam String typeId) {

		logger.info("Method : viewcmDashboardTotalRegd starts");

		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "cmDashboardViewRegd?stateId=" + stateId + "&typeId=" + typeId,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : viewcmDashboardTotalRegd ends");

		return patientDetails.getBody();
	}

	// Total getTotalSugar
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalSugar" })
	public @ResponseBody JsonResponse<List<Object>> getTotalSugar(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBmi1 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		// JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalSugar?state=" + state + "&date=" + date + "&type=" + type,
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
		//System.out.println("getTotalThyroid" + res.getBody());
		logger.info("Method : getTotalThyroid ends");
		return res;

	}

	// Total getTotalMyeloma
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total-getTotalMyeloma" })
	public @ResponseBody JsonResponse<List<Object>> getTotalMyeloma(Model model,
			@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
			@RequestParam("type") String encodetype, HttpSession session) {
		logger.info("Method : getTotalBmi1 starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String state = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
		// JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalMyeloma?state=" + state + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalThyroid ends");
		return res;

	}
	
//	Area Wise Total Health Checkup Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-areaWise-hlthchkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getAreaHlthChkDrkdwn(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getAreaHlthChkDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		////System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getAreaHlthChkDrkdwn?state=" + state + "&value=" + value,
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
		////System.out.println("getAreaHlthChkDrkdwn"+resp);
		logger.info("Method : getAreaHlthChkDrkdwn ends");
		return resp;
	}
	//	Area Wise Total Health Checkup Ag grid
	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-view-arawiseHealthChkupagGrid")
	public @ResponseBody List<CmDashboardModel> arawiseHealthChkupagGrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : arawiseHealthChkupagGrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		//String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-arawiseHealthChkupagGrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : arawiseHealthChkupagGrid ends");
		////System.out.println("arawiseHealthChkupagGrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	

	
	//Age Wise Total Health Check-Up Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-agewise-total-healthchkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getAgeWiseTotalHealthDrkdwn(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		////System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getAgeWiseTotalHealthDrkdwn?state=" + state + "&value=" + value,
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
		////System.out.println("getAgeWiseTotalHealthDrkdwn"+resp);
		logger.info("Method : getAgeWiseTotalHealthDrkdwn ends");
		return resp;
	}
	
//	Age Wise Total Health Check-Up Ag grid
	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-ageWise-health-aggrid")
	public @ResponseBody List<CmDashboardModel> getAgeWiseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getAgeWiseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getAgeWiseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getAgeWiseAggrid ends");
		//System.out.println("getAgeWiseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
//	Total Health Check-Up Ag grid
	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-view-ageWise-healthchkup-aggrid")
	public @ResponseBody List<CmDashboardModel> agewiseHealthchkupAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : agewiseHealthchkupAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-agewiseHealthchkupAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : agewiseHealthchkupAggrid ends");
		////System.out.println("agewiseHealthchkupAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	High Risk Data Location Wise Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-high-risk-data-location-wise-drilldown" })
	public @ResponseBody JsonResponse<Object> getHighRiskdataDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getHighRiskdataDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getHighRiskDataDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getHighRiskdataDrilldown"+resp);
		logger.info("Method : getHighRiskdataDrilldown ends");
		return resp;
	}
	
	//	High Risk Data Location Wise Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-high-risk-data-location-wise-aggrid")
	public @ResponseBody List<CmDashboardModel> getHighRiskAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getHighRiskAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getHighRiskAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getHighRiskAggrid ends");
		//System.out.println("arawiseHealthChkupagGrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}

	
//	Test Wise Health Check-Up Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-testwise-health-checkup-drilldown" })
	public @ResponseBody JsonResponse<Object> getTestWiseHealthChkupDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTestWiseHealthChkupDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTestWiseHealthChkupDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTestWiseHealthChkupDrilldown"+resp);
		logger.info("Method : getTestWiseHealthChkupDrilldown ends");
		return resp;
	}
	
	//	Test Wise Health Check-Up Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-testwise-health-checkup-aggrid")
	public @ResponseBody List<CmDashboardModel> getTestWiseHealthChkupAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTestWiseHealthChkupAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTestWiseHealthChkupAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTestWiseHealthChkupAggrid ends");
		//System.out.println("getTestWiseHealthChkupAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}

	
//Top Trending Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-top-trending-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTopTrendingDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTopTrendingDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTopTrendingDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTopTrendingDiseaseDrilldown"+resp);
		logger.info("Method : getTopTrendingDiseaseDrilldown ends");
		return resp;
	}
	
	//	Top Trending Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-top-trending-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTopTrendingAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTopTrendingAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTopTrendingAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTopTrendingAggrid ends");
		//System.out.println("getTopTrendingAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	Total BP Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_bp_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalBpDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalBpDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBpDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalBpDrilldown"+resp);
		logger.info("Method : getTotalBpDrilldown ends");
		return resp;
	}
	
	//	Total BP Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-bp-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalBpAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalBpAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBpAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalBpAggrid ends");
		//System.out.println("getTotalBpAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	Total BMI Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_bmi_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalBmiDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalBmiDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBmiDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalBmiDrilldown"+resp);
		logger.info("Method : getTotalBmiDrilldown ends");
		return resp;
	}
	
	//	Total BMI Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-bmi-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalBmiAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalBmiAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalBmiAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalBmiAggrid ends");
		//System.out.println("getTotalBmiAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	Total Cardiovascular Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_cardiovascular_-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalCardioVascularDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalCardioVascularDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCardioVascularDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalCardioVascularDrilldown"+resp);
		logger.info("Method : getTotalCardioVascularDrilldown ends");
		return resp;
	}
	
	//	Total Cardiovascular Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total_cardiovascular-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalCardioVascularAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalCardioVascularAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCardioVascularAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalCardioVascularAggrid ends");
		//System.out.println("getTotalCardioVascularAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	Total Coronary Heart Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_coronary-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalCoronaryDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCoronaryDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalCoronaryDiseaseDrilldown"+resp);
		logger.info("Method : getTotalCoronaryDiseaseDrilldown ends");
		return resp;
	}
	
	//	Total Coronary Heart Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-coronary-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalCoronaryDiseaseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalCoronaryDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			//userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCoronaryDiseaseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalCoronaryDiseaseAggrid ends");
		//System.out.println("getTotalCoronaryDiseaseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
//	Total Heart Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_heart-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalHeartDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalHeartDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalHeartDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalHeartDiseaseDrilldown"+resp);
		logger.info("Method : getTotalHeartDiseaseDrilldown ends");
		return resp;
	}
	
	//	Total Heart Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-heart-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalHeartDiseaseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalHeartDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalHeartDiseaseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalHeartDiseaseAggrid ends");
		//System.out.println("getTotalHeartDiseaseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	
	
//Total Kidney Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_kidney-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalKidneyDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalKidneyDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalKidneyDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalKidneyDiseaseDrilldown"+resp);
		logger.info("Method : getTotalKidneyDiseaseDrilldown ends");
		return resp;
	}
	
	//	Total Kidney Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-kidney-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalHKidneyDiseaseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalHKidneyDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalHKidneyDiseaseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalHKidneyDiseaseAggrid ends");
		//System.out.println("getTotalHKidneyDiseaseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	
	//	Total Liver Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_liver-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalLiverDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalLiverDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalLiverDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalLiverDiseaseDrilldown"+resp);
		logger.info("Method : getTotalLiverDiseaseDrilldown ends");
		return resp;
	}
	
	//	Total Liver Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-liver-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalLiverDiseaseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalLiverDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalLiverDiseaseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalLiverDiseaseAggrid ends");
		//System.out.println("getTotalLiverDiseaseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	
//Total Thyroid  Disease Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-total_thyroid-disease-drilldown" })
	public @ResponseBody JsonResponse<Object> getTotalThyroidDiseaseDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getTotalThyroidDiseaseDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalThyroidDiseaseDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getTotalThyroidDiseaseDrilldown"+resp);
		logger.info("Method : getTotalThyroidDiseaseDrilldown ends");
		return resp;
	}
	
	//	Total Thyroid Disease Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-total-thyroid-disease-aggrid")
	public @ResponseBody List<CmDashboardModel> getTotalThyroidDiseaseAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getTotalThyroidDiseaseAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalThyroidDiseaseAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getTotalThyroidDiseaseAggrid ends");
		//System.out.println("getTotalThyroidDiseaseAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//	Gender Wise No Of Patient Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-gender-patient-drilldown" })
	public @ResponseBody JsonResponse<Object> getGenderPatientDrilldown(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value") String encodevalue, HttpSession session) {

		logger.info("Method : getAgewiseHlthChkupDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		//System.out.println(state+" "+value);

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getGenderPatientDrilldown?state=" + state + "&value=" + value,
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
		//System.out.println("getGenderPatientDrilldown"+resp);
		logger.info("Method : getGenderPatientDrilldown ends");
		return resp;
	}
	
	//	Gender Wise No Of Patient Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-gender-patient-aggrid")
	public @ResponseBody List<CmDashboardModel> getGenderPatientAggrid(Model model, @RequestParam("state") String encodestate,
			@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
		
		logger.info("Method : getGenderPatientAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		////System.out.println(state+" "+value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
	//	String userId = "";
		try {
		//	userId = (String) session.getAttribute("USER_ID");
			patientDetails = restTemplate.getForObject(
					env.getUserUrl() + "rest-getGenderPatientAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getGenderPatientAggrid ends");
		//System.out.println("getGenderPatientAggrid"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//Disease Male/Female Drill down
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "cmdashboard-disease-male/female-drilldown" })
	public @ResponseBody JsonResponse<Object> getDiseaseMaleFemaleDrilldown(Model model,
			@RequestParam("state") String encodestate, @RequestParam("value") String encodevalue,
			@RequestParam("gender1") String encodegender1, HttpSession session) {

		logger.info("Method : getDiseaseMaleFemaleDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodegender1.getBytes());

		String state = (new String(encodeByte1));
		String value = (new String(encodeByte2));
		String gender1 = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getDiseaseMaleFemaleDrilldown?state=" + state + "&value="
					+ value + "&gender1=" + gender1, JsonResponse.class);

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
		//System.out.println("Disease"+resp);
		logger.info("Method : getDiseaseMaleFemaleDrilldown ends");
		return resp;
	}
	//	Disease Male/Female Ag grid

	@SuppressWarnings("unchecked")
	@GetMapping("cmdashboard-disease-male/female-aggrid")
	public @ResponseBody List<CmDashboardModel> getDiseaseMaleFemaleAggrid(Model model,
			@RequestParam("state") String encodestate, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2, HttpSession session) {

		logger.info("Method : getDiseaseMaleFemaleAggrid starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
		String state = (new String(encodeByte1));
		String value1 = (new String(encodeByte2));
		String value2 = (new String(encodeByte3));
		//System.out.println(state + " " + value1);
		JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
		try {
			patientDetails = restTemplate.getForObject(env.getUserUrl() + "rest-getDiseaseMaleFemaleAggrid?state=" + state
					+ "&value1=" + value1 + "&value2=" + value2, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseMaleFemaleAggrid ends");
		return patientDetails.getBody();
	}
	
	//Sugar Drill down
	
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "cmdashboard-sugar-drilldown" })
		public @ResponseBody JsonResponse<Object> getSugarDrilldown(Model model, @RequestParam("state") String encodestate,
				@RequestParam("value") String encodevalue, HttpSession session) {

			logger.info("Method : getSugarDrilldown starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

			String state = (new String(encodeByte1));
			String value = (new String(encodeByte2));

			JsonResponse<Object> resp = new JsonResponse<Object>();
			
			//System.out.println(state+" "+value);

			try {
				resp = restTemplate.getForObject(
						env.getUserUrl() + "rest-getSugarDrilldown?state=" + state + "&value=" + value,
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
			//System.out.println("getSugarDrilldown"+resp);
			logger.info("Method : getSugarDrilldown ends");
			return resp;
		}
		
		//	Sugar Ag grid
		@SuppressWarnings("unchecked")
		@GetMapping("cmdashboard-sugar-aggrid")
		public @ResponseBody List<CmDashboardModel> getSugarAggrid(Model model, @RequestParam("state") String encodestate,
				@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
			
			logger.info("Method : getSugarAggrid starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
			byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
			String state = (new String(encodeByte1));
			String value1 = (new String(encodeByte2));
			String value2 = (new String(encodeByte3));
			////System.out.println(state+" "+value1);
			JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
			//String userId = "";
			try {
				//userId = (String) session.getAttribute("USER_ID");
				patientDetails = restTemplate.getForObject(
						env.getUserUrl() + "rest-getSugarAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
						JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : getSugarAggrid ends");
			//System.out.println("getSugarAggrid"+patientDetails.getBody());
			return patientDetails.getBody();
		}
		
		//Myeloma Drill down
		
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "cmdashboard-myeloma-drilldown" })
			public @ResponseBody JsonResponse<Object> getMyelomaDrilldown(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value") String encodevalue, HttpSession session) {

				logger.info("Method : getMyelomaDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

				String state = (new String(encodeByte1));
				String value = (new String(encodeByte2));

				JsonResponse<Object> resp = new JsonResponse<Object>();
				
				//System.out.println(state+" "+value);

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getMyelomaDrilldown?state=" + state + "&value=" + value,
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
				//System.out.println("getMyelomaDrilldown"+resp);
				logger.info("Method : getMyelomaDrilldown ends");
				return resp;
			}
			
			//	Myeloma Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("cmdashboard-myeloma-aggrid")
			public @ResponseBody List<CmDashboardModel> getMyelomaAggrid(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
				
				logger.info("Method : getMyelomaAggrid starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
				String state = (new String(encodeByte1));
				String value1 = (new String(encodeByte2));
				String value2 = (new String(encodeByte3));
				////System.out.println(state+" "+value1);
				JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
				//String userId = "";
				try {
				//	userId = (String) session.getAttribute("USER_ID");
					patientDetails = restTemplate.getForObject(
							env.getUserUrl() + "rest-getMyelomaAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
							JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				logger.info("Method : getMyelomaAggrid ends");
				//System.out.println("getMyelomaAggrid"+patientDetails.getBody());
				return patientDetails.getBody();
			}
			
			// Total getTotalMalnutrition
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "cmdashboard-total-getTotalMalnutrition" })
			public @ResponseBody JsonResponse<List<Object>> getTotalMalnutrition(Model model,
					@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
					@RequestParam("type") String encodetype, HttpSession session) {
				logger.info("Method : getTotalMalnutrition starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

				String state = (new String(encodeByte1));
				String date = (new String(encodeByte2));
				String type = (new String(encodeByte3));
				JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
				// JsonResponse<Object> resp = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(
							env.getUserUrl() + "rest-getTotalMalnutrition?state=" + state + "&date=" + date + "&type=" + type,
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
				//System.out.println("getTotalMalnutrition" + res.getBody());
				logger.info("Method : getTotalMalnutrition ends");
				return res;

			}

			// Total getTotalDehydration
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "cmdashboard-total-getTotalDehydration" })
			public @ResponseBody JsonResponse<List<Object>> getTotalDehydration(Model model,
					@RequestParam("state") String encodestate, @RequestParam("date") String encodedate,
					@RequestParam("type") String encodetype, HttpSession session) {
				logger.info("Method : getTotalDehydration starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

				String state = (new String(encodeByte1));
				String date = (new String(encodeByte2));
				String type = (new String(encodeByte3));
				JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
				// JsonResponse<Object> resp = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(
							env.getUserUrl() + "rest-getTotalDehydration?state=" + state + "&date=" + date + "&type=" + type,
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
				logger.info("Method : getTotalDehydration ends");
				return res;

			}
			
			// Malnutrition Disease Drill down
			
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "cmdashboard-malnutrition-drilldown" })
			public @ResponseBody JsonResponse<Object> getMalnutritionDrilldown(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value") String encodevalue, HttpSession session) {

				logger.info("Method : getMalnutritionDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

				String state = (new String(encodeByte1));
				String value = (new String(encodeByte2));

				JsonResponse<Object> resp = new JsonResponse<Object>();
				
				//System.out.println(state+" "+value);

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getMalnutritionDrilldown?state=" + state + "&value=" + value,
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
				//System.out.println("getMalnutritionDrilldown"+resp);
				logger.info("Method : getMalnutritionDrilldown ends");
				return resp;
			}
			
			//	getMalnutrition Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("cmdashboard-malnutrition-aggrid")
			public @ResponseBody List<CmDashboardModel> getMalnutritionAggrid(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
				
				logger.info("Method : getMalnutritionAggrid starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
				String state = (new String(encodeByte1));
				String value1 = (new String(encodeByte2));
				String value2 = (new String(encodeByte3));
				////System.out.println(state+" "+value1);
				JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
			//	String userId = "";
				try {
				//	userId = (String) session.getAttribute("USER_ID");
					patientDetails = restTemplate.getForObject(
							env.getUserUrl() + "rest-getMalnutritionAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
							JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				logger.info("Method : getMalnutritionAggrid ends");
				//System.out.println("getMalnutritionAggrid"+patientDetails.getBody());
				return patientDetails.getBody();
			}
			
			
			//Total Dehydration Disease Drill down
			
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "cmdashboard-dehydration-drilldown" })
			public @ResponseBody JsonResponse<Object> getDehydrationDrilldown(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value") String encodevalue, HttpSession session) {

				logger.info("Method : getDehydrationDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

				String state = (new String(encodeByte1));
				String value = (new String(encodeByte2));

				JsonResponse<Object> resp = new JsonResponse<Object>();
				
				//System.out.println(state+" "+value);

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getDehydrationDrilldown?state=" + state + "&value=" + value,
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
				//System.out.println("getDehydrationDrilldown"+resp);
				logger.info("Method : getDehydrationDrilldown ends");
				return resp;
			}
			
			//	getDehydration  Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("cmdashboard-dehydration-aggrid")
			public @ResponseBody List<CmDashboardModel> getDehydrationAggrid(Model model, @RequestParam("state") String encodestate,
					@RequestParam("value1") String encodevalue1,@RequestParam("value2") String encodevalue2, HttpSession session) {
				
				logger.info("Method : getDehydrationAggrid starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodestate.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
				byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
				String state = (new String(encodeByte1));
				String value1 = (new String(encodeByte2));
				String value2 = (new String(encodeByte3));
				////System.out.println(state+" "+value1);
				JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
				try {
				//	userId = (String) session.getAttribute("USER_ID");
					patientDetails = restTemplate.getForObject(
							env.getUserUrl() + "rest-getDehydrationAggrid?state=" + state + "&value1=" + value1 + "&value2=" + value2,
							JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				logger.info("Method : getDehydrationAggrid ends");
				//System.out.println("getSugarAggrid"+patientDetails.getBody());
				return patientDetails.getBody();
			}
			
}
