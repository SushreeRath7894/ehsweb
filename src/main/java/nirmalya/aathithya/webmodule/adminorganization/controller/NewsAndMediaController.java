package nirmalya.aathithya.webmodule.adminorganization.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.adminorganization.model.AdminModel;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.dropdown.DropdownService;
import nirmalya.aathithya.webmodule.util.ApiResponseMessage;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;

@Controller
@RequestMapping(value = { "adminorganization/" })
public class NewsAndMediaController {
	Logger logger = LoggerFactory.getLogger(NewsAndMediaController.class);
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	@Autowired
	FileUpload fileUpload;
	@Autowired
	DropdownService dropdownService;

	@GetMapping("/news-and-media")
	public String newsAndMedia(Model model, HttpSession session) {
		logger.info("Method : newsAndMedia starts");
		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);

			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : newsAndMedia ends");
		return "adminorganization/news-and-media";
	}
	// dropdown for state list on Organisation

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/news-and-media-statelist" })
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
	@GetMapping(value = { "news-and-media-getDistList" })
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

	@GetMapping(value = { "news-and-media-getCityList" })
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
	/*
	 * save file
	 */

	@PostMapping("news-and-media-multipart")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");
		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("mediaData", inputFile);
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : uploadFile controller function 'post-mapping' ends");
		return response;
	}
	@SuppressWarnings({ "unchecked", "unused" })
	@PostMapping(value = { "news-and-media-save" })
	public @ResponseBody JsonResponse<Object> postnewsAndMedia(@RequestBody AdminModel apiAdminModel, HttpSession session,
			Model model) {
		logger.info("Method : postnewsAndMedia starts");
		MultipartFile multipartFile = (MultipartFile) session.getAttribute("mediaData");
		String fileName = null;
		if (!Util.isNull(multipartFile)) {
			byte[] bytes = null;
			try {
				bytes = multipartFile.getBytes();
				apiAdminModel.setBytes(bytes);
			} catch (IOException e) {
				logger.error(e.getMessage());
			}
		}
		apiAdminModel.setFileName(fileName);
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.postForObject(env.getApiUrl() + "post-data-for-news-media-web", apiAdminModel,
					JsonResponse.class);
		}
		catch (RestClientException e) {
			logger.info("Data not saved:" +e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();
		AdminModel adminModel1 = mapper.convertValue(res.getBody(), new TypeReference<List<AdminModel>>() {
		});
		res.setMessage("Success");
		logger.info("Method :  add Medical Upload Ends");
		return res;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("news-and-media-view")
	public @ResponseBody JsonResponse<List<AdminModel>> getMediaList( HttpSession session){
		logger.info("Method :  getMediaList starts");
		List<AdminModel> list = new ArrayList<AdminModel>();
		JsonResponse<List<AdminModel>> resp = new JsonResponse<List<AdminModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getApiUrl()+"get-news-media-details-api?patid=" +userId, JsonResponse.class);
		}catch(Exception e){
			logger.info(e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();
		list = mapper.convertValue(resp.getBody(), new TypeReference<List<AdminModel>>(){});
		resp.setBody(list);
		if(resp.getMessage().equals(ApiResponseMessage.DATA_FETCH_SUCCESS)) {
			resp.setMessage("Success");
		}else {
			resp.setMessage("Unsuccess");
		}
		logger.info("Method :  getMediaList ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("news-and-media-delete")
	public @ResponseBody JsonResponse<List<Object>> deleteNews(@RequestParam String id){
		logger.info("Method :  deleteNews starts");
		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();
		try {
			resp = restTemplate.getForObject(env.getApiUrl()+"delete-news-media-details-api?id="+id, JsonResponse.class);
		}catch(Exception e){
			logger.info(e.getMessage());
		}
		if(resp.getMessage().equals(ApiResponseMessage.UPDATED_SUCCESSFULLY)) {
			resp.setMessage("Success");
		}else {
			resp.setMessage("Unsuccess");
		}
		logger.info("Method :  deleteNews ends");
		return resp;
	}
}