package nirmalya.aathithya.webmodule.patient.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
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

import groovyjarjarpicocli.CommandLine.Model;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.FitnessVediosModel;


@Controller
@RequestMapping(value = { "user/" })
public class FitnessVediosController {
	Logger logger = LoggerFactory.getLogger(HealthTipsController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	
	@GetMapping("fitness-vedios")
	public String FitnessVedios(Model model, HttpSession session) {

		logger.info("Method : FitnessVedios starts");
		

		logger.info("Method : FitnessVedios ends");
		return "patient/fitness_vedios_admin";
	}
	
	@GetMapping("fitness-vedios-view")
	public @ResponseBody  List<FitnessVediosModel> FitnessVediosViews(Model model, HttpSession session) {

		logger.info("Method :FitnessVediosViews starts");

		JsonResponse<List<FitnessVediosModel>> resp = new JsonResponse<List<FitnessVediosModel>>();
		//String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-FitnessVediosViews" , JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<FitnessVediosModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<FitnessVediosModel>>() {
				});
		

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :FitnessVediosViews ends"+resp.getBody());

		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")
	@PostMapping("fitness-vedios-add")
	public @ResponseBody JsonResponse<Object> addFitnessVedios(Model model, HttpSession session,

			@RequestBody FitnessVediosModel model1) {

		logger.info("Method : addFitnessVedios starts"+model1);

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addFitnessVedios", model1,
					JsonResponse.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		if (resp.getCode() != "" && resp.getCode() != null) {
			//resp.setCode(resp.getMessage());
			resp.setCode("success");
		} else {
			resp.setCode("unsuccess");
		}
		logger.info("Method : addFitnessVedios ends"+resp);
		return resp;
	}
	
	@GetMapping("fitness-vedios-edit")
	public @ResponseBody  FitnessVediosModel FitnessVediosEdit(@RequestParam String id, HttpSession session) {

		logger.info("Method :FitnessVediosEdit starts  "+id);

		JsonResponse<FitnessVediosModel> resp = new JsonResponse<FitnessVediosModel>();
		//String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-FitnessVediosEdit?id=" +id , JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		FitnessVediosModel patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<FitnessVediosModel>() {
				});
		

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :FitnessVediosEdit ends"+resp.getBody());

		return resp.getBody();
	}


}
