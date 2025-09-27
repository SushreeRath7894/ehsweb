package nirmalya.aathithya.webmodule.vle.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.http.client.ClientProtocolException;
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

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.StringUtil;

@Controller
@RequestMapping(value = { "vle/" })
public class VleTechnicianRegdController {
	Logger logger = LoggerFactory.getLogger(VleTechnicianRegdController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@GetMapping("lab-technician-regd")
	public String viewTechnicianRegd(Model model, HttpSession session) {

		logger.info("Method : viewTechnicianRegd starts");
		// drop down for Title list
		try {
			DropDownModel[] title = restTemplate.getForObject(env.getUserUrl() + "geTitleLists", DropDownModel[].class);
			List<DropDownModel> tittleList = Arrays.asList(title);
			model.addAttribute("tittleList", tittleList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		// drop down for speciality list
		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getVlelabUrl() + "get-speciality-list-vle-lab",
					DropDownModel[].class);
			List<DropDownModel> specialityLists = Arrays.asList(allerName);

			model.addAttribute("specialityLists", specialityLists);
		} catch (Exception e) {
			e.printStackTrace();

		}

		// drop down for Gender list
		try {
			DropDownModel[] gender = restTemplate.getForObject(env.getUserUrl() + "getGenderLists",
					DropDownModel[].class);
			List<DropDownModel> genderList = Arrays.asList(gender);
			model.addAttribute("genderList", genderList);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		// drop down for Organisation Type
		try {
			DropDownModel[] organisation = restTemplate.getForObject(env.getUserUrl() + "getOrganisationTypeListLists",
					DropDownModel[].class);
			List<DropDownModel> organisationTypeList = Arrays.asList(organisation);
			model.addAttribute("organisationTypeList", organisationTypeList);
			logger.info("organisationTypeList" + organisationTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : viewTechnicianRegd ends");
		return "vle/vle-technician-regd";
	}
	
	/*
	 * get user address	
	 */
		@SuppressWarnings("unchecked")
		@GetMapping("lab-technician-regd-getAddress")
		public @ResponseBody JsonResponse<UserRegistrationModel> getAddress(Model model,HttpSession session ) {
			logger.info("Method : getAddress starts");
			JsonResponse<UserRegistrationModel> jsonResponse = new JsonResponse<UserRegistrationModel>();
			String userId="";
			userId = (String) session.getAttribute("USER_ID");
			try {
				jsonResponse = restTemplate.getForObject(env.getLabUrl() + "rest-getAddress?userId="+userId,JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();
				UserRegistrationModel userModel = mapper.convertValue(jsonResponse.getBody(),
						new TypeReference<UserRegistrationModel>() {
						});
			jsonResponse.setBody(userModel);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");
			} else {
				jsonResponse.setMessage("Success");
			}
			logger.info("Method : getAddress ends");
			return jsonResponse;
		}

	// dropdown for state list on Organisation

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/lab-technician-regd-getStateList-org" })
	public @ResponseBody JsonResponse<Object> getStateLists(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList-org?id=" + country,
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
		logger.info("Method : getStateList ends");
		return res;

	}

	// dropdown for ORG District list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "lab-technician-regd-getDistList-org" })
	public @ResponseBody JsonResponse<Object> getDistLists(@RequestParam String state) {
		logger.info("Method : getDistLists starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList-org?state=" + state,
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
		logger.info("Method : getDistLists ends");
		return res;

	}
	// dropdown for ORG City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "lab-technician-regd-getCityList-org" })
	public @ResponseBody JsonResponse<Object> getCityListorgs(@RequestParam String dist) {
		logger.info("Method : getCityList org starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getCityList-org?dist=" + dist, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getCityList org ends");
		return res;

	}

	/*
	 * ADD FOR ORGANISATION MODAL
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/lab-technician-regd-organisation-add")
	public @ResponseBody JsonResponse<Object> addOrganisation(Model model, HttpSession session,

			@RequestBody UserRegistrationModel userRegistrationModel) {

		logger.info("Method : addOrganisation starts");

		// List<UserRegistrationModel> organisationdataList = new
		// ArrayList<UserRegistrationModel>();
		if (userRegistrationModel != null) {// check if the main list is empty
			if (userRegistrationModel.getDocumentList() != null
					|| userRegistrationModel.getDocumentList().isEmpty() == false) {// checks if the sublist is not
																					// empty or not null
				List<PatientDocumentModel> docList = userRegistrationModel.getDocumentList();
				for (PatientDocumentModel obj : docList) {
					if (obj.getFileName() != null && obj.getFileName() != "") {
						String[] extension = obj.getFileName().split("\\.");
						int lastindex = extension.length - 1;
						for (String s1 : obj.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String imageName = saveAllOrganisationImages(bytes, extension[lastindex]);
								obj.setFileName(imageName);
							} catch (Exception e) {
								e.printStackTrace();
							}
							obj.setDocumentFile(null);
						}
					}
				}
			}

		}

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addOrganisation", userRegistrationModel,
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
		logger.info("Method : addOrganisation ends");
		return resp;
	}

	// Upload image for organisation
	public String saveAllOrganisationImages(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllOrganisationImages starts");

		String imageName1 = null;

		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName1 = nowTime + ".jpg";
				} else {
					imageName1 = nowTime + "." + ext;
				}
			}
			Path path = Paths.get(env.getOrganisationUpload() + imageName1);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllOrganisationImages ends");
		return imageName1;
	}

	/*
	 * Organization Name autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "lab-technician-regd-autoSearch-organization" })
	public @ResponseBody JsonResponse<UserRegistrationModel> getOrganizationAutoSearchList(Model model,
			@RequestBody String searchValue, @RequestParam Integer role, BindingResult result) {
		logger.info("Method : getOrganizationAutoSearchList starts");

		JsonResponse<UserRegistrationModel> res = new JsonResponse<UserRegistrationModel>();

		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getOrganizationAutoSearchList?id=" + searchValue + "&role=" + role,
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
		logger.info("Method : getOrganizationAutoSearchList ends");
		return res;
	}

	// dropdown for state list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/lab-technician-regd-getStateList" })
	public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList?id=" + country, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getStateList ends");
		return res;

	}
	// dropdown for District list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "lab-technician-regd-getDistList" })
	public @ResponseBody JsonResponse<Object> getDistList(@RequestParam String state) {
		logger.info("Method : getDistList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList?state=" + state, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getDistList ends");
		return res;

	}
	// dropdown for City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "lab-technician-regd-getCityList" })
	public @ResponseBody JsonResponse<Object> getCityList(@RequestParam String dist) {
		logger.info("Method : getCityList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getCityList?dist=" + dist, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getCityList ends");
		return res;

	}
	@SuppressWarnings("unchecked")
	@PostMapping("/lab-technician-regd-add-Professional")
	public @ResponseBody JsonResponse<Object> addProfRegistration(HttpSession session,
			@RequestBody UserRegistrationModel regdModel) {
		logger.info("Method : addProfRegistration starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		MultipartFile inputFile = (MultipartFile) session.getAttribute("registerProfileImg");
		MultipartFile inputFile1 = (MultipartFile) session.getAttribute("registerFile");
		byte[] bytes;
		String imageName = null;

		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);

				regdModel.setFileProfileimg(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		if (inputFile1 != null) {
			try {
				bytes = inputFile1.getBytes();
				String[] fileType = inputFile1.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);

				regdModel.setFileUpload(imageName);
				logger.info(""+imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		String jType = regdModel.getJobType();
		if (jType == "") {
			regdModel.setJobType(null);
		} else {
			regdModel.setJobType(jType);
		}
		String password = GenerateRandomValue.generateAlphanumericWithSpecialCharacter(8);
		try {
//			String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
			String userId = "";
			logger.info("password===" + password);
			String pass = null;
			if (!StringUtil.isNull(password)) {
				pass = passwordEncoder.encode(password);
				logger.info("encodedPassword===" + pass);
			}
			regdModel.setPassword(pass);

			userId = (String) session.getAttribute("USER_ID");
			regdModel.setCreatedBy(userId);
			
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addProfRegistration", regdModel,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();

			List<UserRegistrationModel> seat = mapper.convertValue(resp.getBody(),
					new TypeReference<List<UserRegistrationModel>>() {
					});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} /*
			 * else { session.removeAttribute("registerProfileImg");
			 * session.removeAttribute("registerFile"); resp.setMessage("Success"); }
			 */
		else {

			/*
			 * String msg =
			 * "Welcome to eHealthSystem. You are registered successfully! Your UserId is "
			 * + regdModel.getMob() + " and password is User@123 ";
			 * 
			 */	
			String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
					+ resp.getBody() +" and Password is " + password
					+" By Team eHEalthSystem";
			
			String encodemsg = null;
			try {
				encodemsg = URLEncoder.encode(msg, "UTF-8");
			} catch (UnsupportedEncodingException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}

			try {
				CommonUsed.sendSMS(regdModel.getMob(), encodemsg);
			} catch (ClientProtocolException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			session.removeAttribute("registerProfileImg");
			session.removeAttribute("registerFile");
			resp.setMessage("Success");

		}
		logger.info("Method : addProfRegistration ends");

		return resp;
	}
	public String saveAllImage(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllImage starts");

		String imageName = null;

		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName = nowTime + ".jpg";
				} else {
					imageName = nowTime + "." + ext;
				}

			}

			Path path = Paths.get(env.getFileUploadEmployee() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;
	}
	/************************** profile picture upload ***************************/
	@PostMapping("/lab-technician-regd-add-details-upload-profileImage")
	public @ResponseBody JsonResponse<Object> uploadProfileImg(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : user uploadimage controller  starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("registerProfileImg", inputFile);

		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : user uploadimage controller ' ends");
		return response;
	}
	@PostMapping("/lab-technician-regd-add-details-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile1,
			HttpSession session) {
		logger.info("Method : user file controller  starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile1.getOriginalFilename());
			session.setAttribute("registerFile", inputFile1);

		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : user File controller ' ends");
		return response;
	}
}
