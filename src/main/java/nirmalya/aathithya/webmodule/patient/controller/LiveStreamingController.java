package nirmalya.aathithya.webmodule.patient.controller;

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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.ImmunizationModel;
import nirmalya.aathithya.webmodule.patient.model.LiveStreamingModel;


	@Controller
	@RequestMapping(value = { "user/" })
	public class LiveStreamingController {
		Logger logger = LoggerFactory.getLogger(PatientController.class);

		@Autowired
		RestTemplate restTemplate;

		@Autowired
		EnvironmentVaribles env;
		
		@Autowired
		FileUpload fileUpload;
		
		/*
		 * Get Mapping for view-patient-insurance
		 */

		@GetMapping("live-streaming")
		public String LiveStreaming(Model model, HttpSession session) {

			logger.info("Method : LiveStreaming starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getcontentList", JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();
				
				List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(),
						new TypeReference<List<DropDownModel>>() {
						});
				model.addAttribute("contentList", noticelists);
			} catch (RestClientException e) {
				e.printStackTrace();
			}

			logger.info("Method : LiveStreaming ends");
			return "patient/live_stream";
		}
		
		/*
		 * addLiveStream
		 */
		@SuppressWarnings("unchecked")
		@PostMapping("live-streaming-add")
		public @ResponseBody JsonResponse<Object> addLiveStream(Model model, HttpSession session,

				@RequestBody LiveStreamingModel LiveStreamingModel) {

			logger.info("Method : addLiveStream starts"+LiveStreamingModel);

			JsonResponse<Object> resp = new JsonResponse<Object>();
			String userId = "";
			String orgName = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				LiveStreamingModel.setCreatedBy(userId);
				resp = restTemplate.postForObject(env.getUserUrl() + "rest-addLiveStreamingData", LiveStreamingModel,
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
			logger.info("Method : addLiveStream ends"+resp);
			return resp;
		}
		
		/*
		 * getLiveStreamingData
		 */

		@SuppressWarnings("unchecked")
		@GetMapping("live-streaming-view")
		public @ResponseBody List<LiveStreamingModel> getLiveStreamingData(HttpSession session) {

			logger.info("Method :getLiveStreamingData starts");

			JsonResponse<List<LiveStreamingModel>> resp = new JsonResponse<List<LiveStreamingModel>>();
			//List<DropDownModel> resp1 = new ArrayList<DropDownModel>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-getLiveStreamingData?id=" + userId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<LiveStreamingModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<LiveStreamingModel>>() {
					});
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {

			}
			for (LiveStreamingModel a : patientHistoryModel) {

				if (a.getStreamStartDate() != null && a.getStreamStartDate() != "") {
					a.setStreamStartDate(DateFormatter.dateFormat(a.getStreamStartDate(), dateFormat));
				}
				if (a.getStreamEndDate() != null && a.getStreamEndDate() != "") {
					a.setStreamEndDate(DateFormatter.dateFormat(a.getStreamEndDate(), dateFormat));
				}

			}

			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getLiveStreamingData ends"+resp.getBody());

			return resp.getBody();
		}	
		/*
		 * getLiveStreamingData
		 */

		@SuppressWarnings("unchecked")
		@GetMapping("live-streaming-edit")
		public @ResponseBody List<LiveStreamingModel> editLiveStreamingData(@RequestParam String id,HttpSession session) {

			logger.info("Method :getLiveStreamingData starts");

			JsonResponse<List<LiveStreamingModel>> resp = new JsonResponse<List<LiveStreamingModel>>();
			//List<DropDownModel> resp1 = new ArrayList<DropDownModel>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getUserUrl() + "rest-editLiveStreamingData?userId=" + userId + "&id=" + id, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<LiveStreamingModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<LiveStreamingModel>>() {
					});
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {

			}
			for (LiveStreamingModel a : patientHistoryModel) {

				if (a.getStreamStartDate() != null && a.getStreamStartDate() != "") {
					a.setStreamStartDate(DateFormatter.dateFormat(a.getStreamStartDate(), dateFormat));
				}
				if (a.getStreamEndDate() != null && a.getStreamEndDate() != "") {
					a.setStreamEndDate(DateFormatter.dateFormat(a.getStreamEndDate(), dateFormat));
				}

			}

			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getLiveStreamingData ends"+resp.getBody());

			return resp.getBody();
		}	
		
}
