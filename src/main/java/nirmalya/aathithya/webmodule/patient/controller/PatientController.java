package nirmalya.aathithya.webmodule.patient.controller;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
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
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import nirmalya.aathithya.webmodule.common.pagination.DataTableRequest;
import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.employee.model.ScheduleManagementModel;
import nirmalya.aathithya.webmodule.notice.model.IntiateNoticeModel;
import nirmalya.aathithya.webmodule.patient.model.ImmunizationModel;
import nirmalya.aathithya.webmodule.patient.model.InsuranceModel;
import nirmalya.aathithya.webmodule.patient.model.LabTestReportModel;
import nirmalya.aathithya.webmodule.patient.model.LifeStyleHistoryModel;
import nirmalya.aathithya.webmodule.patient.model.LoginDetailsModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;
import nirmalya.aathithya.webmodule.patient.model.PatientHistoryModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicationModel;
import nirmalya.aathithya.webmodule.patient.model.TreatmentTrackerModel;
import nirmalya.aathithya.webmodule.user.model.SpiroTestModel;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.GetJwtToken;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;
import nirmalya.aathithya.webmodule.util.ApiResponseMessage;

@Controller
@RequestMapping(value = { "user/" })
public class PatientController {
	Logger logger = LoggerFactory.getLogger(PatientController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	@Autowired
	PasswordEncoder passEncoder;
	
	@Autowired
	PasswordEncoder passwordEncoder;


	@Autowired
	GetJwtToken getJwtToken;
	/*
	 * Get Mapping for view-my-dashboard
	 */
	/*
	 * @GetMapping("view-my-dashboard") public String viewMyDashboard(Model model,
	 * HttpSession session) {
	 * 
	 * logger.info("Method : viewMyDashboard starts");
	 * 
	 * 
	 * logger.info("Method : viewMyDashboard ends"); return
	 * "patient/patientDashboard"; }
	 */

	/*
	 * Get Mapping for view-patient-hospital-bill
	 */

	@GetMapping("view-patient-hospital-bill")
	public String viewPatientHospitalBill(Model model, HttpSession session) {

		logger.info("Method : viewPatientHospitalBill starts");

		// drop down for employee list
		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getempLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("emplists", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getdeptLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("deptList", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : viewPatientHospitalBill ends");
		return "patient/patientHospitalBill";
	}

	/*
	 * Get Mapping for view-patient-consultation
	 */

	@GetMapping("book-appointment")
	public String bookAppointment(Model model, HttpSession session) {
		logger.info("Method : bookAppointment starts");
		logger.info("Method : bookAppointment ends");
		return "patient/bookAppointment";
	}

	/*
	 * Get Mapping for view-patient-details
	 */

	@GetMapping("view-patient-details")
	public String viewPatientDetails(Model model, HttpSession session) {
		logger.info("Method : viewPatientDetails starts");
		// drop down for country list
		/*
		 * try { DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() +
		 * "rest-getCountryListsss", DropDownModel[].class); List<DropDownModel>
		 * countryList = Arrays.asList(country); model.addAttribute("countryList",
		 * countryList); System.out.println("countryList"+countryList); } catch
		 * (RestClientException e) { e.printStackTrace(); }
		 */

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allerName-list",
					DropDownModel[].class);
			List<DropDownModel> alernameList = Arrays.asList(allerName);

			model.addAttribute("alernameList", alernameList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allertype-list",
					DropDownModel[].class);
			List<DropDownModel> alertypeList = Arrays.asList(allerName);

			model.addAttribute("alertypeList", alertypeList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-bname-list",
					DropDownModel[].class);
			List<DropDownModel> bioMedicalList = Arrays.asList(allerName);

			model.addAttribute("bioMedicalList", bioMedicalList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		logger.info("Method : viewPatientDetails ends");
		return "patient/patientDetails";
	}

	/*
	 * Get Mapping for view-patient-details
	 */

	@GetMapping("view-patient-history")
	public String viewPatientHistory(Model model, HttpSession session) {
		logger.info("Method : viewPatientHistory starts");
		logger.info("Method : viewPatientHistory ends");
		return "patient/view-patient-history";
	}

	/*
	 * Get Mapping for view-patient-family-details
	 */

	/*
	 * @GetMapping("view-patient-family-details") public String
	 * viewPatientFaimilyDetails(Model model, HttpSession session) {
	 * logger.info("Method : viewPatientFaimilyDetails starts");
	 * logger.info("Method : viewPatientFaimilyDetails ends"); return
	 * "patient/patientFamilyDtls"; }
	 */
	/*
	 * 
	 * Get Mapping for patient immunization
	 * 
	 * @GetMapping("view-patient-immunization") public String
	 * viewPatientImmunization(Model model, HttpSession session) {
	 * logger.info("Method : viewPatientImmunization starts");
	 * 
	 * // drop down for Immunization Type try { DropDownModel[] immuType =
	 * restTemplate.getForObject(env.getUserUrl() + "getImmunizationTypeList",
	 * DropDownModel[].class); List<DropDownModel> immunizationTypeList =
	 * Arrays.asList(immuType); model.addAttribute("immunizationTypeList",
	 * immunizationTypeList); } catch (RestClientException e) { e.printStackTrace();
	 * } String userId = "";
	 * 
	 * try { userId = (String) session.getAttribute("USER_ID"); } catch (Exception
	 * e) { e.printStackTrace(); } model.addAttribute("patId", userId);
	 * 
	 * logger.info("Method : viewPatientImmunization ends"); return
	 * "patient/patientImmunization"; }
	 * 
	 * 
	 * View patient immunization
	 * 
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-patient-immunization-viewDetails") public @ResponseBody
	 * List<ImmunizationModel> viewPatientImmunizThroughAjax(@RequestParam
	 * BigInteger id, HttpSession session, Model model) {
	 * 
	 * logger.info("Method : viewPatientImmunizThroughAjax starts");
	 * 
	 * JsonResponse<List<ImmunizationModel>> resp = new
	 * JsonResponse<List<ImmunizationModel>>();
	 * 
	 * try { resp = restTemplate.getForObject(env.getUserUrl() +
	 * "rest-viewImmunization?id=" + id, JsonResponse.class); } catch
	 * (RestClientException e) { e.printStackTrace(); }
	 * 
	 * logger.info("Method : viewPatientImmunizThroughAjax ends"); return
	 * resp.getBody(); }
	 * 
	 * 
	 * View view-patient-immunization-view-Throughajax
	 * 
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-patient-immunization-view-Throughajax")
	 * public @ResponseBody List<IntiateNoticeModel> viewPatientImmunizThroughAjax()
	 * {
	 * 
	 * logger.info("Method : viewPatientImmunizThroughAjax starts");
	 * 
	 * JsonResponse<List<IntiateNoticeModel>> resp = new
	 * JsonResponse<List<IntiateNoticeModel>>();
	 * 
	 * try { resp = restTemplate.getForObject(env.getNotice() +
	 * "rest-viewNoticeinitiate", JsonResponse.class); } catch (RestClientException
	 * e) { e.printStackTrace(); }
	 * 
	 * logger.info("Method : viewPatientImmunizThroughAjax ends"); return
	 * resp.getBody(); }
	 * 
	 */

	/*
	 * Get Mapping for view-patient-treatment-tracker
	 */

	// @GetMapping("view-patient-medication")
	// public String viewPatientMedication(Model model, HttpSession session) {
	// logger.info("Method : viewPatientMedication ends");
	// return "patient/view-patient-medication";
	// }

	/*
	 * Get Mapping for view-patient-medical-data-upload
	 */

	/*
	 * @GetMapping("view-patient-medical-data-upload") public String
	 * viewPatientMedicalUpload(Model model, HttpSession session) {
	 * logger.info("Method : viewPatientMedicalUpload starts");
	 * logger.info("Method : viewPatientMedicalUpload ends"); return
	 * "patient/patientMedicalUpload"; }
	 */

	/*
	 * Get Mapping for view-patient-login-details
	 */

	@GetMapping("view-patient-login-details")
	public String viewPatientLoginDetails(Model model, HttpSession session) {
		logger.info("Method : viewPatientLoginDetails starts");
		logger.info("Method : viewPatientLoginDetails ends");
		return "patient/patientLoginDetails";
	}

	/*
	 * Get Mapping for view-patient-export-emr
	 */

	@GetMapping("view-patient-export-emr")
	public String viewPatientExportEmr(Model model, HttpSession session) {
		logger.info("Method : viewPatientExportEmr starts");
		logger.info("Method : viewPatientExportEmr ends");
		return "patient/patientExportEMR";
	}

	/*
	 * Get Mapping for notice page '/view-my-account'
	 */

	@GetMapping("my-account")
	public String viewMyAccount(Model model, HttpSession session) {

		logger.info("Method : viewMyAccount starts");

		
		logger.info("Method : viewMyAccount ends");
		return "patient/myAccount";
	}

	/*
	 * /view-my-patient profile' by Manmayee
	 */

	@GetMapping("my-profile")
	public String viewMyProfile(Model model, HttpSession session) {

		logger.info("Method : viewMyProfile starts");

		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists-rest",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-erelation-list",
					DropDownModel[].class);
			List<DropDownModel> erelationList = Arrays.asList(allerName);

			model.addAttribute("erelationList", erelationList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-speciality-list",
					DropDownModel[].class);
			List<DropDownModel> specialityList = Arrays.asList(allerName);

			model.addAttribute("specialityList", specialityList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			DropDownModel[] Gender = restTemplate.getForObject(env.getUserUrl() + "getgenderListnew",
					DropDownModel[].class);
			List<DropDownModel> genderTypeList = Arrays.asList(Gender);

			model.addAttribute("genderTypeList", genderTypeList);
		} catch (RestClientException e) {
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
		try {
			DropDownModel[] BloodGroup = restTemplate.getForObject(env.getUserUrl() + "getbloodgroupListnew",
					DropDownModel[].class);
			List<DropDownModel> bloodgroupList = Arrays.asList(BloodGroup);

			model.addAttribute("bloodgroupList", bloodgroupList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] MaritalStatus = restTemplate.getForObject(env.getUserUrl() + "getmaritalstatusListnew",
					DropDownModel[].class);
			List<DropDownModel> maritalstatusList = Arrays.asList(MaritalStatus);

			model.addAttribute("maritalstatusList", maritalstatusList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		// drop down for Title list
		try {
			DropDownModel[] title = restTemplate.getForObject(env.getUserUrl() + "geTitleLists", DropDownModel[].class);
			List<DropDownModel> tittleList = Arrays.asList(title);
			model.addAttribute("tittleList", tittleList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewMyProfile ends");
		return "patient/view-patient-profile";
	}

	/*
	 * Get Mapping for view-patient-details
	 */

	// @GetMapping("/view-patient-consultation")
	// public String viewPatientConsultation(Model model, HttpSession session) {
	// logger.info("Method : viewPatientConsultation starts");
	//
	// try {
	// DropDownModel[] dropDownModel =
	// restTemplate.getForObject(env.getEmployeeUrl() + "get-department",
	// DropDownModel[].class);
	// List<DropDownModel> departmentList = Arrays.asList(dropDownModel);
	// model.addAttribute("departmentList", departmentList);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// DropDownModel[] dropDownModel =
	// restTemplate.getForObject(env.getEmployeeUrl() + "get-schedule",
	// DropDownModel[].class);
	// List<DropDownModel> scheduleList = Arrays.asList(dropDownModel);
	// model.addAttribute("scheduleList", scheduleList);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// DropDownModel[] dropDownModel =
	// restTemplate.getForObject(env.getEmployeeUrl() + "get-section",
	// DropDownModel[].class);
	// List<DropDownModel> sectionList = Arrays.asList(dropDownModel);
	// model.addAttribute("sectionList", sectionList);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// DropDownModel[] dropDownModel =
	// restTemplate.getForObject(env.getEmployeeUrl() + "get-shift",
	// DropDownModel[].class);
	// List<DropDownModel> shiftList = Arrays.asList(dropDownModel);
	// model.addAttribute("shiftList", shiftList);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// DropDownModel[] dropDownModel =
	// restTemplate.getForObject(env.getEmployeeUrl() + "get-employee",
	// DropDownModel[].class);
	// List<DropDownModel> employeeList = Arrays.asList(dropDownModel);
	// model.addAttribute("employeeList", employeeList);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// logger.info("Method : schedule ends");
	// return "patient/patientConsultation";
	// }

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-consultation-view-employee")
	public @ResponseBody List<ScheduleManagementModel> viewSchedule(Model model, HttpSession session) {
		logger.info("Method : viewSchedule starts");

		JsonResponse<List<ScheduleManagementModel>> jsonResponse = new JsonResponse<List<ScheduleManagementModel>>();

		try {

			jsonResponse = restTemplate.getForObject(env.getEmployeeUrl() + "schedule-management-employee",
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();

			List<ScheduleManagementModel> addreq = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<ScheduleManagementModel>>() {
					});

			String dateFormat = (String) (session).getAttribute("DATEFORMAT");

			for (ScheduleManagementModel m : addreq) {

				if (m.getFromDate() != null && m.getFromDate() != "") {
					m.setFromDate(DateFormatter.dateFormat(m.getFromDate(), dateFormat));
				}

				if (m.getToDate() != null && m.getToDate() != "") {
					m.setToDate(DateFormatter.dateFormat(m.getToDate(), dateFormat));
				}

				if (m.getCreatedOn() != null && m.getCreatedOn() != "") {
					m.setCreatedOn(DateFormatter.dateFormat(m.getCreatedOn(), dateFormat));
				}
			}

			jsonResponse.setBody(addreq);

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method ; viewSchedule ends");

		return jsonResponse.getBody();
	}

	/*
	 * patient img
	 */
	@PostMapping("view-patient-details-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("ProfileImg", inputFile);

		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : uploadFile controller function 'post-mapping' ends");
		return response;
	}

	@SuppressWarnings("unused")
	private String saveAllImageString(byte[] imageBytes, String ext) {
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

	@PostMapping("view-patient-details-delete-file")
	public @ResponseBody JsonResponse<Object> deleteFile(HttpSession session) {
		logger.info("Method : deleteFile controller function 'post-mapping' starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			session.removeAttribute("quotationPFile");
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : deleteFile controller function 'post-mapping' ends");
		return response;
	}

	/******************* * Patient Profile **************************************/
	/*
	 * view patient information
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-details-edit")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editpatientnew(Model model, HttpSession session) {

		logger.info("Method : editpatientnew starts");

		JsonResponse<PatientDetailsNewModel> jsonResponse = new JsonResponse<PatientDetailsNewModel>();
		String userId = "";
		String dateFormat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "editpatientnew?id=" + userId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			PatientDetailsNewModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<PatientDetailsNewModel>() {
					});
			String profile = null;
			if (customerNewModel.getFileDetails() != null && customerNewModel.getFileDetails() != ""
					&& !customerNewModel.getFileDetails().equals("null")) {

				profile = env.getBaseURL() + "document/profile/" + customerNewModel.getFileDetails();
				customerNewModel.setFileDetails(profile);
			}
			
			jsonResponse.setBody(customerNewModel);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editpatientnew ends");
		return jsonResponse;
	}

	/*
	 * view emergency contact
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-edit-emercontact")
	public @ResponseBody List<PatientDetailsNewModel> editpatientemercontactnew(HttpSession session) {

		logger.info("Method :editpatientemercontactnew starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "patientemercontactnew?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :editpatientemercontactnew ends");
		return resp.getBody();
	}

	/*
	 * view family doctor
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-edit-famdoc")
	public @ResponseBody List<PatientDetailsNewModel> editpatientfamdocnew(HttpSession session) {

		logger.info("Method :editpatientfamdocnew starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "editpatientfamdocnew?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editpatientfamdocnew ends");
		return resp.getBody();
	}

	/*
	 * edit emergency contact
	 * 
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-details-emercontact-edit")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editEmergencyContactNew(Model model,
			@RequestParam String eId, HttpSession session) {

		logger.info("Method : editEmergencyContactNew starts");

		JsonResponse<PatientDetailsNewModel> jsonResponse = new JsonResponse<PatientDetailsNewModel>();
		try {
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "editEmergencyContactNew?id=" + eId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			PatientDetailsNewModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<PatientDetailsNewModel>() {

					});

			jsonResponse.setBody(customerNewModel);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editEmergencyContactNew ends");
		return jsonResponse;
	}

	/*
	 * view vital sign
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-details-edit-vitalsign")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editpatientvitalsignnew(Model model,
			HttpSession session) {

		logger.info("Method : editpatientvitalsignnew starts");

		JsonResponse<PatientDetailsNewModel> jsonResponse = new JsonResponse<PatientDetailsNewModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "editpatientvitalsignnew?id=" + userId,
					JsonResponse.class);

			/*
			 * ObjectMapper mapper = new ObjectMapper(); PatientDetailsNewModel
			 * customerNewModel = mapper.convertValue(jsonResponse.getBody(), new
			 * TypeReference<PatientDetailsNewModel>() { });
			 * 
			 * 
			 * if (customerNewModel.getTempCs() != null) { Double fh =
			 * (customerNewModel.getTempCs() * (9 / 5)) + 32;
			 * customerNewModel.setTempFah(fh); }
			 * 
			 * 
			 * jsonResponse.setBody(customerNewModel);
			 */
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}
		logger.info("Method : editpatientvitalsignnew ends");
		return jsonResponse;
	}

	/*
	 * Allergy Save
	 * 
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-alergy-save")
	public @ResponseBody JsonResponse<Object> savedpatallergy(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savedpatallergy starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "savedpatallergy", patientDetailsNewModel,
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
		logger.info("Method : saveemercontactdetails starts");
		return resp;
	}

	/*
	 * VIEW alergy
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-alergy-through-ajax")
	public @ResponseBody List<PatientDetailsNewModel> getallergynewview(HttpSession session) {

		logger.info("Method :getallergynewview starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getallergynewview?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getallergynewview ends");
		return resp.getBody();
	}
	/*
	 * VIEW biomedical
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-biomedical-through-ajax")
	public @ResponseBody List<PatientDetailsNewModel> getbiomedicalnewview(HttpSession session) {

		logger.info("Method :getbiomedicalnewview starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		String userId = "";
		

		try {
			userId = (String) session.getAttribute("USER_ID");

			
			resp = restTemplate.getForObject(env.getUserUrl() + "getbiomedicalnewview?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getbiomedicalnewview ends");
		return resp.getBody();
	}

	/*
	 * Save Biomedical
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-biomedical-save")
	public @ResponseBody JsonResponse<Object> savebiomedical(@RequestBody PatientDetailsNewModel patientDetailsNewModel,
			HttpSession session) {
		logger.info("Method : savebiomedical starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";
		String dateformat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateformat = (String) (session).getAttribute("DATEFORMAT");
			
			if (patientDetailsNewModel.getImplantDate() != null && patientDetailsNewModel.getImplantDate() != "") {
				patientDetailsNewModel.setImplantDate(DateFormatter.inputDateFormat(patientDetailsNewModel.getImplantDate(), dateformat));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		try {
			
			resp = restTemplate.postForObject(env.getUserUrl() + "savebiomedical", patientDetailsNewModel,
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

		logger.info("Method : savebiomedical starts");
		return resp;
	}

	/*
	 * VIEW FOR LOGIN DETAILS
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-login-details-login")
	public @ResponseBody List<LoginDetailsModel> getPatientLoginDetails(HttpSession session) {

		logger.info("Method :getPatientLoginDetails starts");

		JsonResponse<List<LoginDetailsModel>> resp = new JsonResponse<List<LoginDetailsModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getPatientLoginDetails?id=" + userId,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<LoginDetailsModel> loginDetailsModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<LoginDetailsModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (LoginDetailsModel a : loginDetailsModel) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}

		}

		resp.setBody(loginDetailsModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientLoginDetails ends");

		return resp.getBody();
	}

	/*
	 * VIEW FOR TREATMENT TRACKER
	 * 
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-patient-treatment-tracker-user") public @ResponseBody
	 * List<TreatmentTrackerModel> getPatientTreatmentTracker(HttpSession session) {
	 * 
	 * logger.info("Method :getPatientTreatmentTracker starts");
	 * 
	 * JsonResponse<List<TreatmentTrackerModel>> resp = new
	 * JsonResponse<List<TreatmentTrackerModel>>();
	 * 
	 * try { String userId = session.getAttribute("USER_ID").toString();
	 * System.out.println("userId"+userId); resp =
	 * restTemplate.getForObject(env.getUserUrl() +
	 * "rest-getPatientTreatmentTracker?id=" +userId, JsonResponse.class); } catch
	 * (Exception e) { e.printStackTrace(); }
	 * 
	 * ObjectMapper mapper = new ObjectMapper();
	 * 
	 * List<TreatmentTrackerModel> treatmentTrackerModel =
	 * mapper.convertValue(resp.getBody(), new
	 * TypeReference<List<TreatmentTrackerModel>>() { }); String dateFormat = "";
	 * try { dateFormat = (String) session.getAttribute("DATEFORMAT"); } catch
	 * (Exception e) {
	 * 
	 * } for (TreatmentTrackerModel a : treatmentTrackerModel) { if (a.getFromDate()
	 * != null && a.getFromDate() != "") {
	 * a.setFromDate(DateFormatter.dateFormat(a.getFromDate(), dateFormat)); } if
	 * (a.getToDate() != null && a.getToDate() != "") {
	 * a.setToDate(DateFormatter.dateFormat(a.getToDate(), dateFormat)); }
	 * 
	 * }
	 * 
	 * resp.setBody(treatmentTrackerModel); if (resp.getMessage() != "" &&
	 * resp.getMessage() != null) { resp.setCode(resp.getMessage());
	 * resp.setMessage("Unsuccess"); } else { resp.setMessage("Success"); }
	 * 
	 * logger.info("Method :getPatientTreatmentTracker ends");
	 * 
	 * return resp.getBody(); }
	 */

	/*
	 * VIEW MAJOR ILLNES
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-history-through-ajax")
	public @ResponseBody List<PatientHistoryModel> getAllPatientHistory(HttpSession session) {

		logger.info("Method :getAllPatientHistory starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();
		String userId = "";
		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "getAllPatientHistory?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (PatientHistoryModel a : patientHistoryModel) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}

		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllPatientHistory ends");

		return resp.getBody();
	}

	/*
	 * VIEW MAJOR SURGERY
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-history-major-surgery")
	public @ResponseBody List<PatientHistoryModel> getPatientHistoryMajorSurgery(HttpSession session) {

		logger.info("Method :getPatientHistoryMajorSurgery starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();

		try {

			String userId = session.getAttribute("USER_ID").toString();
			resp = restTemplate.getForObject(env.getUserUrl() + "getPatientHistoryMajorSurgery?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (PatientHistoryModel a : patientHistoryModel) {
			if (a.getSurgeryDate() != null && a.getSurgeryDate() != "") {
				a.setSurgeryDate(DateFormatter.dateFormat(a.getSurgeryDate(), dateFormat));
			}

		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientHistoryMajorSurgery ends");
		return resp.getBody();
	}

	/*
	 * VIEW MEDICAL CONDITION
	 */
	/*
	 * VIEW MEDICAL CONDITION
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("view-patient-history-medical-condition")
	public @ResponseBody List<PatientHistoryModel> getPatientHistoryMedicalCondition(HttpSession session) {

		logger.info("Method :getPatientHistoryMedicalCondition starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPatientHistoryMedicalCondition?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientHistoryMedicalCondition ends");

		return resp.getBody();
	}

	/*
	 * View current medicine
	 */
	// @SuppressWarnings("unchecked")
	// @GetMapping("view-patient-medication-current")
	// public @ResponseBody List<PatientMedicationModel>
	// viewPatientCurrentMedicines(Model model, HttpSession session) {
	//
	// logger.info("Method : viewPatientCurrentMedicines starts");
	// JsonResponse<List<PatientMedicationModel>> resp = new
	// JsonResponse<List<PatientMedicationModel>>();
	// String userId="";
	// try {
	// userId = (String) session.getAttribute("USER_ID");
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// if (resp.getMessage() != null) {
	//
	// resp.setCode(resp.getMessage());
	// resp.setMessage("Unsuccess");
	// } else {
	// resp.setMessage("Success");
	// }
	//
	// try {
	// resp = restTemplate.getForObject(env.getUserUrl() +
	// "rest-viewCurrentMedication?uId="+userId, JsonResponse.class);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	//
	// logger.info("Method : viewPatientCurrentMedicines ends");
	// return resp.getBody();
	// }
	//
	/*
	 * View Doctor details
	 */
	// @SuppressWarnings("unchecked")
	// @GetMapping("view-patient-medication-doctor-details")
	// public @ResponseBody JsonResponse<List<PatientMedicationModel>>
	// viewPatientCurrentDrDetails(Model model, HttpSession session) {
	//
	// logger.info("Method : viewPatientCurrentDrDetails starts");
	// JsonResponse<List<PatientMedicationModel>> resp = new
	// JsonResponse<List<PatientMedicationModel>>();
	// String userId="";
	// try {
	// userId = (String) session.getAttribute("USER_ID");
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	//
	// try {
	// resp = restTemplate.getForObject(env.getUserUrl() +
	// "rest-doctorDetails?uId="+userId, JsonResponse.class);
	// } catch (RestClientException e) {
	// e.printStackTrace();
	// }
	// if (resp.getMessage() != null) {
	//
	// resp.setCode(resp.getMessage());
	// resp.setMessage("Unsuccess");
	// } else {
	// resp.setMessage("Success");
	// }
	//
	// logger.info("Method : viewPatientCurrentDrDetails ends");
	// return resp;
	// }

	/*
	 * autosearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-patient-details-family-get-list" })
	public @ResponseBody JsonResponse<PatientDetailsNewModel> getFamilyListAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getFamilyListAutoSearch starts");

		JsonResponse<PatientDetailsNewModel> res = new JsonResponse<PatientDetailsNewModel>();

		try {
			res = restTemplate.getForObject(env.getUserUrl() + "getFamilyListAutoSearch?id=" + searchValue,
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

		logger.info("Method : getFamilyListAutoSearch ends");
		return res;
	}

	/*
	 * save vitals
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-vitals-add")
	public @ResponseBody JsonResponse<Object> addvitalsSign(@RequestBody PatientDetailsNewModel patientDetailsNewModel,
			HttpSession session) {
		logger.info("Method : addvitalsSign starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addvitalsSign", patientDetailsNewModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() == "" || resp.getMessage() == null) {

			resp.setMessage("Success");
		}
		logger.info("Method : addvitalsSign starts");
		return resp;
	}

	/*
	 * save emergency contact
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-emercontact-save")
	public @ResponseBody JsonResponse<Object> saveemercontactdetails(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : saveemercontactdetails starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "saveemercontactdetails", patientDetailsNewModel,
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

		logger.info("Method : saveemercontactdetails starts");
		return resp;
	}

	/*
	 * save family doc
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-famdoc-save")
	public @ResponseBody JsonResponse<Object> savefamdocDetails(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savefamdocDetails starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "savefamdocDetails", patientDetailsNewModel,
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

		logger.info("Method : savefamdocDetails starts");
		return resp;
	}

	/*
	 * save identification
	 * 
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-idefication-save")
	public @ResponseBody JsonResponse<Object> addidentidicationsave(Model model, HttpSession session,

			@RequestBody PatientDetailsNewModel patientDetailsNewModel) {

		logger.info("Method : addidentidicationsave starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addidentidicationsave", patientDetailsNewModel,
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

		logger.info("Method : addidentidicationsave ends");

		return resp;
	}

	/*
	 * save contact
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-contact-saves")
	public @ResponseBody JsonResponse<Object> addcontactsave(Model model, HttpSession session,

			@RequestBody PatientDetailsNewModel patientDetailsNewModel) {

		logger.info("Method : addcontactsave starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addcontactsave", patientDetailsNewModel,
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
		logger.info("Method : addcontactsave ends");

		return resp;
	}

	/*
	 * save Education
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-edu-save")
	public @ResponseBody JsonResponse<Object> saveEducationdtl(Model model, HttpSession session,

			@RequestBody PatientDetailsNewModel patientDetailsNewModel) {

		logger.info("Method : saveEducationdtl starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "saveEducationdtl", patientDetailsNewModel,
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

		logger.info("Method : saveEducationdtl ends");

		return resp;
	}

	/*
	 * VIEW education
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-edit-edu")
	public @ResponseBody List<PatientDetailsNewModel> getEducationView(HttpSession session) {

		logger.info("Method :getEducationView starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "getEducationView", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getEducationView ends");

		return resp.getBody();
	}

	/*
	 * save family details
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-famDtl-save")
	public @ResponseBody JsonResponse<Object> savefaamilyDetails(Model model, HttpSession session,
			@RequestParam String relation, @RequestParam String uhidCardNo, @RequestParam String slno) {
		logger.info("Method : savefaamilyDetails starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "savefaamilyDetails?relation=" + relation
					+ "&uhidCardNo=" + uhidCardNo + "&userId=" + userId + "&slno=" + slno, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : savefaamilyDetails starts"+resp);
		return resp;
	}

	/*
	 * view family details
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-edit-famDtl")
	public @ResponseBody List<PatientDetailsNewModel> getfamilyView(HttpSession session) {

		logger.info("Method :getfamilyView starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getfamilyView?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getfamilyView ends");
		return resp.getBody();
	}

	/*******************
	 * * DELETE EMERGENCY CONTACT
	 ***********************************************/
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-delete-contact")
	public @ResponseBody JsonResponse<Object> deleteEmrgncyContact(Model model, HttpSession session,
			@RequestParam String slno) {
		logger.info("Method : deleteEmrgncyContact starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "deleteEmrgncyContact?slno=" + slno,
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

		logger.info("Method : deleteEmrgncyContact starts");
		return resp;
	}

	/*******************
	 * * DELETE Family Doctor
	 ***********************************************/
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-delete-familyDoctor")
	public @ResponseBody JsonResponse<Object> deleteFamilyDoctor(Model model, HttpSession session,
			@RequestParam String slno) {
		logger.info("Method : deleteFamilyDoctor starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "deleteFamilyDoctor?slno=" + slno, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : deleteFamilyDoctor starts");
		return resp;
	}

	/*******************
	 * * DELETE FAMILY DETAILS
	 **************************************************/
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-delete-family-details")
	public @ResponseBody JsonResponse<Object> deleteFamilyMember(Model model, HttpSession session,
			@RequestParam String slno) {
		logger.info("Method : deleteFamilyMember starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "deleteFamilyMember?slno=" + slno, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : deleteFamilyMember starts");
		return resp;
	}

	/*******************
	 * * save personal
	 ***********************************************/

	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-details-personal-save")
	public @ResponseBody JsonResponse<Object> addpersonalsave(Model model, HttpSession session,

			@RequestBody PatientDetailsNewModel patientDetailsNewModel) {

		logger.info("Method : addpersonalsave starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";
		String dateformat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateformat = (String) (session).getAttribute("DATEFORMAT");
			
			if (patientDetailsNewModel.getDobid() != null && patientDetailsNewModel.getDobid() != "") {
				patientDetailsNewModel
						.setDobid(DateFormatter.inputDateFormat(patientDetailsNewModel.getDobid(), dateformat));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		String space = "";
		if (patientDetailsNewModel.getDobid().equals(space)) {
			patientDetailsNewModel.setDobid(null);
		}
		MultipartFile inputFile = (MultipartFile) session.getAttribute("ProfileImg");
		byte[] bytes;
		String imageName = null;

		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImageString(bytes, fileType[1]);

				patientDetailsNewModel.setFileDetails(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addpersonalsave", patientDetailsNewModel,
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

		logger.info("Method : addpersonalsave ends");

		return resp;
	}

	// dropdown for City list

	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping(value = { "view-patient-details-getCityList" })
	 * public @ResponseBody JsonResponse<Object> getCityNewList(@RequestParam String
	 * distId) { logger.info("Method : getCityNewList starts"); JsonResponse<Object>
	 * res = new JsonResponse<Object>(); try { res =
	 * restTemplate.getForObject(env.getUserUrl() + "rest-getCityNewList?distId=" +
	 * distId, JsonResponse.class); } catch (Exception e) { e.printStackTrace(); }
	 * if (res.getMessage() != null) { res.setCode(res.getMessage());
	 * res.setMessage("Unsuccess"); } else { res.setMessage("success"); }
	 * logger.info("Method : getCityNewList ends"); return res;
	 * 
	 * }
	 */
	/*
	 * drop down for district
	 */
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping(value = { "view-patient-details-getDistList" })
	 * public @ResponseBody JsonResponse<Object> getDistNewList(@RequestParam String
	 * state) { logger.info("Method : getDistNewList starts"); JsonResponse<Object>
	 * res = new JsonResponse<Object>(); try { res =
	 * restTemplate.getForObject(env.getUserUrl() + "rest-getDistNewList?state=" +
	 * state, JsonResponse.class); } catch (Exception e) { e.printStackTrace(); } if
	 * (res.getMessage() != null) { res.setCode(res.getMessage());
	 * res.setMessage("Unsuccess"); } else { res.setMessage("success"); }
	 * logger.info("Method : getDistNewList ends"); return res;
	 * 
	 * }
	 */

	/*
	 * FOR Contact Details Edit
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-details-edit-contactDetails")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editcontactDetailsAddress(HttpSession session) {

		logger.info("Method : editcontactDetailsAddress starts");

		JsonResponse<PatientDetailsNewModel> response = new JsonResponse<PatientDetailsNewModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "editcontactDetailsAddress?id=" + userId,
					JsonResponse.class);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		PatientDetailsNewModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<PatientDetailsNewModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		logger.info("Method : editcontactDetailsAddress ends");
		return response;
	}

	/************************ test report pdf ******************************/

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-test-report-view")
	public @ResponseBody List<LabTestReportModel> getPatientTestDetails(HttpSession session) {

		logger.info("Method : getPatientTestDetails starts");

		JsonResponse<List<LabTestReportModel>> response = new JsonResponse<List<LabTestReportModel>>();
		String userId = "";
		try {
			String dateFormat = "";
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");

			response = restTemplate.getForObject(env.getUserUrl() + "getpatienttestdetails?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<LabTestReportModel> gatPatientdetails = mapper.convertValue(response.getBody(),
					new TypeReference<List<LabTestReportModel>>() {
					});

			for (LabTestReportModel m : gatPatientdetails) {
				if (m.getTestDate() != null && m.getTestDate() != "") {
					m.setTestDate(DateFormatter.dateFormat(m.getTestDate(), dateFormat));

				}
			}

			response.setBody(gatPatientdetails);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : getPatientTestDetails ends");
		return response.getBody();
	}

	/************************* Test Report *******************************/
	@GetMapping("view-patient-test-report")
	public String viewPatientTestReport(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestReport starts");

		logger.info("Method : viewPatientTestReport ends");
		return "patient/lab-test-report";
	}
	// dropdown for state list

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-patient-details-getStateList" })
	public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList-patientss?id=" + country,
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

	@GetMapping(value = { "view-patient-details-getDistList" })
	public @ResponseBody JsonResponse<Object> getDistLists(@RequestParam String state) {
		logger.info("Method : getDistList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList-patient?state=" + state,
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
		logger.info("Method : getDistList ends");
		return res;

	}

	// dropdown for City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "view-patient-details-getCityList" })
	public @ResponseBody JsonResponse<Object> getCityList(@RequestParam String distId) {
		logger.info("Method : getCityList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getCityListdoctor-patient?dist=" + distId,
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
		logger.info("Method : getCityList ends");
		return res;

	}
	/**
	 * Function for save new password
	 *
	 */
	/**
	 * Function for save new password
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/my-account-reset-password")
	public @ResponseBody JsonResponse<Object> saveNewPassword(HttpSession session,
			@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : saveResetPassword starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String mob = "";
			mob = (String) session.getAttribute("USER_ID");
			dropDownModel.setKey(mob);
			String pass = "";
			pass = (String) session.getAttribute("USER_PASSWORD");
		try {
			if (passEncoder.matches(dropDownModel.getName(), pass)) {

			resp = restTemplate.postForObject(env.getApiUrl() + "change-password", dropDownModel, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});
			resp.setBody(seat);
		} else {
			resp.setCode("failed");
			resp.setMessage("Old Passsword not matched");
		}
		} catch (Exception e) {

			e.printStackTrace();
		}
		logger.info("Method : saveResetPassword ends");
		
		return resp;
	}
	//for user UHID Registration
	
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-patient-details-getStateListUser" })
	public @ResponseBody JsonResponse<Object> getStateListUser(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList?id=" + country,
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

	@GetMapping(value = { "/view-patient-details-getDistListUserUser" })
	public @ResponseBody JsonResponse<Object> getDistListsUser(@RequestParam String state) {
		logger.info("Method : getDistList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList?state=" + state,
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
		logger.info("Method : getDistList ends");
		return res;

	}

	// dropdown for City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "view-patient-details-getCityListUser" })
	public @ResponseBody JsonResponse<Object> getCityListuser(@RequestParam String dist) {
		logger.info("Method : getCityList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getCityList?dist=" + dist,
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
		logger.info("Method : getCityList ends");
		return res;

	}
	/**
	 * Function to add registration walkinUser form for e-healthSystem
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-details-add-user")
	public @ResponseBody JsonResponse<Object> addUserRegistration(HttpSession session,
			@RequestBody UserRegistrationModel regdModel) {
		logger.info("Method : addUserRegistration starts");
		// int n = 8;
		// String pass = AutoPasswordGenerator.getAlphaNumericString(n);
		String password = GenerateRandomValue.generateAlphanumericWithSpecialCharacter(8);
		logger.info("password===" + password);
		String pass = null;
		if (!StringUtil.isNull(password)) {
			pass = passwordEncoder.encode(password);
			logger.info("encodedPassword===" + pass);
		}
		// String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
		JsonResponse<Object> resp = new JsonResponse<Object>();

		// QR CODE

		String file = null;
		BigInteger UId = regdModel.getPatientId();

		BigInteger pId = null;

		Date date = new Date();
		String reg_date = new SimpleDateFormat("yyyy-MM-dd").format(date);
		String reg_time = new SimpleDateFormat("HH:mm").format(date);

		try {
			String ccode = null;
			String scode = null;
			System.out.println(regdModel.getCountryCode());
			if (regdModel.getCountryCode() != null) {
				if (!regdModel.getCountryCode().equals("91")) {
					ccode = regdModel.getCountryCode().toString();
					ccode = ccode.substring(0, 2);
				} else {
					ccode = "99";
				}
			} else {
				ccode = "99";
			}

			if (regdModel.getStateCode() != null) {
				scode = regdModel.getStateCode().toString();
				if (scode.length() == 1) {
					scode = "0" + scode;
				} else {
					scode = scode.substring(0, 2);
				}
			} else {
				scode = "99";
			}

			String randomNumber = generateRandom(12);
			String genCode = ccode.concat(scode).concat(randomNumber);
			System.out.println(genCode);
			pId = new BigInteger(genCode);
			regdModel.setPatientId(pId);

			// QR CODE

			file = "QR" + pId + ".png";

			/*
			 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
			 * regdModel.setPassword(pass); }
			 */
			regdModel.setPassword(pass);

			// QR CODE

			regdModel.setqRFileName(file);

			// MultipartFile inputFile = (MultipartFile)
			// session.getAttribute("registerProfileImg");
			String inputFile = regdModel.getFileUpload();

			// byte[] bytes;
			/*
			 * String imageName = null;
			 * 
			 * if (inputFile != null) { try { bytes = inputFile.getBytes(); String[]
			 * fileType = inputFile.getContentType().split("/"); imageName =
			 * saveAllImage(bytes, fileType[1]);
			 * 
			 * regdModel.setFileProfileimg(imageName); } catch (IOException e1) {
			 * e1.printStackTrace(); } }
			 */

			/*
			 * String imageName = ""; regdModel.setFileProfileimg(imageName);
			 */
			if (!StringUtil.isNull(regdModel.getAadhaarPhoto().get(0))) {
				logger.info("regdModel.getAadhaarPhoto().get(0)" + regdModel.getAadhaarPhoto().get(0));
				String imgResp = regdModel.getAadhaarPhoto().get(0);
				byte[] bytes = Base64.getDecoder().decode(imgResp);
				String imageNameResp = saveAllImage(bytes, "png", pId.toString());
				// imageResp = imageNameResp;
				logger.info("imageNameResp" + imageNameResp);
				regdModel.setFileProfileimg(imageNameResp);

			}

			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addUserRegistration", regdModel,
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
		} else {
			if (!Util.isNull(regdModel.getState())) {
				if (regdModel.getState().toString().contentEquals("35")) {
					Map<String, String> map = new HashMap<String, String>();

					String fullname = regdModel.getfName() + " " + regdModel.getlName();

					map.put("REG_UID", pId.toString());
					map.put("REG_NAME", fullname);
					map.put("REG_PHONE", regdModel.getMob());
					map.put("REG_DATE", reg_date);
					map.put("REG_TIME", reg_time);
					map.put("REG_CAMP", "");

					map.put("REG_USER", "EHEALTH@NOVI000456");
					map.put("REG_PWD", "Chitnis@eHalth");
					map.put("REG_KEY", "cEWC43748dawCSA@@iihd@@");

					JSONObject obj = new JSONObject(map);

					System.out.println(obj);

					String url = "https://pceterp.com/oraerp/sbpj/req/listenReg.php";

					HttpHeaders requestHeaders = new HttpHeaders();

					requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");

					HttpEntity<String> httpEntity = new HttpEntity<String>(obj.toString(), requestHeaders);

					ResponseEntity<String> st = restTemplate.exchange(url, HttpMethod.POST, httpEntity, String.class);

					System.out.println(st.getBody());

					JSONObject obres = null;
					try {
						obres = new JSONObject(st.getBody());
					} catch (JSONException e3) {
						// TODO Auto-generated catch block
						e3.printStackTrace();
					}

					System.out.println(obres);
					JSONObject objectresponse = null;
					if (obres != null) {
						try {
							objectresponse = obres.getJSONObject("RESP");
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}

					System.out.println(objectresponse);

					if (objectresponse != null) {
						try {
							if (objectresponse.getString("TR_STATUS").equals("SUCCESS")) {

								String msg = "Welcome to eHealthSystem. You are registered successfully! Your UserId is "
										+ regdModel.getPatientId() + " or " + regdModel.getMob() + " and password is "
										+ password;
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

								String qrdata = "UniqueId : " + regdModel.getPatientId() + "\nMobile : "
										+ regdModel.getMob() + "\nName : " + regdModel.getfName() + "  "
										+ regdModel.getlName();

								try {
									String qrCodeData = qrdata;
									String filePath = env.getUserqrcodeUrl() + file;

									String charset = "UTF-8";// "ISO-8859-1";

									Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();

									hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
									BitMatrix matrix = new MultiFormatWriter().encode(
											new String(qrCodeData.getBytes(charset), charset), BarcodeFormat.QR_CODE,
											200, 200, hintMap);
									MatrixToImageWriter.writeToFile(matrix,
											filePath.substring(filePath.lastIndexOf('.') + 1), new File(filePath));

									logger.info("Method : qrcode function Ends");

								} catch (Exception e) {
									System.err.println(e);
								}
								resp.setMessage("Success");

							}
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}

				} else {

					String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
							+ regdModel.getPatientId() +" and Password is " + password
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

					String qrdata = "UniqueId : " + regdModel.getPatientId() + "\nMobile : " + regdModel.getMob()
							+ "\nName : " + regdModel.getfName() + "  " + regdModel.getlName();

					try {
						String qrCodeData = qrdata;
						String filePath = env.getUserqrcodeUrl() + file;

						String charset = "UTF-8";// "ISO-8859-1";

						Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();

						hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
						BitMatrix matrix = new MultiFormatWriter().encode(
								new String(qrCodeData.getBytes(charset), charset), BarcodeFormat.QR_CODE, 200, 200,
								hintMap);
						MatrixToImageWriter.writeToFile(matrix, filePath.substring(filePath.lastIndexOf('.') + 1),
								new File(filePath));

						logger.info("Method : qrcode function Ends");

					} catch (Exception e) {
						System.err.println(e);
					}
					resp.setMessage("Success");
				}
			}

		}
		logger.info("Method : addUserRegistration ends");

		return resp;
	}
	public String saveAllImage(byte[] imageBytes, String ext, String pId) {
		logger.info("Method : saveAllImage starts");
		String imageName = null;

		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName = pId + "_" + nowTime + ".jpg";
				} else {
					imageName = pId + "_" + nowTime + "." + ext;
				}

			}

			Path path = Paths.get(env.getFileUploadEmployee() + imageName);
			if (imageBytes != null) {

				if (pId != null && pId != "") {
					Files.write(path, imageBytes);

					ByteArrayInputStream in = new ByteArrayInputStream(imageBytes);
					Integer height = 50;
					Integer width = 50;

					try {
						BufferedImage img = ImageIO.read(in);
						if (height == 0) {
							height = (width * img.getHeight()) / img.getWidth();
						}
						if (width == 0) {
							width = (height * img.getWidth()) / img.getHeight();
						}

						BufferedImage outputImage = new BufferedImage(width, height, img.getType());

						Graphics2D g2d = outputImage.createGraphics();
						g2d.drawImage(img, 0, 0, width, height, null);
						g2d.dispose();
						String outputImagePath = env.getFileUploadEmployee() + "thumb/" + imageName;
						ImageIO.write(outputImage, ext, new File(outputImagePath));

					} catch (Exception e) {
						e.printStackTrace();
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : saveAllImage ends");
		return imageName;
	}
	/************************** profile picture upload ***************************/
	@PostMapping("/view-patient-details-upload-profileImage")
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

	@PostMapping("/view-patient-details-delete-profileImage")
	public @ResponseBody JsonResponse<Object> deleteFileUser(HttpSession session) {
		logger.info("Method : deleteFile register uploadimage controller starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			session.removeAttribute("registerProfileImg");
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : deleteFile register uploadimage controller ends");
		return response;
	}
	
	public static String generateRandom(int length) {
		Random random = new Random();
		char[] digits = new char[length];
		digits[0] = (char) (random.nextInt(9) + '1');
		for (int i = 1; i < length; i++) {
			digits[i] = (char) (random.nextInt(10) + '0');
		}
		return new String(digits);
	}
	@SuppressWarnings({ "unchecked", "unused" })
	@GetMapping(value = { "/view-patient-details-get-generate-otp-aadhaar" })
	public @ResponseBody JsonResponse<Object> getGenerateOTPForAadhaar(@RequestParam String aadhaar) {
		logger.info("Method : getGenerateOTPForAadhaar starts");
		logger.info("OTP Response=========aadhaar============" + aadhaar);


		 
		JsonResponse<List<UserRegistrationModel>> respRest = new JsonResponse<List<UserRegistrationModel>>();
		try {
			
			respRest = restTemplate.getForObject(env.getUserUrl() + "rest-user-aadhaar-exists?aadhar=" + aadhaar, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("AdhaarExists: " + e.getMessage());
			
		}
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("aadhaar", aadhaar);
		JSONObject ob = new JSONObject(map);

		JsonResponse<Object> res = new JsonResponse<Object>();
	if(respRest.getCode().equals("success")) {
		
		res.setBody(respRest.getBody());
		return res;
	}else {
		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/generateOtp";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(ob.toString(), requestHeaders);
			ResponseEntity<String> st = null;
			String err_code = null;
			try {
				st = restTemplate.postForEntity(url, httpEntity, String.class);
			} catch (Exception e) {
				logger.error(e.getMessage());
				logger.info("OTP Response=========st============" + st);
				logger.info("OTP Response==========@@@err_code@============" + err_code);
				err_code = e.getMessage();
			}

			JSONObject obres = null;
			try {
				obres = new JSONObject(st.getBody());
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			res.setBody(st.getBody());

			logger.info("OTP Response==" + obres);

			if (err_code != null && err_code != "" && !err_code.equals("200")) {
				res.setMessage("Unuccess");
			} else {
				res.setMessage("Success");
			}

		} catch (RestClientException e) {
			logger.error(e.getMessage());
		}
	}
		
		logger.info("Method : getGenerateOTPForAadhaar ends");
		return res;
	}

	@GetMapping(value = { "/view-patient-details-get-txnid-for-otp-verification" })
	public @ResponseBody JsonResponse<Object> getCheckAadhaarValidOrNot(@RequestParam String aadhaarOTP,
			@RequestParam String txnIdForAadhar) {
		logger.info("Method : getCheckAadhaarValidOrNot starts");
		logger.info("@@@@@@@@@@@@@@@" + aadhaarOTP);
		logger.info("@@@@@@@@@@@@@@@" + txnIdForAadhar);
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("otp", aadhaarOTP);
		map.put("txnId", txnIdForAadhar);
		JSONObject ob = new JSONObject(map);

		JsonResponse<Object> res = new JsonResponse<Object>();

		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/verifyOTP";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(ob.toString(), requestHeaders);
			ResponseEntity<String> st = null;
			String err_code = null;
			try {
				st = restTemplate.postForEntity(url, httpEntity, String.class);
			} catch (Exception e) {
				logger.error(e.getMessage());
				logger.info("getCheckAadhaarValidOrNot" + st);
				logger.info("getCheckAadhaarValidOrNot  err_code" + err_code);
				err_code = e.getMessage();
			}

			JSONObject obres = null;
			try {
				obres = new JSONObject(st.getBody());
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			res.setBody(st.getBody());

			logger.info("OTP Response==" + obres);

			if (err_code != null && err_code != "" && !err_code.equals("200")) {
				res.setMessage("Unuccess");
			} else {
				res.setMessage("Success");
			}

		} catch (RestClientException e) {
			logger.error(e.getMessage());
		}

		logger.info("Method : getCheckAadhaarValidOrNot ends");
		return res;
	}

	@GetMapping(value = { "/view-patient-details-get-txnid-for-mobile-verification" })
	public @ResponseBody JsonResponse<Object> getOTPForMobileNumber(@RequestParam String inputMobileNumber,
			@RequestParam String txnIdForAadhar) {
		logger.info("Method : getOTPForMobileNumber starts");
		logger.info("@@@@@@@@@@@@@@@" + inputMobileNumber);
		logger.info("@@@@@@@@@@@@@@@" + txnIdForAadhar);
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("mobile", inputMobileNumber);
		map.put("txnId", txnIdForAadhar);
		JSONObject ob = new JSONObject(map);

		JsonResponse<Object> res = new JsonResponse<Object>();

		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/generateMobileOTP";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(ob.toString(), requestHeaders);
			ResponseEntity<String> st = null;
			String err_code = null;
			try {
				st = restTemplate.postForEntity(url, httpEntity, String.class);
			} catch (Exception e) {
				logger.error(e.getMessage());
				logger.info("getCheckAadhaarValidOrNot" + st);
				logger.info("getCheckAadhaarValidOrNot  err_code" + err_code);
				err_code = e.getMessage();
			}

			JSONObject obres = null;
			try {
				obres = new JSONObject(st.getBody());
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			res.setBody(st.getBody());

			logger.info("OTP Response==" + obres);

			if (err_code != null && err_code != "" && !err_code.equals("200")) {
				res.setMessage("Unuccess");
			} else {
				res.setMessage("Success");
			}

		} catch (RestClientException e) {
			logger.error(e.getMessage());
		}

		logger.info("Method : getOTPForMobileNumber ends");
		return res;
	}

	@GetMapping(value = { "/view-patient-details-get-txnid-for-mobile-verification-otp" })
	public @ResponseBody JsonResponse<Object> getOTPVerificationForMobileNumber(
			@RequestParam String inputOtpMobileNumberId, @RequestParam String txnIdForAadhar) {
		logger.info("Method : getOTPVerificationForMobileNumber starts");
		logger.info("@@@@@@@@@@@@@@@" + inputOtpMobileNumberId);
		logger.info("@@@@@@@@@@@@@@@" + txnIdForAadhar);
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("otp", inputOtpMobileNumberId);
		map.put("txnId", txnIdForAadhar);
		JSONObject ob = new JSONObject(map);

		JsonResponse<Object> resFinal = new JsonResponse<Object>();
		JsonResponse<Object> res = new JsonResponse<Object>();
		String txnIdMobVerification = "";
		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/verifyMobileOTP";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(ob.toString(), requestHeaders);
			ResponseEntity<String> st = null;
			String err_code = null;
			try {
				st = restTemplate.postForEntity(url, httpEntity, String.class);

			} catch (Exception e) {
				logger.error(e.getMessage());
				logger.info("getCheckAadhaarValidOrNot" + st);
				logger.info("getCheckAadhaarValidOrNot  err_code" + err_code);
				err_code = e.getMessage();
			}

			JSONObject obres1 = null;
			try {
				obres1 = new JSONObject(st.getBody());
			} catch (JSONException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			// res.setBody(st.getBody());

			logger.info("OTP Response1==" + obres1);

			if (err_code != null && err_code != "" && !err_code.equals("200")) {
				res.setMessage("Unuccess");
			} else {
				res.setMessage("Success");
				JSONObject resp = null;
				try {
					resp = new JSONObject(st.getBody());
				} catch (JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					txnIdMobVerification = resp.get("txnId").toString();
				} catch (JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("After Response" + txnIdMobVerification);
			}

		} catch (RestClientException e) {
			logger.error(e.getMessage());
		}

		HashMap<String, String> mapAbhaId = new HashMap<String, String>();
		mapAbhaId.put("email", "");
		mapAbhaId.put("firstName", "");
		mapAbhaId.put("healthId", "");
		mapAbhaId.put("lastName", "");
		mapAbhaId.put("middleName", "");
		mapAbhaId.put("password", "");
		mapAbhaId.put("profilePhoto", "");
		mapAbhaId.put("txnId", txnIdMobVerification);

		JSONObject obAbhaId = new JSONObject(mapAbhaId);
		logger.info("Data for APi" + obAbhaId.toString());
		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/createHealthIdWithPreVerified";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(obAbhaId.toString(), requestHeaders);
			ResponseEntity<String> stAbhaId = null;
			String err_code = null;
			try {
				stAbhaId = restTemplate.postForEntity(url, httpEntity, String.class);

			} catch (Exception e) {
				logger.error(e.getMessage());
				logger.info("getValidatedDatas" + stAbhaId);
				logger.info("getValidatedDatas Error  err_code" + err_code);
				err_code = e.getMessage();
			}

			// JSONObject obres = new JSONObject(stAbhaId.getBody());

			resFinal.setBody(stAbhaId.getBody().toString());

			logger.info("OTP ResponseFinal==" + stAbhaId.getBody().toString());

			if (err_code != null && err_code != "" && !err_code.equals("200")) {
				resFinal.setMessage("Unuccess");
			} else {
				resFinal.setMessage("Success");
			}

		} catch (RestClientException e) {
			logger.error(e.getMessage());
		}

		logger.info("getABHA ID details" + resFinal);
		logger.info("Method : getOTPVerificationForMobileNumber ends");
		return resFinal;
	}
	
	//get nadi date 
	
			@SuppressWarnings("unchecked")

			@GetMapping(value = { "/view-patient-test-report_nadidate" })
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
			@GetMapping("view-patient-test-report-view-spiro")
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
			
			 
			@SuppressWarnings("unchecked")
			@GetMapping("view-patient-test-report-view-brscan")
			public @ResponseBody JsonResponse<List<SpiroTestModel>> getBRScanreport(HttpServletResponse response, Model model, HttpSession session,

					@RequestParam("id") String encodedParam1) {

				logger.info("Method : getBRScanreport starts");
				logger.info("id"+encodedParam1);
			//	logger.info("id"+id1);
				
				byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

				String param1 = (new String(encodeByte1));
				
				List<SpiroTestModel> list = new ArrayList<SpiroTestModel>();
				JsonResponse<List<SpiroTestModel>> resp = new JsonResponse<List<SpiroTestModel>>();
				DataTableRequest tableRequest = new DataTableRequest();

				tableRequest.setParam1(param1);
				
				try {

					resp = restTemplate.getForObject(env.getUserUrl() + "rest-getBRScanreport?id=" + param1,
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
				logger.info("Method : getBRScanreport ends"+resp);
				return resp;
			}
}
