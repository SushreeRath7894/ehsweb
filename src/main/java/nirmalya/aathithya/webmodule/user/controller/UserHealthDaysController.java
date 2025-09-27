package nirmalya.aathithya.webmodule.user.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.HealthTipsModel;
import nirmalya.aathithya.webmodule.user.model.UserHealthDaysModel;

@Controller
@RequestMapping(value = { "user/" })
public class UserHealthDaysController {
	Logger logger = LoggerFactory.getLogger(UserHealthDaysController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@Autowired
	FileUpload fileUpload;

	@GetMapping("healthdays")
	public String HealthDays(Model model, HttpSession session) {

		logger.info("Method : HealthDays starts");
		

		logger.info("Method : HealthDays ends");
		return "user/healthdays.html";
	}
	
	/*
	 * save image
	 */
	
	@PostMapping("healthdays-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");
		System.out.println("MultipartFile"+inputFile);
		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("file", inputFile);

			logger.info(" addHealthTips -------------"+session.getAttribute("file"));
			
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.info("Method : uploadFile controller function 'post-mapping' ends");
		System.out.println("img"+response);
		return response;
	}
	
	// Image Save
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

			Path path = Paths.get(env.getDocumentUpload() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;
		
	}

	/*
	 * addHealthTips
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("healthdays-add")
	public @ResponseBody JsonResponse<Object> addHealthDays(Model model, HttpSession session,

			@RequestBody UserHealthDaysModel model1) {

		logger.info("Method : addHealthDays starts"+model1);

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		MultipartFile inputFile = (MultipartFile) session.getAttribute("file");
		logger.info(" addHealthTips -------------"+session.getAttribute("file"));
		byte[] bytes;
		String imageName = null;

		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);

				model1.setAttachment(imageName);
				logger.info("aaaaaaaaaaaaaaaaa----------"+ model1.getAttachment());
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}

		try {
			userId = (String) session.getAttribute("USER_ID");
			model1.setCreatedBy(userId);
			resp = restTemplate.postForObject(env.getApiUrl() + "rest-addHealthDays", model1,
					JsonResponse.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		if (resp.getCode() != "" && resp.getCode() != null) {
			//resp.setCode(resp.getMessage());
			resp.setCode("success");
			session.removeAttribute("file");
		} else {
			resp.setCode("unsuccess");
		}
		logger.info("Method : addHealthDays ends"+resp);
		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	@GetMapping("healthdays-view")
	public @ResponseBody List<UserHealthDaysModel> getHealthDaysData(HttpSession session) {

		logger.info("Method :getHealthDaysData starts");

		JsonResponse<List<UserHealthDaysModel>> resp = new JsonResponse<List<UserHealthDaysModel>>();
		//String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getApiUrl() + "rest-get-health-days-data" , JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<UserHealthDaysModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<UserHealthDaysModel>>() {
				});
		

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getHealthDaysData ends"+resp.getBody());

		return resp.getBody();
	}	
	
	
	@SuppressWarnings("unchecked")
	@GetMapping("healthdays-edit")
	public @ResponseBody List<UserHealthDaysModel> editHealthTipsData(@RequestParam String id,HttpSession session) {

		logger.info("Method :editHealthTipsData starts");

		JsonResponse<List<UserHealthDaysModel>> resp = new JsonResponse<List<UserHealthDaysModel>>();
		//List<DropDownModel> resp1 = new ArrayList<DropDownModel>();
		try {
			resp = restTemplate.getForObject(env.getApiUrl() + "rest-editHealthDaysData?id=" + id, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<UserHealthDaysModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<UserHealthDaysModel>>() {
				});
		
	

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :editHealthTipsData ends"+resp.getBody());

		return resp.getBody();
	}
	
	
}
