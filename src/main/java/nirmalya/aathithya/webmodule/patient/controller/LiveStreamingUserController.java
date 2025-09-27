package nirmalya.aathithya.webmodule.patient.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.LiveStreamingModel;

@Controller
@RequestMapping(value = { "user/" })
public class LiveStreamingUserController {
		Logger logger = LoggerFactory.getLogger(PatientController.class);

		@Autowired
		RestTemplate restTemplate;

		@Autowired
		EnvironmentVaribles env;
		
		
		/*
		 * Get Mapping for view-patient-insurance
		 */

		@GetMapping("user-live-streaming")
		public String LiveStreaming(Model model, HttpSession session) {

			logger.info("Method : LiveStreaming starts");

			logger.info("Method : LiveStreaming ends");
			return "patient/live_stream_user";
		}
		/*
		 * getLiveStreamingData
		 */

		@SuppressWarnings("unchecked")
		@GetMapping("user-live-streaming-view")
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
}
