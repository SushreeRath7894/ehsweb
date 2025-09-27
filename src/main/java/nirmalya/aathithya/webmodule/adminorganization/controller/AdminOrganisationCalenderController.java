package nirmalya.aathithya.webmodule.adminorganization.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Date;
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
import org.springframework.web.multipart.MultipartFile;

import nirmalya.aathithya.webmodule.adminorganization.model.AdminCalenderModel;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.doctor.model.DoctorProfileModel;
import nirmalya.aathithya.webmodule.dropdown.DropdownService;

@Controller
@RequestMapping(value = { "adminorganization/" })
public class AdminOrganisationCalenderController {
	Logger logger = LoggerFactory.getLogger(NewsAndMediaController.class);
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	@Autowired
	FileUpload fileUpload;
	@Autowired
	DropdownService dropdownService;
	
	@GetMapping("/admin-calender")
	public String adminCalender(Model model, HttpSession session) {
		logger.info("Method : newsAndMedia starts");
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);

			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : newsAndMedia ends");
		return "adminorganization/adminCalender";
	}
	
	// dropdown for state list on Organisation

		@SuppressWarnings("unchecked")

		@GetMapping(value = { "/admin-calender-statelist" })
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

		// dropdown for District list
		@SuppressWarnings("unchecked")
		@GetMapping(value = { "admin-calender-getDistList" })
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

		@GetMapping(value = { "admin-calender-getCityList" })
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

		@GetMapping(value = { "/admin-calender-daychange" })
		public @ResponseBody JsonResponse<Object> getDaychange(@RequestParam String date) {
			logger.info("Method : getDaychange starts"+date);
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				System.out.println("Date"+date);
				System.out.println(restTemplate.getForObject(env.getAdminorganizationUrl() + "getDaychanges?date=" + date,
						JsonResponse.class));
				res = restTemplate.getForObject(env.getAdminorganizationUrl() + "getDaychanges?date=" + date,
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
			logger.info("Method : getDaychange ends"+res);
			return res;

		}
		/*
		 * ADD FOR Admin Calender
		 */
		@SuppressWarnings("unchecked")
		@PostMapping("admin-calender-add")
		public @ResponseBody JsonResponse<Object> addAdminCalender(Model model, HttpSession session,@RequestBody AdminCalenderModel adminCalenderModel) {

			logger.info("Method : addAdminCalender starts");
			
			JsonResponse<Object> resp = new JsonResponse<Object>();
			String userId = "";
			String dateformat = "";
			try {
				dateformat = (String) (session).getAttribute("DATEFORMAT");
				
				if (adminCalenderModel.getDate() != null && adminCalenderModel.getDate() != "") {
					adminCalenderModel.setDate(DateFormatter.inputDateFormat(adminCalenderModel.getDate(), dateformat));
				}
				userId = (String) session.getAttribute("USER_ID");

			} catch (Exception e) {
				e.printStackTrace();
			}
			MultipartFile inputFile = (MultipartFile) session.getAttribute("quotationPFile");
			byte[] bytes;
			String imageName = null;

			if (inputFile != null) {
				try {
					bytes = inputFile.getBytes();
					String[] fileType = inputFile.getContentType().split("/");
					imageName = saveAllImage(bytes, fileType[1]);

					adminCalenderModel.setFileupload(imageName);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
			try {
				userId = (String) session.getAttribute("USER_ID");
				adminCalenderModel.setUserId(userId);
				resp = restTemplate.postForObject(env.getAdminorganizationUrl() + "rest-addAdminCalender", adminCalenderModel,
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
			logger.info("Method : addAdminCalender ends");
			return resp;
		}

		private String saveAllImage(byte[] imageBytes, String ext) {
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

				Path path = Paths.get(env.getAdminCalender() + imageName);
				if (imageBytes != null) {
					Files.write(path, imageBytes);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : saveAllImage ends"+imageName);
			return imageName;
			
		}
		
		@PostMapping("admin-calender-upload-file")
		public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
				HttpSession session) {
			logger.info("Method : uploadFile controller function 'post-mapping' starts");
			JsonResponse<Object> response = new JsonResponse<Object>();

			try {
				response.setMessage(inputFile.getOriginalFilename());
				session.setAttribute("quotationPFile", inputFile);

			} catch (RestClientException e) {
				e.printStackTrace();
			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : uploadFile controller function 'post-mapping' ends");
			return response;
		}
}
