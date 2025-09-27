package nirmalya.aathithya.webmodule.lab.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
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
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.pagination.DataTableRequest;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.doctor.model.DoctorProfileModel;
import nirmalya.aathithya.webmodule.lab.model.HealthCheckUpModel;
import nirmalya.aathithya.webmodule.lab.model.StressQuantifierModel;
import nirmalya.aathithya.webmodule.user.model.SpiroTestModel;
import nirmalya.aathithya.webmodule.util.ApiResponseMessage;

@Controller
@RequestMapping(value = { "lab/" })
public class StressQuantifierController {
	Logger logger = LoggerFactory.getLogger(StressQuantifierController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	/*
	 * Get Mapping for manage test
	 */

	@GetMapping("test-stress-quantification")
	public String StressQuantifier(Model model, HttpSession session) {

		logger.info("Method : StressQuantifier starts");

		logger.info("Method : StressQuantifier ends");
		return "lab/view-stress-quantifier";
	}
	/*
	 * UHID No autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "test-stress-quantification-autosearch" })
	public @ResponseBody JsonResponse<HealthCheckUpModel> getUhidNoAutoSearchList(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getUhidNoAutoSearchList starts");
		JsonResponse<HealthCheckUpModel> res = new JsonResponse<HealthCheckUpModel>();

		try {
			res = restTemplate.getForObject(env.getLabUrl() + "rest-getUhidNoAutoSearchList?id=" + searchValue,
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
		logger.info("Method : getUhidNoAutoSearchList ends"+res);
		return res;
	}
	
	
	@PostMapping("test-stress-quantification-upload-file")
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
	
	/*
	 * ADD FOR DOCTOR PROFILE
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("test-stress-quantification-add")
	public @ResponseBody JsonResponse<Object> addquantification(Model model, HttpSession session,

			@RequestBody StressQuantifierModel doctorProfileModel) {

		logger.info("Method : addquantification starts"+doctorProfileModel);
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		String dateFormat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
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

				doctorProfileModel.setFile(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		System.out.println("aaaaa----------"+doctorProfileModel);

		try {
			resp = restTemplate.postForObject(env.getLabUrl() + "rest-addStressQuantifier", doctorProfileModel,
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

		logger.info("Method : addquantification ends");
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

			Path path = Paths.get(env.getStressUrl() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;
		
	}
		
		
		
		//spiro 
	    
	    @SuppressWarnings("unchecked")
		@GetMapping("test-stress-quantification-view")
		public @ResponseBody List<StressQuantifierModel> getspiroreport(HttpServletResponse response, Model model, HttpSession session) {

			logger.info("Method : getspiroreport starts");
			
		//	logger.info("id"+id1);
		
			
			JsonResponse<List<StressQuantifierModel>> resp = new JsonResponse<List<StressQuantifierModel>>();
			
			try {

				resp = restTemplate.getForObject(env.getApiUrl() + "rest-getStressQuantifierView",
						JsonResponse.class);
			} catch (

					RestClientException e) {
						e.printStackTrace();
					}	
				ObjectMapper mapper = new ObjectMapper();

				List<StressQuantifierModel> gatPatientdetails = mapper.convertValue(resp.getBody(),
						new TypeReference<List<StressQuantifierModel>>() {
						});

				
				resp.setBody(gatPatientdetails);

				
			logger.info("Method : getspiroreport ends"+resp.getBody());
			return resp.getBody();
		}
}
