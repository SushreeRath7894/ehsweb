package nirmalya.aathithya.webmodule.user.controller;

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
import nirmalya.aathithya.webmodule.dashboard.controller.DMDashboardController;
import nirmalya.aathithya.webmodule.user.model.CmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.DmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;

@Controller
public class DmDashboardTestWiseController {
	Logger logger = LoggerFactory.getLogger(DmDashboardTestWiseController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRolesAndModuleIdModel userModel;

	@GetMapping("/dm-dashboard-testwise")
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
		
		try {
			DropDownModel[] year = restTemplate.getForObject(env.getUserUrl() + "get-year-list",
					DropDownModel[].class);
			List<DropDownModel> yearList = Arrays.asList(year);
			model.addAttribute("yearList", yearList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : user ends");
		return "user/dm-dashboard-testwise";
	}
	// Total Createnine
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dm-dashboard-testwise-creatinine" })
	public @ResponseBody JsonResponse<Object> getTotalCreatenine(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getAreaPatientNo starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalCreatenine?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
		logger.info("Method : getTotalCreatenine ends"+resp);
		return resp;
	}

	// Total Createnine Drill down

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dm-dashboard-testwise-creatinine-drilldown" })
	public @ResponseBody JsonResponse<Object> getCreatenineDrilldown(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue
			,@RequestParam String fromDate,@RequestParam String toDate,HttpSession session) {

		logger.info("Method : getCreatenineDrilldown starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

		String district = (new String(encodeByte1));
		String value = (new String(encodeByte2));

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCreatenineDrilldown-dm?district="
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
		logger.info("Method : getCreatenineDrilldown ends");
		return resp;
	}

// Total Createnine Ag grid
	@SuppressWarnings("unchecked")
	@GetMapping("dm-dashboard-testwise-creatinine-aggrid")
	public @ResponseBody List<CmDashboardModel> getCreatenineAggrid(Model model,
			@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
			@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getCreatenineAggrid starts");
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
					.getForObject(env.getUserUrl() + "rest-getCreatenineAggrid-dm?district=" + district
							+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getCreatenineAggrid ends"+patientDetails.getBody());
		return patientDetails.getBody();
	}
	
	//Total Urea
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "dm-dashboard-testwise-urea" })
	public @ResponseBody JsonResponse<Object> getTotalUrea(Model model,
			@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method : getTotalUrea starts"+fromDate);
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-getTotalUrea?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
		logger.info("Method : getTotalUrea ends"+resp);
		return resp;
	}
	
	
	// Total Urea Drill down

		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dm-dashboard-testwise-urea-drilldown" })
		public @ResponseBody JsonResponse<Object> getUreaDrilldown(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
				@RequestParam String toDate,HttpSession session) {

			logger.info("Method : getCreatenineDrilldown starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

			String district = (new String(encodeByte1));
			String value = (new String(encodeByte2));

			JsonResponse<Object> resp = new JsonResponse<Object>();

			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getUreaDrilldown-dm?district="
						+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
			logger.info("Method : getUreaDrilldown ends");
			return resp;
		}

	// Total Urea Ag grid
		@SuppressWarnings("unchecked")
		@GetMapping("dm-dashboard-testwise-urea-aggrid")
		public @ResponseBody List<CmDashboardModel> getTotalUreaAggrid(Model model,
				@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
				@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getTotalUreaAggrid starts");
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
						.getForObject(env.getUserUrl() + "rest-getTotalUreaAggrid-dm?district=" + district
								+ "&value1=" + value1 + "&value2=" + value2
								 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : getTotalUreaAggrid ends"+patientDetails.getBody());
			return patientDetails.getBody();
		}
		// Total get Uric acid
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "dm-dashboard-testwise-uricacid" })
		public @ResponseBody JsonResponse<List<Object>> getTotalUricAcid(Model model,
				@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method : getTotalUricAcid starts");
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

			String district = (new String(encodeByte1));
			JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
			try {
				res = restTemplate.getForObject(
						env.getUserUrl() + "rest-getTotalUricAcid?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
			logger.info("Method : getTotalUricAcid ends"+res);
			return res;

		}	
		

		// Total Uricacid Drill down

			@SuppressWarnings("unchecked")
			@GetMapping(value = { "dm-dashboard-testwise-uricacid-drilldown" })
			public @ResponseBody JsonResponse<Object> getUricacidDrilldown(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
					@RequestParam String toDate,HttpSession session) {

				logger.info("Method : getUricacidDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

				String district = (new String(encodeByte1));
				String value = (new String(encodeByte2));

				JsonResponse<Object> resp = new JsonResponse<Object>();
logger.info("fromDate"+fromDate);
logger.info("toDate"+toDate);
				try {
					resp = restTemplate.getForObject(env.getUserUrl() + "rest-getUricacidDrilldown-dm?district="
							+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
				logger.info("Method : getUricacidDrilldown ends");
				return resp;
			}

		// Total Urea Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("dm-dashboard-testwise-uricacid-aggrid")
			public @ResponseBody List<CmDashboardModel> getUricacidAggrid(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
					@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
					@RequestParam String toDate, HttpSession session) {

				logger.info("Method : getUricacidAggrid starts");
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
							.getForObject(env.getUserUrl() + "rest-getUricacidAggrid-dm?district=" + district
									+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				logger.info("Method : getUricacidAggrid ends"+patientDetails.getBody());
				return patientDetails.getBody();
			}
			
			
			
			// Total Bun
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "dm-dashboard-testwise-bun" })
			public @ResponseBody JsonResponse<Object> getTotalBun(Model model,
					@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
					@RequestParam String toDate, HttpSession session) {

				logger.info("Method : getTotalBun starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

				String district = (new String(encodeByte1));

				JsonResponse<Object> resp = new JsonResponse<Object>();

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getTotalBun?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
				logger.info("Method : getTotalBun ends"+resp);
				return resp;
			}

			// Total Bun Drill down

			@SuppressWarnings("unchecked")
			@GetMapping(value = { "dm-dashboard-testwise-bun-drilldown" })
			public @ResponseBody JsonResponse<Object> getTotalBunDrilldown(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
					@RequestParam String toDate,
					HttpSession session) {

				logger.info("Method : getTotalBunDrilldown starts");
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
				byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

				String district = (new String(encodeByte1));
				String value = (new String(encodeByte2));

				JsonResponse<Object> resp = new JsonResponse<Object>();

				try {
					resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalBunDrilldown-dm?district="
							+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
				logger.info("Method : getTotalBunDrilldown ends");
				return resp;
			}

		// Total Bun Ag grid
			@SuppressWarnings("unchecked")
			@GetMapping("dm-dashboard-testwise-bun-aggrid")
			public @ResponseBody List<CmDashboardModel> getTotalBunAggrid(Model model,
					@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
					@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
					@RequestParam String toDate, HttpSession session) {

				logger.info("Method : getTotalBunAggrid starts");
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
							.getForObject(env.getUserUrl() + "rest-getTotalBunAggrid-dm?district=" + district
									+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}

				logger.info("Method : getTotalBunAggrid ends"+patientDetails.getBody());
				return patientDetails.getBody();
			}
			
			//Total Egfr
			@SuppressWarnings("unchecked")
			@GetMapping(value = { "dm-dashboard-testwise-egfr" })
			public @ResponseBody JsonResponse<Object> getTotalEgfr(Model model,
					@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
					@RequestParam String toDate, HttpSession session) {

				logger.info("Method : getTotalEgfr starts"+fromDate);
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

				String district = (new String(encodeByte1));
				logger.info("district"+district);
				logger.info("fromDate"+fromDate);
				logger.info("toDate"+toDate);
				JsonResponse<Object> resp = new JsonResponse<Object>();

				try {
					resp = restTemplate.getForObject(
							env.getUserUrl() + "rest-getTotalEgfr?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
				logger.info("Method : getTotalEgfr ends"+resp);
				return resp;
			}
			
			
			// Total Egfr Drill down

				@SuppressWarnings("unchecked")
				@GetMapping(value = { "dm-dashboard-testwise-egfr-drilldown" })
				public @ResponseBody JsonResponse<Object> getEgfrDrilldown(Model model,
						@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
						@RequestParam String toDate,
						HttpSession session) {

					logger.info("Method : getEgfrDrilldown starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
					byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

					String district = (new String(encodeByte1));
					String value = (new String(encodeByte2));

					JsonResponse<Object> resp = new JsonResponse<Object>();

					try {
						resp = restTemplate.getForObject(env.getUserUrl() + "rest-getEgfrDrilldown-dm?district="
								+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
					logger.info("Method : getEgfrDrilldown ends");
					return resp;
				}

			// Total Egfr Ag grid
				@SuppressWarnings("unchecked")
				@GetMapping("dm-dashboard-testwise-egfr-aggrid")
				public @ResponseBody List<CmDashboardModel> getEgfrAggrid(Model model,
						@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
						@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
						@RequestParam String toDate, HttpSession session) {

					logger.info("Method : getEgfrAggrid starts");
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
								.getForObject(env.getUserUrl() + "rest-getEgfrAggrid-dm?district=" + district
										+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getEgfrAggrid ends"+patientDetails.getBody());
					return patientDetails.getBody();
				}
				// Total Albumin
				@SuppressWarnings("unchecked")
				@GetMapping(value = { "dm-dashboard-testwise-albumin" })
				public @ResponseBody JsonResponse<List<Object>> getTotalAlbumin(Model model,
						@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
						@RequestParam String toDate, HttpSession session) {

					logger.info("Method : getTotalAlbumin starts");
					byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

					String district = (new String(encodeByte1));
					JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
					try {
						res = restTemplate.getForObject(
								env.getUserUrl() + "rest-getTotalAlbumin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
					logger.info("Method : getTotalAlbumin ends"+res);
					return res;

				}	
				

				// Total albumin Drill down

					@SuppressWarnings("unchecked")
					@GetMapping(value = { "dm-dashboard-testwise-albumin-drilldown" })
					public @ResponseBody JsonResponse<Object> getAlbuminDrilldown(Model model,
							@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
							@RequestParam String toDate,
							HttpSession session) {

						logger.info("Method : getAlbuminDrilldown starts");
						byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
						byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

						String district = (new String(encodeByte1));
						String value = (new String(encodeByte2));

						JsonResponse<Object> resp = new JsonResponse<Object>();

						try {
							resp = restTemplate.getForObject(env.getUserUrl() + "rest-getAlbuminDrilldown-dm?district="
									+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
						logger.info("Method : getAlbuminDrilldown ends");
						return resp;
					}

				// Total Albumin Ag grid
					@SuppressWarnings("unchecked")
					@GetMapping("dm-dashboard-testwise-albumin-aggrid")
					public @ResponseBody List<CmDashboardModel> getAlbuminAggrid(Model model,
							@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
							@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
							@RequestParam String toDate, HttpSession session) {

						logger.info("Method : getAlbuminAggrid starts");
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
									.getForObject(env.getUserUrl() + "rest-getAlbuminAggrid-dm?district=" + district
											+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
						} catch (Exception e) {
							e.printStackTrace();
						}

						logger.info("Method : getAlbuminAggrid ends"+patientDetails.getBody());
						return patientDetails.getBody();
					}
					
					
					
				
					
					//Total IndirectBilirubin
					@SuppressWarnings("unchecked")
					@GetMapping(value = { "dm-dashboard-testwise-indirectbilirubin" })
					public @ResponseBody JsonResponse<Object> getTotalIndirectBilirubin(Model model,
							@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
							@RequestParam String toDate, HttpSession session) {

						logger.info("Method : getTotalIndirectBilirubin starts"+fromDate);
						byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

						String district = (new String(encodeByte1));
						logger.info("district"+district);
						logger.info("fromDate"+fromDate);
						logger.info("toDate"+toDate);
						JsonResponse<Object> resp = new JsonResponse<Object>();

						try {
							resp = restTemplate.getForObject(
									env.getUserUrl() + "rest-getTotalIndirectBilirubin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
						logger.info("Method : getTotalIndirectBilirubin ends"+resp);
						return resp;
					}
					
					
					// Total IndirectBilirubin Drill down

						@SuppressWarnings("unchecked")
						@GetMapping(value = { "dm-dashboard-testwise-indirectbilirubin-drilldown" })
						public @ResponseBody JsonResponse<Object> getIndirectBilirubinDrilldown(Model model,
								@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
								@RequestParam String toDate,HttpSession session) {

							logger.info("Method : getIndirectBilirubinDrilldown starts");
							byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
							byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

							String district = (new String(encodeByte1));
							String value = (new String(encodeByte2));

							JsonResponse<Object> resp = new JsonResponse<Object>();

							try {
								resp = restTemplate.getForObject(env.getUserUrl() + "rest-getIndirectBilirubinDrilldown-dm?district="
										+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
							logger.info("Method : getIndirectBilirubinDrilldown ends");
							return resp;
						}

					// Total  indirectbilirubin Ag grid
						@SuppressWarnings("unchecked")
						@GetMapping("dm-dashboard-testwise-indirectbilirubin-aggrid")
						public @ResponseBody List<CmDashboardModel> getIndirectBilirubinAggrid(Model model,
								@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
								@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
								@RequestParam String toDate, HttpSession session) {

							logger.info("Method : getIndirectBilirubinAggrid starts");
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
										.getForObject(env.getUserUrl() + "rest-getIndirectBilirubinAggrid-dm?district=" + district
												+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
							} catch (Exception e) {
								e.printStackTrace();
							}

							logger.info("Method : getIndirectBilirubinAggrid ends"+patientDetails.getBody());
							return patientDetails.getBody();
						}
						// Total DirectBilirubin
						@SuppressWarnings("unchecked")
						@GetMapping(value = { "dm-dashboard-testwise-directbilirubin" })
						public @ResponseBody JsonResponse<List<Object>> getTotalDirectBilirubin(Model model,
								@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
								@RequestParam String toDate, HttpSession session) {

							logger.info("Method : getTotalDirectBilirubin starts");
							byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

							String district = (new String(encodeByte1));
							JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
							try {
								res = restTemplate.getForObject(
										env.getUserUrl() + "rest-getTotalDirectBilirubin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
							logger.info("Method : getTotalDirectBilirubin ends"+res);
							return res;

						}	
						

						// Total DirectBilirubin Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-directbilirubin-drilldown" })
							public @ResponseBody JsonResponse<Object> getDirectBilirubinDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getDirectBilirubinDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getDirectBilirubinDrilldown-dm?district="
											+ district + "&value=" + value + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);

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
								logger.info("Method : getDirectBilirubinDrilldown ends");
								return resp;
							}

						// Total DirectBilirubin Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-directbilirubin-aggrid")
							public @ResponseBody List<CmDashboardModel> getDirectBilirubinAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getDirectBilirubinAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getDirectBilirubinAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2 + "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getDirectBilirubinAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
							
							
							
							// Total Bmi
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bmi" })
							public @ResponseBody JsonResponse<Object> getTotalBmi(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalBmi starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalBmi-testwise?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalBmi ends"+resp);
								return resp;
							}

							// Total Bmi Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bmi-drilldown" })
							public @ResponseBody JsonResponse<Object> getBmiDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getBmiDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getBmiDrilldown-dm?district="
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
								logger.info("Method : getBmiDrilldown ends");
								return resp;
							}

						// Total Bmi Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-bmi-aggrid")
							public @ResponseBody List<CmDashboardModel> getBmiAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getBmiAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getBmiAggrid-dm-testwise?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getBmiAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							// Total Blood pressure
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bloodpressure" })
							public @ResponseBody JsonResponse<Object> getTotalbloodpressure(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalbloodpressure starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalbloodpressure?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalbloodpressure ends"+resp);
								return resp;
							}

							// Total Blood Pressure Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bloodpressure-drilldown" })
							public @ResponseBody JsonResponse<Object> getbloodpressureDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getbloodpressureDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));
                                 System.out.println("bpvalue"+value);
								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getbloodpressureDrilldown-dm?district="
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
								logger.info("Method : getbloodpressureDrilldown ends");
								return resp;
							}

						// Total Blood Pressure Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-bloodpressure-aggrid")
							public @ResponseBody List<CmDashboardModel> getbloodpressureAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getbloodpressureAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getbloodpressureAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getbloodpressureAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							// Total Sugar
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-sugar" })
							public @ResponseBody JsonResponse<Object> getTotalSugar(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalSugar starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalSugar-testwise?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalSugar ends"+resp);
								return resp;
							}

							// TotalSugarDrill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-sugar-drilldown" })
							public @ResponseBody JsonResponse<Object> getSugarDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getSugarDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getSugarDrilldown-testwise?district="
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
								logger.info("Method : getSugarDrilldown ends");
								return resp;
							}

						// Total Sugar Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-sugar-aggrid")
							public @ResponseBody List<CmDashboardModel> getSugarAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getSugarAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getSugarAggrid-testwise?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getSugarAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							

							// Total Mchc
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mchc" })
							public @ResponseBody JsonResponse<Object> getTotalMchc(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalMchc starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalMchc?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalMchc ends"+resp);
								return resp;
							}

							// Total Mchc Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mchc-drilldown" })
							public @ResponseBody JsonResponse<Object> getMchcDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getMchcDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getMchcDrilldown-dm?district="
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
								logger.info("Method : getMchcDrilldown ends");
								return resp;
							}

						// Total Mchc Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-mchc-aggrid")
							public @ResponseBody List<CmDashboardModel> getMchcAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getMchcAggrid starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue1.getBytes());
								byte[] encodeByte3 = Base64.getDecoder().decode(encodevalue2.getBytes());
								String district = (new String(encodeByte1));
								String value1 = (new String(encodeByte2));
								String value2 = (new String(encodeByte3));
								JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();
							
								try {
									patientDetails = restTemplate
											.getForObject(env.getUserUrl() + "rest-getMchcAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getMchcAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							
							
							
							// Total Mch
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mch" })
							public @ResponseBody JsonResponse<Object> getTotalMch(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalMch starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalMch?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalMch ends"+resp);
								return resp;
							}

							// Total Mch Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mch-drilldown" })
							public @ResponseBody JsonResponse<Object> getMchDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getMchDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getMchDrilldown-dm?district="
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
								logger.info("Method : getMchDrilldown ends");
								return resp;
							}

						// Total Mch Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-mch-aggrid")
							public @ResponseBody List<CmDashboardModel> getMchAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getMchAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getMchAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getMchAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							
							
							// Total Mcv
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mcv" })
							public @ResponseBody JsonResponse<Object> getTotalMcv(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalMcv starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalMcv?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalMcv ends"+resp);
								return resp;
							}

							// Total Mcv Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-mcv-drilldown" })
							public @ResponseBody JsonResponse<Object> getMcvDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getMcvDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getMcvDrilldown-dm?district="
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
								logger.info("Method : getMcvDrilldown ends");
								return resp;
							}

						// Total Mcv Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-mcv-aggrid")
							public @ResponseBody List<CmDashboardModel> getMcvAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getMcvAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getMcvAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getMcvAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
							
							
							// Total Pcv
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-pcv" })
							public @ResponseBody JsonResponse<Object> getTotalPcv(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalPcv starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalPcv?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalPcv ends"+resp);
								return resp;
							}

							// Total Pcv Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-pcv-drilldown" })
							public @ResponseBody JsonResponse<Object> getPcvDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getPcvDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPcvDrilldown-dm?district="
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
								logger.info("Method : getPcvDrilldown ends");
								return resp;
							}

						// Total Pcv Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-pcv-aggrid")
							public @ResponseBody List<CmDashboardModel> getPcvAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getPcvAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getPcvAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getPcvAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							// TotalRbc
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-rbc" })
							public @ResponseBody JsonResponse<Object> getTotalRbc(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalRbc starts"+fromDate);
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								logger.info("district"+district);
								logger.info("fromDate"+fromDate);
								logger.info("toDate"+toDate);
								JsonResponse<Object> resp = new JsonResponse<Object>();
                                  try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalRbc?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalRbc ends"+resp);
								return resp;
							}
							// Total rbc Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-rbc-drilldown" })
							public @ResponseBody JsonResponse<Object> getRbcDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getRbcDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getRbcDrilldown-dm?district="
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
								logger.info("Method : getRbcDrilldown ends");
								return resp;
							}

						// Total Rbc Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-rbc-aggrid")
							public @ResponseBody List<CmDashboardModel> getRbcAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getRbcAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getRbcAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getRbcAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
								
							// Total hemoglobin
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-hemoglobin" })
							public @ResponseBody JsonResponse<Object> getTotalHemoglobin(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalHemoglobin starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalHemoglobin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalHemoglobin ends"+resp);
								return resp;
							}

							// Total hemoglobin Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-hemoglobin-drilldown" })
							public @ResponseBody JsonResponse<Object> getHemoglobinDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getHemoglobinDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHemoglobinDrilldown-dm?district="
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
								logger.info("Method : getHemoglobinDrilldown ends");
								return resp;
							}

						// Total hemoglobin Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-hemoglobin-aggrid")
							public @ResponseBody List<CmDashboardModel> getHemoglobinAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getHemoglobinAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getHemoglobinAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getHemoglobinAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
								
							// Total phosphorus
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-phosphorus" })
							public @ResponseBody JsonResponse<Object> getTotalPhosphorus(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalPhosphorus starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalPhosphorus?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalPhosphorus ends"+resp);
								return resp;
							}

							// Total phosphorus Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-phosphorus-drilldown" })
							public @ResponseBody JsonResponse<Object> getPhosphorusDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getPhosphorusDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPhosphorusDrilldown-dm?district="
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
								logger.info("Method : getPhosphorusDrilldown ends");
								return resp;
							}

						// Total phosphorus Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-phosphorus-aggrid")
							public @ResponseBody List<CmDashboardModel> getPhosphorusAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getPhosphorusAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getPhosphorusAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getPhosphorusAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							
							// Total magnesium
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-magnesium" })
							public @ResponseBody JsonResponse<Object> getTotalMagnesium(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalMagnesium starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalMagnesium?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalMagnesium ends"+resp);
								return resp;
							}

							// Total magnesium Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-magnesium-drilldown" })
							public @ResponseBody JsonResponse<Object> getMagnesiumDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getMagnesiumDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getMagnesiumDrilldown-dm?district="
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
								logger.info("Method : getMagnesiumDrilldown ends");
								return resp;
							}

						// Total magnesium Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-magnesium-aggrid")
							public @ResponseBody List<CmDashboardModel> getMagnesiumAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getMagnesiumAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getMagnesiumAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getMagnesiumAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
								
							
							
							// Total calcium
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-calcium" })
							public @ResponseBody JsonResponse<Object> getTotalCalcium(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalCalcium starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalCalcium?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalCalcium ends"+resp);
								return resp;
							}

							// Total calcium Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-calcium-drilldown" })
							public @ResponseBody JsonResponse<Object> getCalciumDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getCalciumDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getCalciumDrilldown-dm?district="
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
								logger.info("Method : getCalciumDrilldown ends");
								return resp;
							}

						// Total calcium Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-calcium-aggrid")
							public @ResponseBody List<CmDashboardModel> getCalciumAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getCalciumAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getCalciumAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getCalciumAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
				
							
							
							
							
							// Total chloride
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-chloride" })
							public @ResponseBody JsonResponse<Object> getTotalChloride(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalChloride starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalChloride?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalChloride ends"+resp);
								return resp;
							}

							// Total chloride Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-chloride-drilldown" })
							public @ResponseBody JsonResponse<Object> getChlorideDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getChlorideDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getChlorideDrilldown-dm?district="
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
								logger.info("Method : getChlorideDrilldown ends");
								return resp;
							}

						// Total chloride Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-chloride-aggrid")
							public @ResponseBody List<CmDashboardModel> getChlorideAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getChlorideAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getChlorideAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getChlorideAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
				
							
							
							// Total potasium
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-potasium" })
							public @ResponseBody JsonResponse<Object> getTotalPotasium(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalPotasium starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalPotasium?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalPotasium ends"+resp);
								return resp;
							}

							// Total potasium Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-potasium-drilldown" })
							public @ResponseBody JsonResponse<Object> getPotasiumDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getPotasiumDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPotasiumDrilldown-dm?district="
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
								logger.info("Method : getPotasiumDrilldown ends");
								return resp;
							}

						// Total potasium Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-potasium-aggrid")
							public @ResponseBody List<CmDashboardModel> getPotasiumAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getPotasiumAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getPotasiumAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getPotasiumAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
				
							
							
							
							// Total sodium
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-sodium" })
							public @ResponseBody JsonResponse<Object> getTotalSodium(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalSodium starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalSodium?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalSodium ends"+resp);
								return resp;
							}

							// Total sodium Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-sodium-drilldown" })
							public @ResponseBody JsonResponse<Object> getSodiumDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getSodiumDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getSodiumDrilldown-dm?district="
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
								logger.info("Method : getSodiumDrilldown ends");
								return resp;
							}

						// Total sodium Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-sodium-aggrid")
							public @ResponseBody List<CmDashboardModel> getSodiumAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getSodiumAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getSodiumAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getSodiumAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
							

							// Total vldl
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-vldl" })
							public @ResponseBody JsonResponse<List<Object>> getTotalVldl(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalVldl starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
								try {
									res = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalVldl?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalVldl ends"+res);
								return res;

							}	
							


							// Total vldl Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-vldl-drilldown" })
							public @ResponseBody JsonResponse<Object> getVldlDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getVldlDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getVldlDrilldown-dm?district="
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
								logger.info("Method : getVldlDrilldown ends");
								return resp;
							}

						// Total vldl Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-vldl-aggrid")
							public @ResponseBody List<CmDashboardModel> getVldlAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getVldlAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getVldlAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getVldlAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}		
							
							
							
							// Total Triglycerides
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-triglycerides" })
							public @ResponseBody JsonResponse<Object> getTotalTriglycerides(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalTriglycerides starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalTriglycerides?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalTriglycerides ends"+resp);
								return resp;
							}

							// Total Triglycerides Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-totaltriglycerides-drilldown" })
							public @ResponseBody JsonResponse<Object> getTriglyceridesDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getTriglyceridesDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTriglyceridesDrilldown-dm?district="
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
								logger.info("Method : getTriglyceridesDrilldown ends");
								return resp;
							}

						// Total triglycerides Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-triglycerides-aggrid")
							public @ResponseBody List<CmDashboardModel> getTriglyceridesAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTriglyceridesAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getTriglyceridesAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getTriglyceridesAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}		
							
							

							// Total cholesterol
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-cholesterol" })
							public @ResponseBody JsonResponse<Object> getTotalCholesterol(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalCholesterol starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalCholesterol?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalCholesterol ends"+resp);
								return resp;
							}

							// Total cholesterol Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-cholesterol-drilldown" })
							public @ResponseBody JsonResponse<Object> getTotalCholesterolDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getTotalCholesterolDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getTotalCholesterolDrilldown-dm?district="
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
								logger.info("Method : getTotalCholesterolDrilldown ends");
								return resp;
							}

						// total cholesterol Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-cholesterol-aggrid")
							public @ResponseBody List<CmDashboardModel> getTotalCholesterolAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalCholesterolAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getTotalCholesterolAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getTotalCholesterolAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							// Total Globulin
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-globulin" })
							public @ResponseBody JsonResponse<List<Object>> getTotalGlobulin(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalGlobulin starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
								try {
									res = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalGlobulin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalGlobulin ends"+res);
								return res;

							}	
							

							// Total Globulin Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-globulin-drilldown" })
							public @ResponseBody JsonResponse<Object> getGlobulinDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getGlobulinDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getGlobulinDrilldown-dm?district="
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
								logger.info("Method : getGlobulinDrilldown ends");
								return resp;
							}

						// Total Globulin Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-globulin-aggrid")
							public @ResponseBody List<CmDashboardModel> getGlobulinAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getGlobulinAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getGlobulinAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getGlobulinAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}		
							
							// Total  Protein
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-protein" })
							public @ResponseBody JsonResponse<Object> getTotalProtein(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalProtein starts"+fromDate);
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								logger.info("district"+district);
								logger.info("fromDate"+fromDate);
								logger.info("toDate"+toDate);
								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalProtein?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalProtein ends"+resp);
								return resp;
							}
							// Total protein Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-protein-drilldown" })
							public @ResponseBody JsonResponse<Object> getProteinDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getProteinDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getProteinDrilldown-dm?district="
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
								logger.info("Method : getProteinDrilldown ends");
								return resp;
							}

						// Total protein Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-protein-aggrid")
							public @ResponseBody List<CmDashboardModel> getProteinAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getProteinAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getProteinAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getProteinAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							// Total  ag ratio
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-agratio" })
							public @ResponseBody JsonResponse<Object> getTotalAgRatio(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalAgRatio starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalAgRatio?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalAgRatio ends"+resp);
								System.out.println("agratiooooooooo "+resp);
								return resp;
							}

							// Total Ag Ratio Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-agratio-drilldown" })
							public @ResponseBody JsonResponse<Object> getAgRatioDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getAgRatioDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getAgRatioDrilldown-dm?district="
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
								logger.info("Method : getAgRatioDrilldown ends");
								return resp;
							}

						// Total Ag Ratio Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-agratio-aggrid")
							public @ResponseBody List<CmDashboardModel> getAgRatioAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getAgRatioAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getAgRatioAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getAgRatioAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							
							// Total  alt
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-alt" })
							public @ResponseBody JsonResponse<List<Object>> getTotalAlt(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalAlt starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								JsonResponse<List<Object>> res = new JsonResponse<List<Object>>();
								try {
									res = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalAlt?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalAlt ends"+res);
								return res;

							}	
							
							// Total Alt Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-alt-drilldown" })
							public @ResponseBody JsonResponse<Object> getAltDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getAltDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getAltDrilldown-dm?district="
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
								logger.info("Method : getAltDrilldown ends");
								return resp;
							}

						// Total alt Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-alt-aggrid")
							public @ResponseBody List<CmDashboardModel> getAltAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getAltAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getAltAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getAltAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
									
							
							// Total ast
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-ast" })
							public @ResponseBody JsonResponse<Object> getTotalAst(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalAst starts"+fromDate);
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));
								logger.info("district"+district);
								logger.info("fromDate"+fromDate);
								logger.info("toDate"+toDate);
								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalAst?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalAst ends"+resp);
								return resp;
							}
							// Total ast Drill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-ast-drilldown" })
							public @ResponseBody JsonResponse<Object> getAstDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getAstDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getAstDrilldown-dm?district="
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
								logger.info("Method : getAstDrilldown ends");
								return resp;
							}

						// Total ast Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-ast-aggrid")
							public @ResponseBody List<CmDashboardModel> getAstAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getAstAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getAstAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getAstAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
							
							
							
							
							
						
							// Total Alkaline
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-alkaline" })
							public @ResponseBody JsonResponse<Object> getTotalAlkaline(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalAlkaline starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalAlkaline?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalAlkaline ends"+resp);
								return resp;
							}

					


							// Total alkalineDrill down

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-alkaline-drilldown" })
							public @ResponseBody JsonResponse<Object> getAlkalineDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getAlkalineDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getAlkalineDrilldown-dm?district="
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
								logger.info("Method : getAlkalineDrilldown ends");
								return resp;
							}

						// Total alkaline Ag grid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-alkaline-aggrid")
							public @ResponseBody List<CmDashboardModel> getAlkalineAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getAlkalineAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getAlkalineAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getAlkalineAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
						//Total Bilirubin			
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bilirubin" })
							public @ResponseBody JsonResponse<Object> getTotalBilirubin(Model model,
									@RequestParam("district") String encodedistrict,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getTotalBilirubin starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

								String district = (new String(encodeByte1));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(
											env.getUserUrl() + "rest-getTotalBilirubin?district=" + district + "&fromDate=" + fromDate + "&toDate=" + toDate,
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
								logger.info("Method : getTotalBilirubin ends"+resp);
								return resp;
							}
               //Bilirubin Drilldown
					
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-bilirubin-drilldown" })
							public @ResponseBody JsonResponse<Object> getBilirubinDrilldown(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value") String encodevalue,@RequestParam String fromDate,
									@RequestParam String toDate,
									HttpSession session) {

								logger.info("Method : getBilirubinDrilldown starts");
								byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());
								byte[] encodeByte2 = Base64.getDecoder().decode(encodevalue.getBytes());

								String district = (new String(encodeByte1));
								String value = (new String(encodeByte2));

								JsonResponse<Object> resp = new JsonResponse<Object>();

								try {
									resp = restTemplate.getForObject(env.getUserUrl() + "rest-getBilirubinDrilldown-dm?district="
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
								logger.info("Method : getBilirubinDrilldown ends");
								return resp;
							}

							
							//Bilirubin aggrid
							@SuppressWarnings("unchecked")
							@GetMapping("dm-dashboard-testwise-bilirubin-aggrid")
							public @ResponseBody List<CmDashboardModel> getBilirubinAggrid(Model model,
									@RequestParam("district") String encodedistrict, @RequestParam("value1") String encodevalue1,
									@RequestParam("value2") String encodevalue2,@RequestParam String fromDate,
									@RequestParam String toDate, HttpSession session) {

								logger.info("Method : getBilirubinAggrid starts");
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
											.getForObject(env.getUserUrl() + "rest-getBilirubinAggrid-dm?district=" + district
													+ "&value1=" + value1 + "&value2=" + value2+ "&fromDate=" + fromDate + "&toDate=" + toDate, JsonResponse.class);
								} catch (Exception e) {
									e.printStackTrace();
								}

								logger.info("Method : getBilirubinAggrid ends"+patientDetails.getBody());
								return patientDetails.getBody();
							}
			
							
							
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-count-currentdatedate" })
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
							@GetMapping(value = { "dm-dashboard-testwise-currentdatedate-tested" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-normalYear" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-BothScreeningYear" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-HighRiskYear" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-TodayRegYear" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-ScreeningYear" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-ChkupYear" })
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
							
							
							
							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-count-testDetails" })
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

							@SuppressWarnings("unchecked")
							@GetMapping(value = { "dm-dashboard-testwise-count-tested" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-normal" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-bothscreeningchckup" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-highrisk" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-todayregd" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-screening" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-chkup" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-all" })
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
							@GetMapping(value = { "dm-dashboard-testwise-all-tested" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-normalall" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-BothScreeningAll" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-HighRiskAll" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-TodayRegAll" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-ScreeningAll" })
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
							@GetMapping(value = { "dm-dashboard-testwise-count-ChkupAll" })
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

							@GetMapping(value = { "/dm-dashboard-testwise-getMonthonchangeList" })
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
								@GetMapping("/dm-dashboard-testwise-view-regd-totaltested")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardTotalRegdTested(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardTotalRegdTested starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardTotalRegdTested?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardTotalRegdTested ends");
									return patientDetail;
								}
							 
							 @SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-totalnormal")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardTotalRegdNormal(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardTotalRegdNormal starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardTotalRegdNormal?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardTotalRegdNormal ends");
									return patientDetail;
								}
								
								@SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-bothscreeningchkup")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardBothscrngchkup(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardBothscreeningchkup starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardBothscrngchkup?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardBothscreeningchkup ends");
									return patientDetail;
								}
								
								@SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-totalhighrisk")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardTotalRegdHighrisk(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardTotalRegdHighrisk starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardTotalRegdHighrisk?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardTotalRegdHighrisk ends");
									return patientDetail;
								}
								
								@SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-todayregd")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardTodayRegd(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardTodayRegd starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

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

									List<CmDashboardModel> patientDetail = mapper.convertValue(patientDetails.getBody(),
											new TypeReference<List<CmDashboardModel>>() {
											});
									for(CmDashboardModel m :patientDetail) {
										Base64.Encoder encoder = Base64.getEncoder();  
										String ehealthId = encoder.encodeToString(m.getEhealthId().getBytes()); 
										String url1=env.getBaseURL()+"user/view-patient-test-report-merge?id="+ehealthId+"&id2="+m.getScreeningDate();
									
										m.setReport(url1);
									}
									logger.info("Method : viewdmDashboardTodayRegd ends");
									return patientDetail;
								}
								
								@SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-healthscreening")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardHealthScreening(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardHealthScreening starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardHealthScreening?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardHealthScreening ends");
									return patientDetail;
								}
								
								@SuppressWarnings("unchecked")
								@GetMapping("/dm-dashboard-testwise-view-regd-healthchkup")
								public @ResponseBody List<CmDashboardModel> viewdmDashboardHealthCheckup(Model model, HttpSession session,
										@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
										, @RequestParam String currentdatedate) {

									logger.info("Method : viewdmDashboardHealthCheckup starts"+typeId);
									logger.info("fromDate"+fromDate);
									logger.info("currentdatedate"+currentdatedate);

									JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

									try {

										patientDetails = restTemplate.getForObject(
												env.getUserUrl() + "rest-viewdmDashboardHealthCheckup?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
												+"&currentdatedate="+currentdatedate,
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
									logger.info("Method : viewdmDashboardHealthCheckup ends");
									return patientDetail;
								}
								
								 @SuppressWarnings("unchecked")
									@GetMapping("/dm-dashboard-testwise-view-regd")
									public @ResponseBody List<CmDashboardModel> viewdmDashboardTotalRegd(Model model, HttpSession session,
											@RequestParam String district, @RequestParam String typeId, @RequestParam String fromDate
											, @RequestParam String currentdatedate) {

										logger.info("Method : viewcmDashboardTotalRegd starts"+typeId);
										logger.info("fromDate"+fromDate);
										logger.info("currentdatedate"+currentdatedate);

										JsonResponse<List<CmDashboardModel>> patientDetails = new JsonResponse<List<CmDashboardModel>>();

										try {

											patientDetails = restTemplate.getForObject(
													env.getUserUrl() + "rest-dmDashboardViewRegds?district=" + district + "&typeId=" + typeId +"&fromDate="+fromDate
													+"&currentdatedate="+currentdatedate,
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
}


