package nirmalya.aathithya.webmodule.pm.controller;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpSession;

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

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.user.model.CmDashboardModel;

@Controller
@RequestMapping(value = "pm/")
public class PmDashboardController {
	Logger logger = LoggerFactory.getLogger(PmDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	
	@GetMapping("/pm-dashboard")
	public String pmDashboardView(Model model, HttpSession session) {

		logger.info("Method : pmDashboardView starts");
		
		String userId1 = (String) session.getAttribute("USER_ID");
		System.out.println("pMDashboardModel@@@@@@@" + userId1);
		try {
			DropDownModel[] region = restTemplate.getForObject(env.getPmUrl() + "rest-pmDashboardgetId?id=" + userId1,
					DropDownModel[].class);
			List<DropDownModel> pMDashboardModel = Arrays.asList(region);
			model.addAttribute("pMDashboardModel", pMDashboardModel);
			System.out.println("pMDashboardModel@@@@@@@" + pMDashboardModel);
			model.addAttribute("name", pMDashboardModel.get(0).getName());
			model.addAttribute("code", pMDashboardModel.get(0).getCode());
			model.addAttribute("image", pMDashboardModel.get(0).getImage());
			model.addAttribute("language", pMDashboardModel.get(0).getLanguage());
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		logger.info("Method : pmDashboardView ends");
		return "pm/countryMaster";

	}
	//Count test details
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/pm-dashboard-count" })
	public @ResponseBody JsonResponse<Object> getCountCountryDashboard(Model model, @RequestParam("country") String encodecountry,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getCountCountryDashboard starts");
	
		byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String country = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));
		logger.info("country"+country);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			resp = restTemplate.getForObject(env.getPmUrl() + "rest-getCountCountryDashboards?country=" + country + "&date=" + date + "&type=" + type,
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
		
		logger.info("Method : getCountCountryDashboard ends"+resp);
		return resp;
	}
	
	//Total Medical Emergencies
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/pm-dashboard-medical-emergencies" })
	public @ResponseBody JsonResponse<Object> getTotalMedicalEmergency(Model model, @RequestParam("country") String encodecountry,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getTotalMedicalEmergency starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String country = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		System.out.println(country+" "+date+" "+type);

		try {
			resp = restTemplate.getForObject(env.getPmUrl() + "rest-getTotalMedicalEmergencys?country=" + country + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalMedicalEmergency ends"+resp);
		return resp;
	}
	//Total Accidental Cases
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "pm-dashboard-total-accidental-case" })
	public @ResponseBody JsonResponse<Object> getTotalAccidentalCase(Model model, @RequestParam("country") String encodecountry,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getTotalAccidentalCase starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String country = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		System.out.println(country+" "+date+" "+type);

		try {
			resp = restTemplate.getForObject(env.getPmUrl() + "rest-getTotalAccidentalCase?country=" + country + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalAccidentalCase ends"+resp);
		return resp;
	}
	
	//Total Ambulance Called
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "pm-dashboard-total-ambulance-called" })
	public @ResponseBody JsonResponse<Object> getTotalAmbulanceCalled(Model model, @RequestParam("country") String encodecountry,
			@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

		logger.info("Method : getTotalAmbulanceCalled starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

		String country = (new String(encodeByte1));
		String date = (new String(encodeByte2));
		String type = (new String(encodeByte3));

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		System.out.println(country+" "+date+" "+type);

		try {
			resp = restTemplate.getForObject(env.getPmUrl() + "rest-getTotalAmbulanceCalleds?country=" + country + "&date=" + date + "&type=" + type,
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
		logger.info("Method : getTotalAmbulanceCalled ends"+resp);
		return resp;
	}
	
	//Total Organ Donated
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "/pm-dashboard-total-organ-donated" })
		public @ResponseBody JsonResponse<Object> getTotalOrganDonated(Model model, @RequestParam("country") String encodecountry,
				@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

			logger.info("Method : getTotalOrganDonated starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
			byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

			String country = (new String(encodeByte1));
			String date = (new String(encodeByte2));
			String type = (new String(encodeByte3));

			JsonResponse<Object> resp = new JsonResponse<Object>();
			
			System.out.println(country+" "+date+" "+type);

			try {
				resp = restTemplate.getForObject(env.getPmUrl() + "rest-getTotalOrganDonateds?country=" + country + "&date=" + date + "&type=" + type,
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
			logger.info("Method : getTotalOrganDonated ends"+resp);
			return resp;
		}
		
		//Total Life Saved
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "/pm-dashboard-total-life-saved" })
		public @ResponseBody JsonResponse<Object> getTotalLifeSaved(Model model, @RequestParam("country") String encodecountry,
				@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

			logger.info("Method : getTotalLifeSaved starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
			byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

			String country = (new String(encodeByte1));
			String date = (new String(encodeByte2));
			String type = (new String(encodeByte3));

			JsonResponse<Object> resp = new JsonResponse<Object>();
			
			System.out.println(country+" "+date+" "+type);

			try {
				resp = restTemplate.getForObject(env.getPmUrl() + "rest-getTotalLifeSaveds?country=" + country + "&date=" + date + "&type=" + type,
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
			logger.info("Method : getTotalLifeSaved ends"+resp);
			return resp;
		}
		
		//Total Blood Donated
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "/pm-dashboard-total-blood-donated" })
		public @ResponseBody JsonResponse<Object> getTotalBloodDonated(Model model, @RequestParam("country") String encodecountry,
				@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

			logger.info("Method : getTotalBloodDonated starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
			byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

			String country = (new String(encodeByte1));
			String date = (new String(encodeByte2));
			String type = (new String(encodeByte3));

			JsonResponse<Object> resp = new JsonResponse<Object>();
			
			System.out.println(country+" "+date+" "+type);

			try {
				resp = restTemplate.getForObject(
						env.getPmUrl() + "rest-getTotalBloodDonateds?country=" + country + "&date=" + date + "&type=" + type,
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
			logger.info("Method : getTotalBloodDonated ends"+resp);
			return resp;
		}
		
		//Total Deliveries
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-deliveries" })
				public @ResponseBody JsonResponse<Object> getTotalDeliveries(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalDeliveries starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDeliveries?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalDeliveries ends"+resp);
					return resp;
				}
				
				//Total Discharge
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-discharge" })
				public @ResponseBody JsonResponse<Object> getTotalDischarge(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalDischarge starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDischarge?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalDischarge ends"+resp);
					return resp;
				}
				
				//Total Deaths
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-death" })
				public @ResponseBody JsonResponse<Object> getTotalDeath(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalDeath starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDeath?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalDeath ends"+resp);
					return resp;
				}
				
				//Total Admissions
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-admission" })
				public @ResponseBody JsonResponse<Object> getTotalAdmission(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalAdmission starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAdmission?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalAdmission ends"+resp);
					return resp;
				}
				
				//Total Health Card Distributed
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-health-card-distributed" })
				public @ResponseBody JsonResponse<Object> getTotalHealthCardDistributed(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalBloodDonated starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalHealthCardDistributed?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalHealthCardDistributed ends"+resp);
					return resp;
				}
				
				//Total Wrist Band Distributed
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-total-wrist-band-distributed" })
				public @ResponseBody JsonResponse<Object> getTotalWristDistributed(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalWristDistributed starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalWristDistributed?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalWristDistributed ends"+resp);
					return resp;
				}
				
				//Patient by Gender
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-patient-by-gender" })
				public @ResponseBody JsonResponse<Object> getTotalPatientByGender(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalPatientByGender starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientByGender?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalPatientByGender ends"+resp);
					return resp;
				}
				
				//Patient by Hospital
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-patient-by-hospital" })
				public @ResponseBody JsonResponse<Object> getTotalPatientHospital(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalBloodDonated starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientHospital?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalPatientHospital ends"+resp);
					return resp;
				}
				
				//Patient by Division
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-patient-by-division" })
				public @ResponseBody JsonResponse<Object> getTotalPatientDivision(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalPatientDivision starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientDivision?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalPatientDivision ends"+resp);
					return resp;
				}
				
				//Patient by Bucket
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-patient-by-bucket" })
				public @ResponseBody JsonResponse<Object> getTotalPatientBucket(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalPatientBucket starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientBucket?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalPatientBucket ends"+resp);
					return resp;
				}
				
				//Avg waiting time by Division
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "/pm-dashboard-avg-waiting-time-division" })
				public @ResponseBody JsonResponse<Object> getTotalAvgWaitDivision(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("date") String encodedate, @RequestParam("type") String encodetype, HttpSession session) {

					logger.info("Method : getTotalAvgWaitDivision starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodedate.getBytes());
					byte[] encodeByte3 = Base64.getDecoder().decode(encodetype.getBytes());

					String country = (new String(encodeByte1));
					String date = (new String(encodeByte2));
					String type = (new String(encodeByte3));

					JsonResponse<Object> resp = new JsonResponse<Object>();
					
					System.out.println(country+" "+date+" "+type);

					try {
						resp = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAvgWaitDivision?country=" + country + "&date=" + date + "&type=" + type,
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
					logger.info("Method : getTotalAvgWaitDivision ends"+resp);
					return resp;
				}
				//Total Medical Emergencies
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-medical-emergencies-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalMedicalEmergency(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalMedicalEmergency starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalMedicalEmergency-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalMedicalEmergency ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Accidental Cases
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-accidental-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalAccidental(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalAccidental starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAccidental-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalAccidental ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Ambulance Called
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-ambulance-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalAmbulance(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalAmbulance starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAmbulance-aggrids?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalAmbulance ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Organ Donated
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-organ-donated-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalOrgan(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalInsuranceProvider starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalOrgan-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalOrgan ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Life Saved
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-life-saved-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalLifeSave(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalInsuranceProvider starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalLifeSave-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalLifeSave ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Blood Donated
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-blooddonated-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalBloodDonate(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalBloodDonate starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalBloodDonate-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalBloodDonate ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Deliveries
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-deliveries-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalDeliveries(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalDeliveries starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDeliveries-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalDeliveries ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Discharge
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-discharge-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalDischarge(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalDischarge starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDischarge-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalDischarge ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Admissions
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-admission-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalAdmission(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalAdmission starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAdmission-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalAdmission ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Deaths
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-total-death-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalDeath(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalDeath starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalDeath-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalDeath ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Health Card Distributed
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-health-card-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalHealthCard(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalHealthCard starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalHealthCard-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalHealthCard ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Total Wrist Band Distributed
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-wrist-band-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalWristBand(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalInsuranceProvider starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalWristBand-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalWristBand ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Patient by Gender
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-by-gender-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalPatientGender(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalPatientGender starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientGender-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalPatientGender ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Patient by Hospital
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-by-hospital-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalPhospitalAgrid(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalPhospitalAgrid starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPhospital-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalPhospitalAgrid ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Patient by Division
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-by-division-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalPatientDivision(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalInsuranceProvider starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientDivision-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalPatientDivision ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Patient by Bucket
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-patient-by-bucket-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalPatientBucket(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalPatientBucket starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalPatientBucket-aggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalPatientBucket ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				
				//Avg waiting time by Division
				@SuppressWarnings("unchecked")
				@GetMapping("pm-dashboard-avg-waiting-aggrid")
				public @ResponseBody List<CmDashboardModel> getTotalAvgWaitingAggrid(Model model, @RequestParam("country") String encodecountry,
						@RequestParam("value") String encodevalue1, HttpSession session) {
					
					logger.info("Method : getTotalAvgWaitingAggrid starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodecountry.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
					String country = (new String(encodeByte1));
					String value = (new String(encodeByte2));
					JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
					String userId = "";
					try {
						userId = (String) session.getAttribute("USER_ID");
						patientDetails = restTemplate.getForObject(
								env.getPmUrl() + "rest-getTotalAvgWaitingAggrid?country=" + country + "&value=" + value,
								JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getTotalAvgWaitingAggrid ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
}
