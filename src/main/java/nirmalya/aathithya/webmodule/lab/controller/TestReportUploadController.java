package nirmalya.aathithya.webmodule.lab.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.http.client.ClientProtocolException;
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

import nirmalya.aathithya.webmodule.common.pagination.DataTableRequest;
import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.customer.model.QuotationNewModel;
import nirmalya.aathithya.webmodule.lab.model.TestLabListModel;
import nirmalya.aathithya.webmodule.lab.model.TestReportModel;
import nirmalya.aathithya.webmodule.user.model.SpiroTestModel;

import nirmalya.aathithya.webmodule.util.ApiResponseMessage;

@Controller
@RequestMapping(value = { "lab/" })
public class TestReportUploadController {

	Logger logger = LoggerFactory.getLogger(TestReportUploadController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	@GetMapping("test-report")
	public String viewLabTestReport(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestReport starts");
		/*
		 * for test group
		 */
		try {
			DropDownModel[] group = restTemplate.getForObject(env.getLabUrl() + "testGroupNameTypeLists",
					DropDownModel[].class);
			List<DropDownModel> groupNameList = Arrays.asList(group);
			model.addAttribute("groupNameList", groupNameList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		/*
		 * for machine type test group
		 */

		try {
			DropDownModel[] group = restTemplate.getForObject(env.getLabUrl() + "testGroupNameMachineTypeLists",
					DropDownModel[].class);
			List<DropDownModel> groupNameMachineTypeList = Arrays.asList(group);
			model.addAttribute("groupNameMachineTypeList", groupNameMachineTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		/*
		 * machineTypeLists
		 */
		
		try {
			DropDownModel[] group = restTemplate.getForObject(env.getLabUrl() + "machineTypeList",
					DropDownModel[].class);
			List<DropDownModel> machineTypeList = Arrays.asList(group);
			model.addAttribute("machineTypeList", machineTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		
		
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("patId", userId);

		logger.info("Method : viewLabTestReport ends");
		return "lab/test-report-upload";
	}

	// get test report details

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/test-report-get-reportType" })
	public @ResponseBody JsonResponse<List<TestLabListModel>> getReportType(@RequestParam String id ,@RequestParam String macineType) {
		logger.info("Method : getReportType starts");

		List<String> myList = new ArrayList<String>(Arrays.asList(id.split(",")));

		
		
		List<TestLabListModel> testModelList = new ArrayList<TestLabListModel>();

		// List<LabTestReportModel> grpList = new ArrayList<LabTestReportModel>();
		JsonResponse<List<TestReportModel>> res = new JsonResponse<List<TestReportModel>>();
		JsonResponse<List<TestLabListModel>> res1 = new JsonResponse<List<TestLabListModel>>();
		try {

			for (String a : myList) {
				TestLabListModel testModel = new TestLabListModel();
				res = restTemplate.getForObject(env.getLabUrl() + "rest-getReportType?id=" + a + "&mType=" + macineType , JsonResponse.class);

				ObjectMapper mapper = new ObjectMapper();

				List<TestReportModel> customer = mapper.convertValue(res.getBody(),
						new TypeReference<List<TestReportModel>>() {
						});
				testModel.setObj(customer);

				// grpList.add(customer) ;
				testModelList.add(testModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		res1.setBody(testModelList);
		if (res1.getMessage() != null) {
			res1.setCode(res1.getMessage());
			res1.setMessage("Unsuccess");
		} else {
			res1.setMessage("success");
		}
		logger.info("Method : getReportType ends");
		return res1;
	}
	// save Test Report

	@SuppressWarnings({ "unchecked" })
	@PostMapping(value = "test-report-addLabTestReport")
	public @ResponseBody JsonResponse<Object> addLabTestReport(@RequestBody List<TestReportModel> testReport,
			HttpSession session) {
		logger.info("Method : addLabTestReport function starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.postForObject(env.getLabUrl() + "rest-addLabTestReport", testReport,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		String message = resp.getMessage();
		if (message != null && message != "") {
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : addLabTestReport function Ends");
		return resp;
	}


	// View Test Report
		@SuppressWarnings("unchecked")
		@GetMapping("test-report-viewLabTestReport")
		public @ResponseBody List<TestReportModel> viewLabTestReport(HttpSession session,@RequestParam Integer pageno) {

			logger.info("Method : viewLabTestReport starts");

			JsonResponse<List<TestReportModel>> response = new JsonResponse<List<TestReportModel>>();
			String userId = "";
			try {

				userId = (String) session.getAttribute("USER_ID");
				
				response = restTemplate.getForObject(env.getLabUrl() + "rest-viewLabTestReport?id=" + userId+ "&pageno=" + pageno, JsonResponse.class);

			} catch (

			RestClientException e) {
				e.printStackTrace();
			}
			
			ObjectMapper mapper = new ObjectMapper();

			List<TestReportModel> testReportModel = mapper.convertValue(response.getBody(),
					new TypeReference<List<TestReportModel>>() {
					});
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {
					
			}
			
			
			for (TestReportModel a : testReportModel) {
				if (a.getDate() != null && a.getDate() != "") {
					a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
				}
				
			}
			response.setBody(testReportModel);
			logger.info("Method : viewLabTestReport ends");
			return response.getBody();
		}
	/*
	 * send report sms
	 */
		/*
		 * send report sms
		 */
		/*
		 * send report sms
		 */
		@SuppressWarnings("unchecked")

		@GetMapping(value = { "/test-report-sendSms" })
		public @ResponseBody JsonResponse<Object> sendReportSms(@RequestParam String name, @RequestParam String mob,
				@RequestParam String id, @RequestParam String date) {
			logger.info("Method : sendReportSms starts");
			JsonResponse<Object> res = new JsonResponse<Object>();

			String[] nameList = name.split(",");

			String[] mobList = mob.split(",");

			String[] idList = id.split(",");

			String[] dateList = date.split(",");

			for (int i = 0; i < nameList.length; i++) {
				String Url = "https://ehealthsystem.com/user/view-patient-test-report-pdf-download?id=" + idList[i]
						+ "&id2=" + dateList[i];
//				String Url = "https://ehealthsystem.com/user/view-patient-test-report-pdf-download?id=" + idList[i]
//						+ "&id2=" + dateList[i];

				String msg = "Dear " + nameList[i] + ",\n" + "\n"
						+ "Your Report has been generated successfully! Download from link " + Url + "\n\n" + "Regards,\r\n"
						+ " By Team eHEalthSystem";
				String encodemsg = null;
				try {
					encodemsg = URLEncoder.encode(msg, "UTF-8");
				} catch (UnsupportedEncodingException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
				}
				Integer smsstatus = 0;
				try {
					smsstatus = CommonUsed.sendSMSS(mobList[i], encodemsg);
					// System.out.println("x in cs"+CommonUsed.sendSMS(mob, encodemsg));
				} catch (ClientProtocolException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				if (smsstatus == 200) {
					try {
						byte[] encodeByte1 = Base64.getDecoder().decode(idList[i].getBytes());

						String pid = (new String(encodeByte1));
						String status = "Yes";

						res = restTemplate.getForObject(env.getLabUrl() + "update-sms-status?id=" + pid + "&date="
								+ dateList[i] + "&status=" + status, JsonResponse.class);

					} catch (RestClientException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					if (res.getMessage() != "" && res.getMessage() != null) {
						res.setCode(res.getMessage());
						res.setMessage("Unsuccess");
					} else {
						res.setMessage("Success");

					}
				} else {
					res.setMessage("Unsuccess");
				}
			}

			logger.info("Method : sendReportSms ends");
			return res;
		}

	/************************************** start function for agGrid to get Patients list *****************************/
	@GetMapping("/test-report-viewLabTestReport-search")
	@ResponseBody List<TestReportModel> veiwSearchPatient(HttpSession session, Model model, @RequestParam String searchValue,@RequestParam Integer pageno){
		logger.info("Methos : veiwSearchPatient starts");
		List<TestReportModel> resp = new ArrayList<TestReportModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			TestReportModel [] patientArray = restTemplate.getForObject(env.getLabUrl() + "rest-veiwSearchPatient?id=" + userId+ "&pageno=" + pageno+"&searchValue="+searchValue, TestReportModel [] .class);
			resp = Arrays.asList(patientArray);
		}catch(RestClientException e){
			e.printStackTrace();
		}
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
				
		}
		
		for (TestReportModel a : resp) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}
			
		}
		logger.info("Methos : veiwSearchPatient ends" +resp);
		return resp;
	}
	
	//For dropdown MachineList 
	
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "test-report-getmachineTypeList" })
	public @ResponseBody JsonResponse<Object> getMachineTypeLists(@RequestParam String macineType) {
		logger.info("Method : getMachineTypeLists starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getLabUrl() + "rest-getMachineTypeLists?id=" + macineType,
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
		logger.info("Method : getMachineTypeLists ends");
		return res;

	}

	

	@SuppressWarnings("unchecked")
	@GetMapping("test-report-get-delete-interface")
	public @ResponseBody JsonResponse<Object> deleteintefaceData(Model model, HttpSession session,
			@RequestParam String tid, @RequestParam String tdate, @RequestParam String tname,
			@RequestParam String ttype, @RequestParam String result) {
		logger.info("Method : deleteintefaceData starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String[] idList = tid.split(",");

		String[] dateList = tdate.split(",");

		String[] nameList = tname.split(",");

		String[] typeList = ttype.split(",");

		String[] resultList = result.split(",");

		try {
			for (int i = 0; i < idList.length; i++) {
				logger.info("typeList" + typeList[i]);

				resp = restTemplate.getForObject(
						env.getLabUrl() + "rest-deleteintefaceData?tid=" + idList[i] + "&tdate=" + dateList[i]
								+ "&tname=" + nameList[i] + "&ttype=" + typeList[i] + "&result=" + resultList[i],
						JsonResponse.class);

			}
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
			resp.setCode("Unsuccess.This data can't be from interface");
		} else {
			resp.setMessage("Success");
			logger.info("resp===" + resp);
		}

		logger.info("Method : deleteintefaceData starts" + resp);
		return resp;
	}

	// View Test Result
	@SuppressWarnings("unchecked")
	@GetMapping("test-report-viewLabTestResult")
	public @ResponseBody List<TestReportModel> viewLabTestResult(HttpSession session, @RequestParam String id,
			@RequestParam String dt) {

		logger.info("Method : viewLabTestResult starts");

		JsonResponse<List<TestReportModel>> response = new JsonResponse<List<TestReportModel>>();

		String[] idList = id.split(",");

		String[] dateList = dt.split(",");

		try {

			for (int i = 0; i < idList.length; i++) {
				response = restTemplate.getForObject(
						env.getLabUrl() + "rest-viewLabTestResult?id=" + idList[i] + "&dt=" + dateList[i],
						JsonResponse.class);
			}
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		List<TestReportModel> testReportModel = mapper.convertValue(response.getBody(),
				new TypeReference<List<TestReportModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}

		for (TestReportModel a : testReportModel) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}

		}

		response.setBody(testReportModel);
		logger.info("Method : viewLabTestResult ends");
		return response.getBody();
	}
	
	// View Test Result
		@SuppressWarnings("unchecked")
		@GetMapping("test-report-viewTestResult-edit")
		public @ResponseBody JsonResponse<TestReportModel> editLabTestResult(HttpSession session, @RequestParam String id,
				@RequestParam String dt,@RequestParam String result,@RequestParam String type) {

			logger.info("Method : editLabTestResult starts");

			JsonResponse<TestReportModel> response = new JsonResponse<TestReportModel>();

			try {

					response = restTemplate.getForObject(
							env.getLabUrl() + "rest-editLabTestResult?id=" + id+ "&dt=" +dt+"&result="+result +"&type="+type,
							JsonResponse.class);
				
			} catch (

			RestClientException e) {
				e.printStackTrace();
			}

			ObjectMapper mapper = new ObjectMapper();

			TestReportModel testReportModel = mapper.convertValue(response.getBody(),
					new TypeReference<TestReportModel>() {
					});
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {

			}

			/*
			 * for (TestReportModel a : testReportModel) { if (a.getDate() != null &&
			 * a.getDate() != "") { a.setDate(DateFormatter.dateFormat(a.getDate(),
			 * dateFormat)); }
			 * 
			 * }
			 */
			response.setBody(testReportModel);
			if (response.getMessage() != "" && response.getMessage() != null) {
				response.setCode(response.getMessage());
				response.setMessage("Unsuccess");
			} else {
				response.setMessage("Success");
			}

			logger.info("Method : editLabTestResult ends"+response);
			return response;
		}

	@SuppressWarnings("unchecked")
	@PostMapping("/test-report-updateResultData")
	public @ResponseBody JsonResponse<Object> updateTestResultData(Model model, HttpSession session,

			@RequestBody TestReportModel testReportModel) {

		logger.info("Method : updateTestResultData starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
		}


		try {
			resp = restTemplate.postForObject(env.getLabUrl() + "rest-updateTestResultData", testReportModel,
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

		logger.info("Method : updateTestResultData ends"+resp);
		return resp;
	}
	

	//get nadi date 
	
			@SuppressWarnings("unchecked")

			@GetMapping(value = { "/test-report_nadidate" })
			public @ResponseBody JsonResponse<Object> getnadidateList(@RequestParam String id) {
				logger.info("Method : getnadidateList starts");
				JsonResponse<Object> res = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(env.getUserUrl() + "rest-getnadidateList?id=" + id, JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (res.getMessage() != null) {
					res.setCode(res.getMessage());
					res.setMessage("success");
				} else {
					res.setMessage("Unsuccess");
				}
				logger.info("Method : getnadidateList ends"+res);
				return res;

			}
			
			//spiro 
		    
		    @SuppressWarnings("unchecked")
			@GetMapping("test-report-view-spiro")
			public @ResponseBody JsonResponse<List<SpiroTestModel>> getspiroreport(HttpServletResponse response, Model model, HttpSession session,

					@RequestParam("id") String encodedParam1) {

				logger.info("Method : getspiroreport starts");
				logger.info("id"+encodedParam1);
			//	logger.info("id"+id1);
				
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

				String param1 = (new String(encodeByte1));
				
				List<SpiroTestModel> list = new ArrayList<SpiroTestModel>();
				JsonResponse<List<SpiroTestModel>> resp = new JsonResponse<List<SpiroTestModel>>();
				DataTableRequest tableRequest = new DataTableRequest();

				tableRequest.setParam1(param1);
				
				try {

					resp = restTemplate.getForObject(env.getUserUrl() + "rest-getSpiroTetailss?id=" + param1,
							JsonResponse.class);
				} catch (

						RestClientException e) {
							e.printStackTrace();
						}	
					ObjectMapper mapper = new ObjectMapper();

					List<SpiroTestModel> gatPatientdetails = mapper.convertValue(resp.getBody(),
							new TypeReference<List<SpiroTestModel>>() {
							});

					
					resp.setBody(gatPatientdetails);

					if(resp.getMessage().equals(ApiResponseMessage.DATA_FETCH_SUCCESS)) {
						resp.setMessage("Success");
					}else {
						resp.setMessage("Unsuccess");
					}
				logger.info("Method : getspiroreport ends"+resp);
				return resp;
			}
	
}
