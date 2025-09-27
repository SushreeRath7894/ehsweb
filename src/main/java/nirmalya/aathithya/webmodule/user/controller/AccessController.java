package nirmalya.aathithya.webmodule.user.controller;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URLEncoder;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.Base64;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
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
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.EHealthCardModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicalUploadModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicationModel;
import nirmalya.aathithya.webmodule.user.model.Activity;
import nirmalya.aathithya.webmodule.user.model.ActivityAvlFunctionModel;
import nirmalya.aathithya.webmodule.user.model.AdminUserModel;
import nirmalya.aathithya.webmodule.user.model.CmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.DmDashboardModel;
import nirmalya.aathithya.webmodule.user.model.Function;
import nirmalya.aathithya.webmodule.user.model.GuestRegdModel;
import nirmalya.aathithya.webmodule.user.model.Module;
import nirmalya.aathithya.webmodule.user.model.PMDashboardModel;
import nirmalya.aathithya.webmodule.user.model.User;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;
import nirmalya.aathithya.webmodule.user.model.UsernameModel;
import nirmalya.aathithya.webmodule.user.service.CustomAuthenticationSuccessHandler;
import nirmalya.aathithya.webmodule.util.ApiResponseMessage;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.GetJwtToken;
import nirmalya.aathithya.webmodule.util.SMSGatewayMessage;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;

/**
 * @author Nirmalya Labs
 *
 */
@Controller
public class AccessController {

	Logger logger = LoggerFactory.getLogger(AccessController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRolesAndModuleIdModel userModel;

	@Autowired
	GetJwtToken getJwtToken;

	/**
	 * Function to check connection
	 *
	 */
	@GetMapping("welcome")
	public String welcome(Model model, HttpSession session) {
		logger.info("Method : welcome starts");

		logger.info("Method : welcome ends");
		return "welcome";
	}

	/**
	 * Function to check connection
	 *
	 */
	@GetMapping("hrms-dashboard")
	public String hrmsDashboard(Model model, HttpSession session) {
		logger.info("Method : hrmsDashboard starts");

		logger.info("Method : hrmsDashboard ends");
		return "employee/hrms-dashboard";
	}

	@GetMapping("/hrms-index")
	public String hrmsIndex(Model model, HttpSession session) {
		logger.info("Method : hrmsIndex starts");

		logger.info("Method : hrmsIndex ends");
		return "hrms-index";
	}

	/**
	 * Function for home page
	 *
	 */
	@GetMapping("/")
	public String home(Model model) {
		logger.info("Method : / starts");

		logger.info("Method : / ends");
		// return "app_index";
		// return "nerp-login";
		// return "nerp_home";
		// drop down for state list
		// drop down for user role list

		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
//		 return "ehealthsystemindex";
		
//		  String redirectUrl = "https://www.ehealthsystems.in";
//		  return "redirect:" +redirectUrl;
		 
	
		return "ehealth-index/index";
	}

	// about us
	@GetMapping("/about-us")
	public String aboutus(Model model) {
		logger.info("Method : aboutus starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : aboutus ends"); 
		return "ehealth-index/aboutus";
	}

	
	@GetMapping("/syndicateregd-registeruser")
	public String viewWalkinUser(Model model, HttpSession session, @RequestParam String SyndId, @RequestParam String selpackage) {
		logger.info("Method : viewWalkinUser starts");

		if(StringUtils.isEmpty(selpackage) || StringUtils.isEmpty(SyndId)) {
			return "redirect:/login";
		} else {
			model.addAttribute("selpackage", selpackage);
			model.addAttribute("SyndId", SyndId);
		}
		// drop down for Title list
		try {
			DropDownModel[] title = restTemplate.getForObject(env.getUserUrl() + "geTitleLists", DropDownModel[].class);
			List<DropDownModel> tittleList = Arrays.asList(title);
			model.addAttribute("tittleList", tittleList);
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
		// drop down for Gender list
		
		try {
			DropDownModel[] gender = restTemplate.getForObject(env.getUserUrl() + "getGenderLists",
					DropDownModel[].class);
			List<DropDownModel> genderList = Arrays.asList(gender);
			model.addAttribute("genderList", genderList);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewWalkinUser ends");
		return "user/syndicate-regd-form.html";
	}
	
	
	/*
	 * get user address	
	 */
		
	// dropdown for state list

		@SuppressWarnings("unchecked")

		@GetMapping(value = { "syndicateregd-registeruser-getStateList" })
		public @ResponseBody JsonResponse<Object> getStateListss(@RequestParam Integer country) {
			logger.info("Method : getStateList starts"+country);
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

		@GetMapping(value = { "syndicateregd-registeruser-getDistList" })
		public @ResponseBody JsonResponse<Object> getDistListss(@RequestParam String state) {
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

		@GetMapping(value = { "syndicateregd-registeruser-getCityList" })
		public @ResponseBody JsonResponse<Object> getCityListss(@RequestParam String dist) {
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
		
		public static String generateRandomsyndicate(int length) {
			Random random = new Random();
			char[] digits = new char[length];
			digits[0] = (char) (random.nextInt(9) + '1');
			for (int i = 1; i < length; i++) {
				digits[i] = (char) (random.nextInt(10) + '0');
			}
			return new String(digits);
		}


		@SuppressWarnings("unchecked")
		@PostMapping("syndicateregd-registeruser-add-user")
		public @ResponseBody JsonResponse<Object> addUserRegistrationsyndicate(HttpSession session,
				@RequestBody UserRegistrationModel regdModel) {
			logger.info("Method : addWalkinUserRegistration starts");
			// int n = 8;
			// String pass = AutoPasswordGenerator.getAlphaNumericString(n);
			String password = GenerateRandomValue.generateAlphanumericWithSpecialCharacter(8);
			logger.info("password===" + password);
			String pass = null;
			if (!StringUtil.isNull(password)) {
				pass = passwordEncoder.encode(password);
				logger.info("encodedPassword===" + pass);
			}
			JsonResponse<Object> resp = new JsonResponse<Object>();

			// QR CODE

			String file = null;
			BigInteger UId = regdModel.getPatientId();

			BigInteger pId = null;
			String userId = "";
			Date date = new Date();
			String reg_date = new SimpleDateFormat("yyyy-MM-dd").format(date);
			String reg_time = new SimpleDateFormat("HH:mm").format(date);

			try {
				String ccode = null;
				String scode = null;
				if (regdModel.getCountryCode() != null) {

					ccode = regdModel.getCountryCode().toString();
					ccode = ccode.substring(0, 2);

					scode = regdModel.getStateCode().toString();
					if (scode.length() == 1) {
						scode = "0" + scode;
					}
					scode = scode.substring(0, 2);
				} else {
					ccode = "99";
					scode = "99";
				}

				String randomNumber = generateRandomsyndicate(12);
				String genCode = ccode.concat(scode).concat(randomNumber);

				pId = new BigInteger(genCode);
				regdModel.setPatientId(pId);

				// QR CODE

				file = "QR" + pId + ".png";

				/*
				 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
				 * regdModel.setPassword(pass); }
				 */
				regdModel.setPassword(pass);
				userId = (String) session.getAttribute("USER_ID");
				regdModel.setCreatedBy(userId);
				// QR CODE

				regdModel.setqRFileName(file);

				MultipartFile inputFile = (MultipartFile) session.getAttribute("registerProfileImg");
				byte[] bytes;
				String imageName = null;

				if (inputFile != null) {
					try {
						bytes = inputFile.getBytes();
						String[] fileType = inputFile.getContentType().split("/");
						imageName = saveAllImagesyndicate(bytes, fileType[1]);

						regdModel.setFileProfileimg(imageName);
					} catch (IOException e1) {
						e1.printStackTrace();
					}
				}

				/*
				 * String imageName = ""; regdModel.setFileProfileimg(imageName);
				 */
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
			}

			// QR CODE

			else {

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

								String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
										+ regdModel.getPatientId() +" and Password is " + password
										+" By Team eHEalthSystem";
								logger.info("msg===" + msg);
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
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}

				} else {

					String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
							+ regdModel.getPatientId() +" and Password is " + password
							+" By Team eHEalthSystem";
					logger.info("msg in else ===" + msg);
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
						BitMatrix matrix = new MultiFormatWriter().encode(new String(qrCodeData.getBytes(charset), charset),
								BarcodeFormat.QR_CODE, 200, 200, hintMap);
						MatrixToImageWriter.writeToFile(matrix, filePath.substring(filePath.lastIndexOf('.') + 1),
								new File(filePath));

						logger.info("Method : qrcode function Ends");

					} catch (Exception e) {
						System.err.println(e);
					}
					resp.setMessage("Success");

				}

			}
			logger.info("Method : addWalkinUserRegistration ends");

			return resp;
		}
		
		@SuppressWarnings("unchecked")
		@PostMapping("/syndicateregd-registeruser-user")
		public @ResponseBody JsonResponse<Object> addUserRegistrationsyndicateclone(HttpSession session,
				@RequestBody UserRegistrationModel regdModel) {
			logger.info("Method : addWalkinUserRegistration starts");
			// int n = 8;
			// String pass = AutoPasswordGenerator.getAlphaNumericString(n);
			String password = GenerateRandomValue.generateAlphanumericWithSpecialCharacter(8);
			String pass = null;
			if (!StringUtil.isNull(password)) {
				pass = passwordEncoder.encode(password);
				logger.info("encodedPassword===" + pass);
			}
			JsonResponse<Object> resp = new JsonResponse<Object>();

			// QR CODE

			String file = null;
			BigInteger UId = regdModel.getPatientId();

			BigInteger pId = null;
			String userId = regdModel.getSyndId();
			logger.info("idd"+regdModel.toString());
			Date date = new Date();
			String reg_date = new SimpleDateFormat("yyyy-MM-dd").format(date);
			String reg_time = new SimpleDateFormat("HH:mm").format(date);

			try {
				String ccode = null;
				String scode = null;
				if (regdModel.getCountryCode() != null) {

					ccode = regdModel.getCountryCode().toString();
					ccode = ccode.substring(0, 2);

					scode = regdModel.getStateCode().toString();
					if (scode.length() == 1) {
						scode = "0" + scode;
					}
					scode = scode.substring(0, 2);
				} else {
					ccode = "99";
					scode = "99";
				}

				String randomNumber = generateRandomsyndicate(12);
				String genCode = ccode.concat(scode).concat(randomNumber);

				pId = new BigInteger(genCode);
				regdModel.setPatientId(pId);

				// QR CODE

				file = "QR" + pId + ".png";

				/*
				 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
				 * regdModel.setPassword(pass); }
				 */
				regdModel.setPassword(pass);
				//userId = (String) session.getAttribute("USER_ID");
				regdModel.setCreatedBy(userId);
				// QR CODE

				regdModel.setqRFileName(file);

				MultipartFile inputFile = (MultipartFile) session.getAttribute("registerProfileImg");
				byte[] bytes;
				String imageName = null;

				if (inputFile != null) {
					try {
						bytes = inputFile.getBytes();
						String[] fileType = inputFile.getContentType().split("/");
						imageName = saveAllImagesyndicate(bytes, fileType[1]);

						regdModel.setFileProfileimg(imageName);
					} catch (IOException e1) {
						e1.printStackTrace();
					}
				}

				/*
				 * String imageName = ""; regdModel.setFileProfileimg(imageName);
				 */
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
			}

			// QR CODE

			else {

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

								String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
										+ regdModel.getPatientId() +" and Password is " + password
										+" By Team eHEalthSystem";
								logger.info("msg===" + msg);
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
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}

				} else {

					String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
							+ regdModel.getPatientId() +" and Password is " + password
							+" By Team eHEalthSystem";
					logger.info("msg in else ===" + msg);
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
						BitMatrix matrix = new MultiFormatWriter().encode(new String(qrCodeData.getBytes(charset), charset),
								BarcodeFormat.QR_CODE, 200, 200, hintMap);
						MatrixToImageWriter.writeToFile(matrix, filePath.substring(filePath.lastIndexOf('.') + 1),
								new File(filePath));

						logger.info("Method : qrcode function Ends");

					} catch (Exception e) {
						System.err.println(e);
					}
					resp.setMessage("Success");

				}

			}
			logger.info("Method : addWalkinUserRegistration ends");

			return resp;
		}
		
		// Upload image
		public String saveAllImagesyndicate(byte[] imageBytes, String ext) {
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
		/*
		 * get user address	
		 */
			@SuppressWarnings("unchecked")
			@GetMapping("syndicateregd-registeruser-getAddress")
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
			
			/************************** profile picture upload ***************************/
			@PostMapping("syndicateregd-registeruser-profileImage")
			public @ResponseBody JsonResponse<Object> uploadProfileImgsyndicate(@RequestParam("file") MultipartFile inputFile,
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

			@PostMapping("syndicateregd-registeruser-delete-profileImage")
			public @ResponseBody JsonResponse<Object> deleteFilesyndicate(HttpSession session) {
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
	

	// vaccine Tracker
	@GetMapping("/offering-vaccineTracker")
	public String vaccine(Model model) {
		logger.info("Method : vaccine starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : vaccine ends");
		return "ehealth-index/vaaccineimmunizationtracker";
	}

	// preventive health check-up
	@GetMapping("/offering-preventive-healthCheckup")
	public String preventiveHealthCheckup(Model model) {
		logger.info("Method : preventiveHealthCheckup starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : preventiveHealthCheckup ends");
		return "ehealth-index/preventive_health_check-up";
	}

	// mother child tracking
	@GetMapping("/offering-mother-childTracking")
	public String motherChildTracking(Model model) {
		logger.info("Method : motherChildTracking starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : motherChildTracking ends");
		return "ehealth-index/mother_child_tracking";
	}

	// Health Info Exchange
	@GetMapping("/offering-healthInformation")
	public String healthInfo(Model model) {
		logger.info("Method : healthInfo starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : healthInfo ends");
		return "ehealth-index/hie";
	}

	// covid19
	@GetMapping("/offering-covid19")
	public String covid19(Model model) {
		logger.info("Method : covid19 starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : covid19 ends");
		return "ehealth-index/covid-19";
	}

	// advance Stem Cell
	@GetMapping("/offering-advanceStemCell")
	public String advanceStemCell(Model model) {
		logger.info("Method : advanceStemCell starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : advanceStemCell ends");
		return "ehealth-index/advance_stem_cell";
	}

	// single identity digital smart card
	@GetMapping("/offering-singleIdentity-digitalSmartCard")
	public String singleIdentity(Model model) {
		logger.info("Method : singleIdentity starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : singleIdentity ends");
		return "ehealth-index/single_identity_digital_smart_card";
	}

	// Health In formatics Network Value Chain
	@GetMapping("/offering-hivc")
	public String hivc(Model model) {
		logger.info("Method : hivc starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : hivc ends");
		return "ehealth-index/hivc";
	}

	// Health Data Management Solutions
	@GetMapping("/offering-hdms")
	public String hdms(Model model) {
		logger.info("Method : hdms starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : hdms ends");
		return "ehealth-index/hdms";
	}
	// medical in bag
	@GetMapping("/medical-in-bag")
	public String mib(Model model) {
		logger.info("Method : mib starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : mib ends");
		return "ehealth-index/medical-in-bag";
	}

	// Leadership
	@GetMapping("/leadership")
	public String leadership(Model model) {
		logger.info("Method : aboutus starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : aboutus ends");
		return "ehealth-index/leadership";
	}

	// What We Offer
	@GetMapping("/what-we-offer")
	public String offer(Model model) {
		logger.info("Method : aboutus starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : aboutus ends");
		return "ehealth-index/whatweoffer";
	}

	// FAQ
	@GetMapping("/faq")
	public String faq(Model model) {
		logger.info("Method : faq starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : faq ends");
		return "ehealth-index/faq";
	}

	// News
	@GetMapping("/news")
	public String news(Model model) {
		logger.info("Method : news starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : news ends");
		return "ehealth-index/news";
	}

	// contact us
	@GetMapping("/contact-us")
	public String contactus(Model model) {
		logger.info("Method : contactus starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : aboutus ends");
		return "ehealth-index/contactus";
	}

	// Term & Condition
	@GetMapping("/termcondition")
	public String termcondition(Model model) {
		logger.info("Method : termcondition starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : termcondition ends");
		return "ehealth-index/termcondition";
	}
	
	// privacy policy
	@GetMapping("/privacy-policy")
	public String privacypolicy(Model model) {
		logger.info("Method : privacypolicy starts");
		try {
			DropDownModel[] state = restTemplate.getForObject(env.getUserUrl() + "getStateLists-doctor",
					DropDownModel[].class);
			List<DropDownModel> stateList = Arrays.asList(state);
			model.addAttribute("stateList", stateList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : privacypolicy ends");
		return "ehealth-index/privacypolicy";
	}

	/**
	 * Function for welcome page
	 *
	 */
	@GetMapping("/address-wise-registration")
	public String welcomeregd(Model model, String name, @RequestParam("country") String countryId,
			@RequestParam("state") String stateId, @RequestParam("stateName") String StateName,
			@RequestParam("logo") String logo, @RequestParam("cm") String cm, HttpSession session) {
		// public String welcome(Model model) {
		logger.info("Method : / starts");

		try {
			DropDownModel[] role = restTemplate.getForObject(env.getUserUrl() + "getroleUserLists",
					DropDownModel[].class);
			List<DropDownModel> roleUserList = Arrays.asList(role);
			model.addAttribute("roleUserList", roleUserList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		model.addAttribute("countryId", countryId);
		model.addAttribute("stateId", stateId);
		model.addAttribute("stateName", StateName);
		model.addAttribute("logo", logo);
		model.addAttribute("cm", cm);

		logger.info("Method : / ends");
		return "ehealthsystemindex";
	}

	/*******************************
	 * Forgot Password
	 **********************************/
	/**
	 * Function for get otp
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/get-otp")
	public @ResponseBody JsonResponse<Object> getOtp(HttpSession session, @RequestBody DropDownModel dropDownModel) {
		logger.info("Method : getOtp starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			resp = restTemplate.postForObject(env.getApiUrl() + "forgot-password-get-otp", dropDownModel,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}

		if (resp.getCode() == "" && resp.getCode() == null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");

		}
		logger.info("Method : getOtp ends");

		return resp;
	}

	/**
	 * Function for Forgot Password page
	 *
	 */
	@GetMapping("/forgot-password")
	public String forgotePasword(Model model) {
		logger.info("Method : forgotePasword starts");

		logger.info("Method : forgotePasword ends");
		return "ehealthsystemForgotPwd";
	}

	/**
	 * Function for save new password
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/save-new-password")
	public @ResponseBody JsonResponse<Object> saveNewPassword(HttpSession session,
			@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : saveNewPassword starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {

			resp = restTemplate.postForObject(env.getApiUrl() + "change-password", dropDownModel, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});

			resp.setBody(seat);
		} catch (Exception e) {

			e.printStackTrace();
		}

		if (resp.getCode() == "" && resp.getCode() == null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");

		}
		logger.info("Method : saveNewPassword ends");

		return resp;
	}

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/get-district-list" })
	public @ResponseBody JsonResponse<Object> getDistrictLists(@RequestParam Integer state) {
		logger.info("Method : getDistrictLists starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistrictList?id=" + state, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getDistrictLists ends");
		return res;

	}
	// dropdown for City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/get-city-list" })
	public @ResponseBody JsonResponse<Object> getCityLists(@RequestParam String districtid) {
		logger.info("Method : getCityLists starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getCityLists?dist=" + districtid,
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
		logger.info("Method : getCityLists ends");
		return res;

	}

	/**
	 * Function to show register user form
	 *
	 */
	/*
	 * @GetMapping("register") public String addUser(Model model, HttpSession
	 * session) { logger.info("Method : register starts");
	 * 
	 * User user = new User();
	 * 
	 * User form = (User) session.getAttribute("suser");
	 * 
	 * String message = (String) session.getAttribute("message"); if (message !=
	 * null && message != "") { model.addAttribute("message", message); }
	 * 
	 * session.setAttribute("message", "");
	 * 
	 * if (form != null) { form.setUserPassword(null); model.addAttribute("user",
	 * form); session.setAttribute("suser", null); } else {
	 * model.addAttribute("user", user); }
	 * 
	 * logger.info("Method : register ends"); return "register"; }
	 */
	/**
	 * Function to show register user form for ehealthsystem
	 *
	 */
	@GetMapping("/register")
	public String addUserEhealth(Model model, @RequestParam("role") String role, @RequestParam("name") String name,
			@RequestParam("country") String countryId, @RequestParam("state") String stateId,
			@RequestParam("dist") String distId, @RequestParam("city") String cityId, HttpSession session) {
		// public String addUserEhealth(Model model, HttpSession session) {
		logger.info("Method : user starts");

		// drop down for Title list
		try {
			DropDownModel[] title = restTemplate.getForObject(env.getUserUrl() + "geTitleLists", DropDownModel[].class);
			List<DropDownModel> tittleList = Arrays.asList(title);
			model.addAttribute("tittleList", tittleList);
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

		// drop down for Blood Group list
		try {
			DropDownModel[] blood = restTemplate.getForObject(env.getUserUrl() + "getBloodGrpLists",
					DropDownModel[].class);
			List<DropDownModel> bloodGrpList = Arrays.asList(blood);
			model.addAttribute("bloodGrpList", bloodGrpList);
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
		// drop down for Organisation Type
		try {
			DropDownModel[] organisation = restTemplate.getForObject(env.getUserUrl() + "getOrganisationTypeListLists",
					DropDownModel[].class);
			List<DropDownModel> organisationTypeList = Arrays.asList(organisation);
			model.addAttribute("organisationTypeList", organisationTypeList);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("aadhaar", "752084193708");
		JSONObject ob = new JSONObject(map);

//		try {
//			String authToken = getJwtToken.toekn();
//			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/generateOtp";
//			HttpHeaders requestHeaders = new HttpHeaders();
//			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
//			requestHeaders.add("Authorization", "Bearer " + authToken);
//
//			HttpEntity<String> httpEntity = new HttpEntity<String>(ob.toString(), requestHeaders);
//			ResponseEntity<String> st = null;
//			try {
//				st = restTemplate.postForEntity(url, httpEntity, String.class);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//			JSONObject obres = new JSONObject(st.getBody());
//			model.addAttribute("accessToken", obres);
//			logger.info("OTP Response==" + obres);
//
//		} catch (RestClientException e) {
//			e.printStackTrace();
//		}

		User user = new User();

		User form = (User) session.getAttribute("suser");

		String message = (String) session.getAttribute("message");
		if (message != null && message != "") {
			model.addAttribute("message", message);
		}

		session.setAttribute("message", "");

		if (form != null) {
			form.setUserPassword(null);
			model.addAttribute("user", form);
			session.setAttribute("suser", null);
		} else {
			model.addAttribute("user", user);
		}

		model.addAttribute("roleId", role);
		model.addAttribute("roleName", name);
		model.addAttribute("countryId", countryId);
		model.addAttribute("stateId", stateId);
		model.addAttribute("distId", distId);
		model.addAttribute("cityId", cityId);

		logger.info("Method : user ends");
		return "user/registrationFormUser";
	}

	// dropdown for Speciality list
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/user-getSpecialityList" })
	public @ResponseBody JsonResponse<Object> getSpecialityList(@RequestParam Integer role) {
		logger.info("Method : getSpecialityList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getSpecialityList?id=" + role, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getSpecialityList ends");
		return res;
	}
	// dropdown for ORG City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "register-getCityList-org" })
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
	// dropdown for state list on Organisation

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/register-getStateList-org" })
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

	@GetMapping(value = { "register-getDistList-org" })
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
		logger.info("Method : getDistLists ends"+res);
		return res;

	}

	/*
	 * ADD FOR ORGANISATION MODAL
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/register-organisation-add")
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

	// Upload image
	public String saveAllImages(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllImage starts");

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

			Path path = Paths.get(env.getFileUploadEmployee() + imageName1);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName1;
	}
	/*
	 * function for DM dashboard
	 */

	@GetMapping("/dmdashboardacess")
	public String dmDashboard(Model model, HttpSession session) {
		logger.info("Method : user starts");

		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			DmDashboardModel[] region = restTemplate.getForObject(env.getUserUrl() + "dmDashboardGetIdd?id=" + userId1,
					DmDashboardModel[].class);
			List<DmDashboardModel> dmDashboardGetIdd = Arrays.asList(region);
			model.addAttribute("dmDashboardGetIdd", dmDashboardGetIdd);
			model.addAttribute("dmName", dmDashboardGetIdd.get(0).getDmName());
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("Method : user ends");
		return "user/dmDashboard";
	}

	@GetMapping("/DM/dashboard-details")
	public String testReport(Model model, HttpSession session) {
		logger.info("Method :test Registration  starts");

		logger.info("Method : test Registration ends");
		return "user/dmDashboardTotalRegd";
	}

	/*
	 * view dm dashboard count
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("dmdashboard-view-count-acess")
	public @ResponseBody JsonResponse<DmDashboardModel> viewdmDashboardCount(Model model, HttpSession session,
			@RequestParam String countryId, @RequestParam String stateId, @RequestParam String districtId) {

		logger.info("Method : viewdmDashboardCount starts");

		JsonResponse<DmDashboardModel> jsonResponse = new JsonResponse<DmDashboardModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "viewdmDashboardCount?countryId=" + countryId
					+ "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			DmDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<DmDashboardModel>() {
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

		logger.info("Method : viewdmDashboardCount ends");

		return jsonResponse;
	}

	/*
	 * view dm dashboard view total registration(Ag grid)
	 */

	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("dmdashboard-view-regd-acess") public @ResponseBody
	 * List<DmDashboardModel> viewdmDashboardTotalRegd(Model model, HttpSession
	 * session,
	 * 
	 * @RequestParam String countryId, @RequestParam String stateId, @RequestParam
	 * String districtId,
	 * 
	 * @RequestParam String typeId) {
	 * 
	 * logger.info("Method : viewdmDashboardTotalRegd starts");
	 * 
	 * JsonResponse<List<DmDashboardModel>> patientDetails = new
	 * JsonResponse<List<DmDashboardModel>>(); String userId = ""; try { userId =
	 * (String) session.getAttribute("USER_ID"); patientDetails =
	 * restTemplate.getForObject(env.getUserUrl() + "dmDashboardViewRegd?countryId="
	 * + countryId + "&stateId=" + stateId + "&districtId=" + districtId +
	 * "&typeId=" + typeId, JsonResponse.class);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * logger.info("Method : viewdmDashboardTotalRegd ends");
	 * 
	 * return patientDetails.getBody(); }
	 */
	/*
	 * view dm dashboard view total registration(Ag grid)
	 * 
	 */
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("dmdashboard-view-regd") public @ResponseBody
	 * List<DmDashboardModel> viewdmDashboardTotalRegd(Model model, HttpSession
	 * session,
	 * 
	 * @RequestParam String district, @RequestParam String typeId) {
	 * 
	 * logger.info("Method : viewdmDashboardTotalRegd starts");
	 * 
	 * JsonResponse<List<DmDashboardModel>> patientDetails = new
	 * JsonResponse<List<DmDashboardModel>>(); String userId = ""; try { userId =
	 * (String) session.getAttribute("USER_ID"); patientDetails =
	 * restTemplate.getForObject( env.getUserUrl() +
	 * "rest-viewdmDashboardTotalRegd?district=" + district + "&typeId=" + typeId,
	 * JsonResponse.class);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * logger.info("Method : viewdmDashboardTotalRegd ends");
	 * 
	 * return patientDetails.getBody(); }
	 */
	/*
	 * view dm dashboard age wise total test
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("dmdashboard-view-ageWiseTotalTest-acess")
	public @ResponseBody JsonResponse<DmDashboardModel> viewdmDashboardAgeWiseTotalTest(Model model,
			HttpSession session, @RequestParam String countryId, @RequestParam String stateId,
			@RequestParam String districtId) {

		logger.info("Method : viewdmDashboardAgeWiseTotalTest starts");

		JsonResponse<DmDashboardModel> jsonResponse = new JsonResponse<DmDashboardModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate
					.getForObject(env.getUserUrl() + "rest-viewdmDashboardAgeWiseTotalTest?countryId=" + countryId
							+ "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			DmDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<DmDashboardModel>() {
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
		logger.info("Method : viewdmDashboardAgeWiseTotalTest ends");
		return jsonResponse;
	}

	/*
	 * view dm dashboard area wise total test
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-view-areaWiseTotalTest-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardAreaWiseTotalTest(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardAreaWiseTotalTest starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardAreaWiseTotalTest?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		// System.out.println("area wise=========="+res);
		logger.info("Method : viewdmDashboardAreaWiseTotalTest ends");
		return res;
	}

	/*
	 * view dm dashboard disease wise total abnormal
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-view-diseaseWiseTotalAbnormal-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardDiseaseWiseTotalAbnormal(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardDiseaseWiseTotalAbnormal starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardDiseaseWiseTotalAbnormal?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		// System.out.println("Abnormal =========="+res);
		logger.info("Method : viewdmDashboardDiseaseWiseTotalAbnormal ends");
		return res;
	}

	/*
	 * view dm dashboard disease wise total highrisk
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-view-diseaseWiseTotalHighRisk-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardDiseaseWiseTotalHighRisk(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardDiseaseWiseTotalHighRisk starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardDiseaseWiseTotalHighRisk?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		// System.out.println("High Risk =========="+res);
		logger.info("Method : viewdmDashboardDiseaseWiseTotalHighRisk ends");
		return res;
	}

	//////////////////////////////////////////////////////////////// web controller
	//////////////////////////////////////////////////////////////// /////////////////////////////////////////////////////////////////////////
	/*************************************************
	 * function to get pie chart for male and female in dm dashboard
	 */

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-male-female-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardMaleFemale(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardMaleFemale starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardMaleFemale?countryId=" + countryId
					+ "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewdmDashboardMaleFemale ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for normal and abnormal in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-normal-abNormal-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardNormalAbNormal(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardNormalAbNormal starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardNormalAbNormal?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewdmDashboardNormalAbNormal ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for normal and abnormal in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-disease-area-wise-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardAreaWiseCheckUp(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardAreaWiseCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardAreaWiseCheckUp?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewdmDashboardAreaWiseCheckUp ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for Normal Area Wise in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-area-wise-normal-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardAreaWiseNormalCheckUp(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardAreaWiseNormalCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardAreaWiseNormalCheckUp?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewdmDashboardAreaWiseNormalCheckUp ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for High Risk Area Wise in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-area-wise-highrisk-acess" })
	public @ResponseBody JsonResponse<Object> viewdmDashboardAreaWiseHighriskCheckUp(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : viewdmDashboardAreaWiseHighriskCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewdmDashboardAreaWiseHighriskCheckUp?countryId="
					+ countryId + "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewdmDashboardAreaWiseHighriskCheckUp ends");
		return res;
	}

	/************************************************
	 * function to get pie chart for normal and abnormal in dm dashboard /
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/dmdashboard-health-check-up-gender-wise-disease-details-acess" })
	public @ResponseBody JsonResponse<Object> genderWiseDiseaseCount(@RequestParam String countryId,
			@RequestParam String stateId, @RequestParam String districtId) {
		logger.info("Method : genderWiseDiseaseCount starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-genderWiseDiseaseCount?countryId=" + countryId
					+ "&stateId=" + stateId + "&districtId=" + districtId, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : genderWiseDiseaseCount ends");
		return res;

	}

	/*
	 *
	 * PM Dashboard
	 *
	 *
	 */

	/*
	 * function for PM dashboard
	 */

	@GetMapping("/pmdashboard")
	public String pmDashboard(Model model, HttpSession session) {
		logger.info("Method : pmDashboard starts");

		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			DropDownModel[] region = restTemplate.getForObject(env.getUserUrl() + "rest-pmDashboardgetId?id=" + userId1,
					DropDownModel[].class);
			List<DropDownModel> pMDashboardModel = Arrays.asList(region);
			model.addAttribute("pMDashboardModel", pMDashboardModel);
			System.out.println("pMDashboardModel@@@@@@@" + pMDashboardModel);
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Method : pmDashboard ends");
		return "user/pmDashboard";
	}

	/*
	 * View Pm Dashboard Count
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("/pmdashboard-view-count")
	public @ResponseBody JsonResponse<PMDashboardModel> viewpmDashboardCount(Model model, HttpSession session,
			@RequestParam String countryId) {

		logger.info("Method : viewpmDashboardCount starts");

		JsonResponse<PMDashboardModel> jsonResponse = new JsonResponse<PMDashboardModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewpmDashboardCount?countryId=" + countryId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			PMDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<PMDashboardModel>() {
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

		logger.info("Method : viewpmDashboardCount ends");

		return jsonResponse;
	}

	// dropdown for state list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/register-getStateList" })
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

	@GetMapping(value = { "register-getDistList" })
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

	@GetMapping(value = { "register-getCityList" })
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
	 * Organization Name autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "register-autoSearch-organization" })
	public @ResponseBody JsonResponse<UserRegistrationModel> getOrganizationAutoSearchList(Model model,
			@RequestBody String searchValue, @RequestParam Integer role, BindingResult result) {
		logger.info("Method : getOrganizationAutoSearchList starts");
		
		JsonResponse<UserRegistrationModel> res = new JsonResponse<UserRegistrationModel>();

		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-getOrganizationAutoSearchList?id=" + searchValue + "&role=" + role,
					JsonResponse.class);

			/*
			 * resp = restTemplate.getForObject(env.getDoctorUrl() +
			 * "rest-viewDocumentAttachment?id=" + userId + "&rolid=" + demo.get(0),
			 * JsonResponse.class);
			 */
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

	/**
	 * Function to show plan card form for e-healthSystem
	 *
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("/register-planCard")
	public @ResponseBody JsonResponse<List<UserRegistrationModel>> getPlanCard(Model model, @RequestParam String id,
			HttpSession session) {

		logger.info("Method : getPlanCard starts");
		JsonResponse<List<UserRegistrationModel>> jsonResponse = new JsonResponse<List<UserRegistrationModel>>();
		try {
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-getPlanCard?id=" + id,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		List<UserRegistrationModel> type = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<List<UserRegistrationModel>>() {
				});

		jsonResponse.setBody(type);
		String message = (String) session.getAttribute("message");

		if (message != null && message != "") {
			model.addAttribute("message", message);
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : getPlanCard ends");
		return jsonResponse;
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

	/**
	 * Function to add registration user form for e-healthSystem
	 *
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("/register-add-user")
	public @ResponseBody JsonResponse<Object> addUserRegistration(HttpSession session,
			@RequestBody UserRegistrationModel regdModel) {
		logger.info("Method : addUserRegistration starts"+regdModel);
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
System.out.println("PATIENT"+regdModel.getPatientId());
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
								logger.info("mdsss"+msg);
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
					logger.info("mdsss"+msg);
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

	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @PostMapping("/register-add-user") public @ResponseBody JsonResponse<Object>
	 * addUserRegistration(HttpSession session,
	 * 
	 * @RequestBody UserRegistrationModel regdModel) {
	 * logger.info("Method : addUserRegistration starts"); // int n = 8; // String
	 * pass = AutoPasswordGenerator.getAlphaNumericString(n); String pass =
	 * "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
	 * JsonResponse<Object> resp = new JsonResponse<Object>();
	 * 
	 * // QR CODE
	 * 
	 * String file = null; BigInteger UId = regdModel.getPatientId();
	 * 
	 * try { String ccode = null; String scode = null; if
	 * (regdModel.getCountryCode() != null) {
	 * 
	 * ccode = regdModel.getCountryCode().toString(); ccode = ccode.substring(0, 2);
	 * scode = regdModel.getStateCode().toString(); if(scode.length()==1) { scode =
	 * "0"+scode; } scode = scode.substring(0, 2); } else { ccode = "10"; scode =
	 * "50"; }
	 * 
	 * 
	 * String randomNumber = generateRandom(12); String genCode =
	 * ccode.concat(scode).concat(randomNumber);
	 * 
	 * BigInteger pId = new BigInteger(genCode); regdModel.setPatientId(pId);
	 * 
	 * // QR CODE
	 * 
	 * file = "QR" + pId + ".png";
	 * 
	 * 
	 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
	 * regdModel.setPassword(pass); }
	 * 
	 * regdModel.setPassword(pass);
	 * 
	 * // QR CODE
	 * 
	 * regdModel.setqRFileName(file);
	 * 
	 * MultipartFile inputFile = (MultipartFile)
	 * session.getAttribute("registerProfileImg"); byte[] bytes; String imageName =
	 * null;
	 * 
	 * if (inputFile != null) { try { bytes = inputFile.getBytes(); String[]
	 * fileType = inputFile.getContentType().split("/"); imageName =
	 * saveAllImage(bytes, fileType[1]);
	 * 
	 * regdModel.setFileProfileimg(imageName); } catch (IOException e1) {
	 * e1.printStackTrace(); } }
	 * 
	 * 
	 * String imageName = ""; regdModel.setFileProfileimg(imageName);
	 * 
	 * resp = restTemplate.postForObject(env.getUserUrl() +
	 * "rest-addUserRegistration", regdModel, JsonResponse.class); ObjectMapper
	 * mapper = new ObjectMapper();
	 * 
	 * List<UserRegistrationModel> seat = mapper.convertValue(resp.getBody(), new
	 * TypeReference<List<UserRegistrationModel>>() { });
	 * 
	 * resp.setBody(seat); } catch (Exception e) {
	 * 
	 * e.printStackTrace(); }
	 * 
	 * if (resp.getMessage() != "" && resp.getMessage() != null) {
	 * resp.setCode(resp.getMessage()); resp.setMessage("Unsuccess"); }
	 * 
	 * // QR CODE
	 * 
	 * else { String msg =
	 * "Welcome to eHealthSystem. You are registered successfully! Your UserId is "
	 * +regdModel.getPatientId()+" or "+regdModel.getMob()
	 * +" and password is User@123 ";
	 * 
	 * String encodemsg = null; try { encodemsg = URLEncoder.encode(msg, "UTF-8" );
	 * } catch (UnsupportedEncodingException e2) { // TODO Auto-generated catch
	 * block e2.printStackTrace(); }
	 * 
	 * try { CommonUsed.sendSMS(regdModel.getMob(), encodemsg); } catch
	 * (ClientProtocolException e1) { // TODO Auto-generated catch block
	 * e1.printStackTrace(); } catch (IOException e1) { // TODO Auto-generated catch
	 * block e1.printStackTrace(); }
	 * 
	 * String qrdata = "UniqueId : " + regdModel.getPatientId() + "\nMobile : " +
	 * regdModel.getMob() + "\nName : " + regdModel.getfName() + "  " +
	 * regdModel.getlName();
	 * 
	 * try { String qrCodeData = qrdata; String filePath = env.getUserqrcodeUrl() +
	 * file;
	 * 
	 * String charset = "UTF-8";// "ISO-8859-1";
	 * 
	 * Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new
	 * HashMap<EncodeHintType, ErrorCorrectionLevel>();
	 * 
	 * hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
	 * BitMatrix matrix = new MultiFormatWriter().encode(new
	 * String(qrCodeData.getBytes(charset), charset), BarcodeFormat.QR_CODE, 200,
	 * 200, hintMap); MatrixToImageWriter.writeToFile(matrix,
	 * filePath.substring(filePath.lastIndexOf('.') + 1), new File(filePath));
	 * 
	 * logger.info("Method : qrcode function Ends");
	 * 
	 * } catch (Exception e) { System.err.println(e); } resp.setMessage("Success");
	 * 
	 * } logger.info("Method : addUserRegistration ends");
	 * 
	 * return resp; }
	 */
	// Upload image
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

	/**
	 * Function to add registration Prof form for e-healthSystem
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/register-add-Professional")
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
	
			logger.info("password===" + password);
			String pass = null;
			if (!StringUtil.isNull(password)) {
				pass = passwordEncoder.encode(password);
				logger.info("encodedPassword===" + pass);
			}
			regdModel.setPassword(pass);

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
					+ resp.getBody()  +" and Password is " + password
					+" By Team eHEalthSystem";
			
			
			logger.info("mgs"+msg);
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

	/************************** profile picture upload ***************************/
	@PostMapping("/register-add-details-upload-profileImage")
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

	@PostMapping("/register-add-details-delete-profileImage")
	public @ResponseBody JsonResponse<Object> deleteFile(HttpSession session) {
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

	@PostMapping("/register-add-details-upload-file")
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

	/**
	 * Function show login form
	 *
	 */
	@GetMapping("/login")
	public String login(Model model, HttpSession session) {
		logger.info("Method : login starts");

		String message = (String) session.getAttribute("loginMessage");

		if (message != null && message != "") {
			model.addAttribute("loginMessage", message);
			session.setAttribute("loginMessage", null);
		}

		logger.info("Method : login starts");
		// return "app_index";
		// return "nerp-login";
		// return "nerp_home";
		return "ehealthsystemlogin";
	}

	/**
	 * Function show index page after login
	 *
	 */

	@GetMapping("access-denied")
	public String accessDenied(Model model, HttpSession session) {
		logger.info("Method : access-denied starts");

		logger.info("Method : access-denied ends");
		return "accessDenied";
	}

	/**
	 * Function to logout user
	 *
	 */
	@GetMapping("logout")
	public String logout(Model model, HttpSession session) {
		logger.info("Method : access-denied Starts");

		session.invalidate();

		logger.info("Method : access-denied ends");
		return "redirect:";
	}

	/**
	 * Function to post register user form
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("addUser")
	public String addUserForm(@ModelAttribute User user, Model model, HttpSession session) {
		logger.info("Method POST : addUser starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		try {
			String enc = user.getUserPassword();
			if (enc != null && enc != "") {
				enc = passwordEncoder.encode(enc);
				user.setUserPassword(enc);
			}

			jsonResponse = restTemplate.postForObject(env.getUserUrl() + "registerUser", user, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != "") {
			session.setAttribute("message", jsonResponse.getMessage());
			session.setAttribute("suser", user);
			return "redirect:register";
		}

		logger.info("Method POST : addUser ends");
		return "redirect:login";
	}

	/**
	 * for dashboard index page
	 * 
	 * @param model
	 * @param session
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("/index")
	public String index(Model model, HttpSession session, HttpServletRequest request) {
		logger.info("Method : index starts");

		String dashboard = (String) session.getAttribute("DASHBOARD");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = null;
		String ip = request.getRemoteAddr();
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		String userAgent = request.getHeader("user-agent");

		String browserName = "";
		String browserVer = "";
		if (userAgent.contains("Chrome")) { // checking if Chrome
			String substring = userAgent.substring(userAgent.indexOf("Chrome")).split(" ")[0];
			browserName = substring.split("/")[0];
			browserVer = substring.split("/")[1];
		}

		if (userAgent.contains("Firefox")) { // Checking if Firefox
			String substring = userAgent.substring(userAgent.indexOf("Firefox")).split(" ")[0];
			browserName = substring.split("/")[0];
			browserVer = substring.split("/")[1];
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "browserdDetails-ehealths?userId=" + userId + "&ip="
					+ ip + "&browserName=" + browserName, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : index  extend-index ends");
		// return dashboard;
		return "new-index";
		// return "extend-index";
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/index-wrong-credentials")
	public @ResponseBody JsonResponse<Object> wrongCredential(Model model, HttpSession session,
			HttpServletRequest request, @RequestParam String userId, @RequestParam String wrong) {
		logger.info("Method : wrongCredential starts");

		String dashboard = (String) session.getAttribute("DASHBOARD");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		// String userId = null;
		String ip = request.getRemoteAddr();
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		String userAgent = request.getHeader("user-agent");

		String browserName = "";
		String browserVer = "";
		if (userAgent.contains("Chrome")) { // checking if Chrome
			String substring = userAgent.substring(userAgent.indexOf("Chrome")).split(" ")[0];
			browserName = substring.split("/")[0];
			browserVer = substring.split("/")[1];
		}

		if (userAgent.contains("Firefox")) { // Checking if Firefox
			String substring = userAgent.substring(userAgent.indexOf("Firefox")).split(" ")[0];
			browserName = substring.split("/")[0];
			browserVer = substring.split("/")[1];
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "browserdDetails-ehealths-wrongcredential?userId="
					+ userId + "&ip=" + ip + "&browserName=" + browserName + "&wrong=" + wrong, JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : wrongCredential starts" + resp);
		return resp;
	}
	// @SuppressWarnings("unchecked")
	// @PostMapping(value = { "index-sales-report" })
	// public @ResponseBody JsonResponse<MapModel1> getSalesReportGraph(Model model)
	// {
	// logger.info("Method : getSalesReportGraph starts");
	// JsonResponse<MapModel1> res = new JsonResponse<MapModel1>();
	//
	// try {
	// res = restTemplate.getForObject(env.getRestaurantUrl() + "dbSalesReport",
	// JsonResponse.class);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// if (res.getMessage() != null) {
	// res.setCode(res.getMessage());
	// res.setMessage("Unsuccess");
	// } else {
	// res.setMessage("success");
	// }
	// logger.info("Method : getSalesReportGraph ends");
	//
	// return res;
	// }
	//
	// @SuppressWarnings("unchecked")
	// @PostMapping(value = { "index-order-report" })
	// public @ResponseBody JsonResponse<MapModel1> getOrderReportGraph(Model model)
	// {
	// logger.info("Method : getOrderReportGraph starts");
	// JsonResponse<MapModel1> res = new JsonResponse<MapModel1>();
	//
	// try {
	// res = restTemplate.getForObject(env.getRestaurantUrl() + "dbOrderReport",
	// JsonResponse.class);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// if (res.getMessage() != null) {
	// res.setCode(res.getMessage());
	// res.setMessage("Unsuccess");
	// } else {
	// res.setMessage("success");
	// }
	// logger.info("Method : getOrderReportGraph ends");
	//
	// return res;
	// }

	// for order status page

	// @GetMapping("/order-status")
	// public String dashboard(Model model) {
	// logger.info("Method : /dashboard starts");
	//
	// try {
	// OrderStatusModel[] order = restTemplate.getForObject(env.getRestaurantUrl() +
	// "getOrderStatus",
	// OrderStatusModel[].class);
	// List<OrderStatusModel> orderList1 = Arrays.asList(order);
	//
	// model.addAttribute("orderList1", orderList1);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// OrderStatusModel[] order2 = restTemplate.getForObject(env.getRestaurantUrl()
	// + "getOrderStatusReady",
	// OrderStatusModel[].class);
	// List<OrderStatusModel> orderList2 = Arrays.asList(order2);
	//
	// model.addAttribute("orderList2", orderList2);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// try {
	// OrderStatusModel[] discount =
	// restTemplate.getForObject(env.getRestaurantUrl() + "getDiscountDetails",
	// OrderStatusModel[].class);
	// List<OrderStatusModel> discountList = Arrays.asList(discount);
	//
	// for (int i = 0; i < discountList.size(); i++) {
	// if (i % 4 == 0) {
	// discountList.get(i).setStatus("bg1.jpg");
	// discountList.get(i).setDiscountImage("offer.png");
	// } else if (i % 4 == 1) {
	// discountList.get(i).setStatus("bg2.jpg");
	// discountList.get(i).setDiscountImage("offer2.png");
	// } else if (i % 4 == 2) {
	// discountList.get(i).setStatus("bg3.jpg");
	// discountList.get(i).setDiscountImage("offer3.png");
	// } else {
	// discountList.get(i).setStatus("bg4.jpg");
	// discountList.get(i).setDiscountImage("offer4.png");
	// }
	// }
	//
	// model.addAttribute("discountList", discountList);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// logger.info("Method : /dashboard ends");
	// return "dashboard";
	// // return "app_index";
	// }

	/**
	 * Web Controller for view all assigned kitchen to restaurant
	 *
	 */
	// @SuppressWarnings("unchecked")
	// @GetMapping("/restaurant/kitchen-staff-order-details")
	// public String getKitchenStaffOrderDetails(@RequestParam String id, Model
	// model) {
	//
	// logger.info("Method : getKitchenStaffOrderDetails starts");
	//
	// DataTableRequest tableRequest = new DataTableRequest();
	//
	// try {
	// // String UserId = (String) session.getAttribute("USER_ID");
	//
	// tableRequest.setParam1(id);
	// // tableRequest.setUserId(UserId);
	//
	// JsonResponse<List<KitchenStaffFoodOrderListModel>> jsonResponse = new
	// JsonResponse<List<KitchenStaffFoodOrderListModel>>();
	//
	// jsonResponse = restTemplate.postForObject(env.getKitchenUrl() +
	// "getFoodListForView", tableRequest,
	// JsonResponse.class);
	//
	// ObjectMapper mapper = new ObjectMapper();
	//
	// List<KitchenStaffFoodOrderListModel> assignTS =
	// mapper.convertValue(jsonResponse.getBody(),
	// new TypeReference<List<KitchenStaffFoodOrderListModel>>() {
	// });
	//
	// String s = "";
	//
	// for (KitchenStaffFoodOrderListModel m : assignTS) {
	//
	// byte[] pId = Base64.getEncoder().encode(m.getFoodOrderId().getBytes());
	//
	// /*
	// * m.
	// * setFoodOrderId("<a data-toggle='modal' title='View' data-target='#myModal1'
	// href='javascript:void(0)' onclick='viewInModel(\""
	// * + new String(pId) + "\")'>"+m.getFoodOrderId()+"</a>");
	// */
	//
	// s = s + "<a href='javascript:void(0)'" + " onclick='printPDF(\"" + new
	// String(pId)
	// + "\")' ><i class=\"fa fa-download\" title=\"PDF\"
	// style=\"color:#d00c08;font-size:24px;\"></i></a>&nbsp;&nbsp;";
	//
	// if (m.getFoodPrepareStatus() == 1) {
	// s = s + "<a href='javascript:void(0)'" + " onclick='changePrepareStatus(\"" +
	// new String(pId)
	// + "\")' ><i class=\"fa fa-cutlery\" title=\"Receive\"
	// style=\"color:#e30f0f;font-size:24px;\"></i></a>&nbsp;&nbsp;";
	// } else {
	// if (m.getKitchenStatus() == 1) {
	//
	// s = s + "<a href='javascript:void(0)'" + " onclick='changeKitchenStatus(\"" +
	// new String(pId)
	// + "\")' ><i class=\"fa fa-times-circle\" title=\"In Progress\"
	// style=\"color:#e30f0f;font-size:24px;\"></i></a>&nbsp;&nbsp;";
	//
	// } else if (m.getKitchenStatus() == 2) {
	//
	// s = s + "<a href='javascript:void(0)'"
	// + "' onclick='' ><i class=\"fa fa-check-circle\" title=\"Ready To Delivered\"
	// style=\"color:#090;cursor:
	// context-menu;font-size:24px;\"></i></a>&nbsp;&nbsp;";
	// }
	// }
	//
	// m.setAction(s);
	// s = "";
	//
	// }
	// model.addAttribute("orderData", assignTS);
	// model.addAttribute("storeId", id);
	// JsonResponse<Object> res = new JsonResponse<Object>();
	//
	// try {
	// res = restTemplate.getForObject(env.getKitchenUrl() + "getOrderSummary?id=" +
	// id, JsonResponse.class);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// ObjectMapper mapper1 = new ObjectMapper();
	//
	// List<KitchenItemDetailsModel> itemSummery =
	// mapper1.convertValue(res.getBody(),
	// new TypeReference<List<KitchenItemDetailsModel>>() {
	// });
	// model.addAttribute("itemSummery", itemSummery);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// logger.info("Method : getKitchenStaffOrderDetails ends");
	// return "kitchen/gocool-get-kitchen-order-status";
	// }

	/**
	 * Web Controller - Get details For Modal
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "/restaurant/kitchen-staff-order-details-modal" })
	public @ResponseBody JsonResponse<Object> modalQuotation(Model model, @RequestBody String index,
			BindingResult result) {

		logger.info("Method : summaryModal starts");
		JsonResponse<Object> res = new JsonResponse<Object>();

		try {
			res = restTemplate.getForObject(env.getKitchenUrl() + "getOrderSummary?id=" + index, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}

		logger.info("Method : summaryModal ends");
		return res;
	}

	/**
	 * for dashboard index page
	 * 
	 * @param model
	 * @param session
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("/index-get-function-list/{id}")
	public String getMenuDetails(Model model, HttpSession session, @PathVariable String id) {
		logger.info("Method : index starts");
		List<Module> module = new ArrayList<Module>();
		List<Function> funDetails = new ArrayList<Function>();
		String activityUrl = "";
		try {

			module = (List<Module>) session.getAttribute("MENU");
			if (module != null && module.size() > 0) {
				List<Module> fList = module.stream().filter(s -> s.getModuleId().equals(id))
						.collect(Collectors.toList());
				if (!fList.isEmpty()) {
					funDetails = fList.get(0).getModule();
					for (Function a : funDetails) {
						if (a.getFunction() != null) {
							a.setDefaultUrl(a.getFunction().get(0).getActivity());
						}

					}
				}

				session.setAttribute("funList", funDetails);
				session.setAttribute("moduleId", id);
				if (!funDetails.isEmpty()) {
					activityUrl = funDetails.get(0).getFunction().get(0).getActivity();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : index  extend-index ends");

		// return "extend-index2";
		// return "redirect:view-my-dashboard";
		return "redirect:" + activityUrl;

	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/index-get-activity-list" })
	public @ResponseBody JsonResponse<List<Activity>> getActivityList(@RequestParam String funId,
			@RequestParam String moduleId, HttpSession session) {
		logger.info("Method : getActivityList starts");

		JsonResponse<List<Activity>> res = new JsonResponse<List<Activity>>();
		List<Activity> activityList = new ArrayList<Activity>();

		try {
			List<Module> module = new ArrayList<Module>();
			try {

				module = (List<Module>) session.getAttribute("MENU");
				if (module != null && module.size() > 0) {
					List<Module> fList = module.stream().filter(s -> s.getModuleId().equals(moduleId))
							.collect(Collectors.toList());
					if (fList != null) {
						List<Function> funDetails = (List<Function>) fList.get(0).getModule().stream()
								.filter(a -> a.getFunctionId().equals(funId)).collect(Collectors.toList());
						activityList = funDetails.get(0).getFunction();
					}

				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			res.setBody(activityList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getActivityList ends");
		return res;
	}

	/**
	 * for dashboard index page
	 * 
	 * @param model
	 * @param session
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("/index-get-function-list-resp")
	public @ResponseBody JsonResponse<List<Function>> getFunctionDetails(Model model, HttpSession session,
			@RequestParam String moduleId) {
		logger.info("Method : getFunctionDetails starts");

		JsonResponse<List<Function>> res = new JsonResponse<List<Function>>();
		List<Activity> activityList = new ArrayList<Activity>();

		List<Module> module = new ArrayList<Module>();
		List<Function> funDetails = new ArrayList<Function>();
		String activityUrl = "";
		try {

			module = (List<Module>) session.getAttribute("MENU");
			if (module != null && module.size() > 0) {
				List<Module> fList = module.stream().filter(s -> s.getModuleId().equals(moduleId))
						.collect(Collectors.toList());
				if (!fList.isEmpty()) {
					funDetails = fList.get(0).getModule();
					for (Function a : funDetails) {
						if (a.getFunction() != null) {
							a.setDefaultUrl(a.getFunction().get(0).getActivity());
							a.setDefaultUrlId(a.getFunction().get(0).getActivityId());
						}

					}
				}

				session.setAttribute("funList", funDetails);
				session.setAttribute("moduleId", moduleId);
				if (!funDetails.isEmpty()) {
					activityUrl = funDetails.get(0).getFunction().get(0).getActivity();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		res.setBody(funDetails);
		logger.info("Method : getFunctionDetails ends");
		// return "extend-index2";
		return res;

	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/index-get-module-list" })
	public @ResponseBody JsonResponse<List<Module>> getModuleDetails(Model model, HttpSession session,
			@RequestParam String moduleId) {
		logger.info("Method : getModuleDetails starts");

		JsonResponse<List<Module>> res = new JsonResponse<List<Module>>();

		List<Module> module = (List<Module>) session.getAttribute("MENU");

		res.setBody(module);
		logger.info("Method : getModuleDetails ends");

		return res;

	}

	@SuppressWarnings("unchecked")
	@PostMapping("/index-get-avl-function-list")
	public @ResponseBody JsonResponse<ActivityAvlFunctionModel> getAvlFunctionByActivityRole(
			@RequestBody List<DropDownModel> data, HttpSession session) {
		logger.info("Method : updateModule starts");

		JsonResponse<ActivityAvlFunctionModel> resp = new JsonResponse<ActivityAvlFunctionModel>();

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "getAvlFunctionByActivityRole", data,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		String message = resp.getMessage();

		if (message != null && message != "") {

		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : getAvlFunctionByActivityRole starts");
		return resp;
	}

	/**
	 * Function to check connection
	 *
	 */
	@GetMapping("error")
	public String error(Model model, HttpSession session) {
		logger.info("Method : error starts");

		logger.info("Method : error ends");
		return "error";
	}

	/*
	 * Mobile API for EhealthCard
	 * 
	 */

	@GetMapping("download-ehealthcard")
	public String ehealthcardDetails(Model model, HttpSession session, @RequestParam String userid) {
		logger.info("Method : ehealthcardDetailsApi starts");
		byte[] encodeByte = Base64.getDecoder().decode(userid.getBytes());
		String userId = (new String(encodeByte));
		try {
			EHealthCardModel title = restTemplate
					.getForObject(env.getUserUrl() + "getEhealthCardInformation?id=" + userId, EHealthCardModel.class);
			EHealthCardModel cardDetails = title;
			model.addAttribute("cardDetails", cardDetails);

			ObjectMapper mapper = new ObjectMapper();
			EHealthCardModel eHealthCardDetails = mapper.convertValue(cardDetails,
					new TypeReference<EHealthCardModel>() {

					});
			String profilePath = null;
			String qRPath = null;
			String path1="";
			System.out.println("cardDetailscardDetails" + cardDetails);
			
			Map<String, String> map = new HashMap<String, String>();

			map.put("REG_UID", cardDetails.getPatientId());
			map.put("PATIENT_NAME", cardDetails.getCardHldrName());
			map.put("GENDER", cardDetails.getGender());
			map.put("DOB", cardDetails.getDob());
			String qrdata = map.toString();
			if (eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "") {
				profilePath = "../assets/eHealth/images/noimage_card.jpg";
			} else {
				profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
			}

			String file1 = "QR" + eHealthCardDetails.geteHealthCardNo() + new Date().getTime() + ".png";
			System.out.println("file1" + file1);

			try {
				String qrCodeData = qrdata;

				String filePath = env.getUserqrcodeUrl() + file1;
				
				System.out.println("@@@@"+filePath);

				String charset = "UTF-8";// "ISO-8859-1";

				Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();

				hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
				BitMatrix matrix = new MultiFormatWriter().encode(new String(qrCodeData.getBytes(charset), charset),
						BarcodeFormat.QR_CODE, 200, 200, hintMap);

				MatrixToImageWriter.writeToFile(matrix, filePath.substring(filePath.lastIndexOf('.') + 1),
						new File(filePath));

			} catch (Exception e) {
				System.err.println(e);
			}

			path1 = env.getUserqrcodeUrl() + file1;
			String path2 = env.getBaseURL() + "document/qrcode/" + file1;

			model.addAttribute("qrdate", path2);

			/*
			 * if (eHealthCardDetails.getQrCode() == null || eHealthCardDetails.getQrCode()
			 * == "") { qRPath= "../assets/eHealth/images/nagobaba.png";
			 * 
			 * qRPath = env.getBaseURL() + "document/qrcode/" +
			 * eHealthCardDetails.getQrCode(); } else { qRPath = env.getBaseURL() +
			 * "document/qrcode/" + eHealthCardDetails.getQrCode(); }
			 */

			model.addAttribute("profileimg", profilePath);
			model.addAttribute("qRCode", path2);
			

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : ehealthcardDetailsApi ends");
		return "patient/patientidcard";
	}
	
	/*abhacard mobile*/
	
	@GetMapping("download-abhaidcard")
	public String abhaidCardDetails(Model model, HttpSession session, @RequestParam String userid) {
		logger.info("Method : abhaidCardDetailsApi starts"+userid);
		byte[] encodeByte = Base64.getDecoder().decode(userid.getBytes());
		String userId = (new String(encodeByte));
		String path1 = "";
		try {
			EHealthCardModel title = restTemplate
					.getForObject(env.getUserUrl() + "getabhaCardInformation-mobile?id=" + userId, EHealthCardModel.class);
			EHealthCardModel cardDetails = title;
			
			model.addAttribute("cardDetails", cardDetails);

			ObjectMapper mapper = new ObjectMapper();
			EHealthCardModel eHealthCardDetails = mapper.convertValue(cardDetails,
					new TypeReference<EHealthCardModel>() {

					});
			String profilePath = null;
			String qRPath = null;
			Map<String, String> map = new HashMap<String, String>();
			
			map.put("ABHA_ID", title.getAbhaHealthId());
			map.put("REG_UID", title.getPatientId());
			map.put("PATIENT_NAME", title.getCardHldrName());
			map.put("GENDER", title.getGender());
			map.put("DOB", title.getDob());
			map.put("MOB", title.getMobile());
			map.put("DISTRICT", title.getDistName());
			map.put("HEALTHID", title.getStateName());
			map.put("COUNTRY", title.getCountryName());
			String qrdata = map.toString();
		System.out.println("aaaaaaaaaaaaaaaaa---------"+map);
			if (eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "") {
				profilePath = "../assets/eHealth/images/noimage_card.jpg";
			} else {
				profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
			}

			String file1 = "QR" + eHealthCardDetails.getPatientId() + new Date().getTime() + ".png";
			System.out.println("file1" + file1);

			try {
				String qrCodeData = qrdata;

				String filePath = env.getUserqrcodeUrl() + file1;
				
				System.out.println("@@@@"+filePath);

				String charset = "UTF-8";// "ISO-8859-1";

				Map<EncodeHintType, ErrorCorrectionLevel> hintMap = new HashMap<EncodeHintType, ErrorCorrectionLevel>();

				hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
				BitMatrix matrix = new MultiFormatWriter().encode(new String(qrCodeData.getBytes(charset), charset),
						BarcodeFormat.QR_CODE, 200, 200, hintMap);

				MatrixToImageWriter.writeToFile(matrix, filePath.substring(filePath.lastIndexOf('.') + 1),
						new File(filePath));

			} catch (Exception e) {
				System.err.println(e);
			}

			path1 = env.getUserqrcodeUrl() + file1;
			
			String path2 = env.getBaseURL() + "document/qrcode/" + file1;

			model.addAttribute("qrdate", path2);
			logger.info(path2);

			model.addAttribute("profileimg", profilePath);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : abhaidCardDetailsApi ends");
		return "patient/abhaidCardMobile";
	}


	/****************************************************
	 * CM DASHBOARD
	 ****************************************************/
	/*
	 * function for CM dashboard
	 */

	// @GetMapping("/cmdashboard")
	// public String cmDashboard(Model model, HttpSession session) {
	// logger.info("Method : user starts");
	//
	// String userId1 = (String) session.getAttribute("USER_ID");
	// try {
	// CmDashboardModel[] region = restTemplate.getForObject(env.getUserUrl() +
	// "cmDashboardGetIdd?id=" + userId1,
	// CmDashboardModel[].class);
	// List<CmDashboardModel> cmDashboardGetIdd = Arrays.asList(region);
	// model.addAttribute("cmDashboardGetIdd", cmDashboardGetIdd);
	// System.out.println("cmDashboardGetIdd@@@@@@@"+cmDashboardGetIdd);
	// } catch (RestClientException e) { // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	//
	// logger.info("Method : user ends");
	// return "user/cmDashboard";
	// }
	/*
	 * view cm dashboard count
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-view-count")
	public @ResponseBody JsonResponse<CmDashboardModel> viewcmDashboardCount(Model model, HttpSession session,
			@RequestParam String stateId) {

		logger.info("Method : viewcmDashboardCount starts");

		JsonResponse<CmDashboardModel> jsonResponse = new JsonResponse<CmDashboardModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "viewcmDashboardCount?stateId=" + stateId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			CmDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<CmDashboardModel>() {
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

		logger.info("Method : viewcmDashboardCount ends");

		return jsonResponse;
	}
	/*
	 * view dm dashboard view total registration(Ag grid)
	 */

	/*
	 * view cm dashboard age wise total test
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("cmdashboard-view-ageWiseTotalTest")
	public @ResponseBody JsonResponse<CmDashboardModel> viewcmDashboardAgeWiseTotalTest(Model model,
			HttpSession session, @RequestParam String stateId) {

		logger.info("Method : viewcmDashboardAgeWiseTotalTest starts");

		JsonResponse<CmDashboardModel> jsonResponse = new JsonResponse<CmDashboardModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardAgeWiseTotalTest?stateId=" + stateId, JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			CmDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<CmDashboardModel>() {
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
		logger.info("Method : viewcmDashboardAgeWiseTotalTest ends");
		return jsonResponse;
	}

	/*
	 * view cm dashboard area wise total test
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-view-areaWiseTotalTest" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardAreaWiseTotalTest(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardAreaWiseTotalTest starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardAreaWiseTotalTest?stateId=" + stateId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : viewcmDashboardAreaWiseTotalTest ends");
		return res;
	}

	/*
	 * view dm dashboard disease wise total highrisk
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-view-diseaseWiseTotalHighRisk" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardDiseaseWiseTotalHighRisk(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardDiseaseWiseTotalHighRisk starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardDiseaseWiseTotalHighRisk?stateId=" + stateId,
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
		// System.out.println("High Risk =========="+res);
		logger.info("Method : viewcmDashboardDiseaseWiseTotalHighRisk ends");
		return res;
	}

	/*
	 * view cm dashboard disease wise total abnormal
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-view-diseaseWiseTotalAbnormal" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardDiseaseWiseTotalAbnormal(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardDiseaseWiseTotalAbnormal starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardDiseaseWiseTotalAbnormal?stateId=" + stateId,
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
		// System.out.println("Abnormal =========="+res);
		logger.info("Method : viewcmDashboardDiseaseWiseTotalAbnormal ends");
		return res;
	}

	//////////////////////////////////////////////////////////////// web controller
	//////////////////////////////////////////////////////////////// /////////////////////////////////////////////////////////////////////////
	/*************************************************
	 * function to get pie chart for male and female in cm dashboard
	 */

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-health-check-up-male-female" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardMaleFemale(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardMaleFemale starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewcmDashboardMaleFemale?stateId=" + stateId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewcmDashboardMaleFemale ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for normal and abnormal in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-health-check-up-normal-abNormal" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardNormalAbNormal(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardNormalAbNormal starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewcmDashboardNormalAbNormal?stateId=" + stateId,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewcmDashboardNormalAbNormal ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for disease-area-wise in cm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-health-check-up-disease-area-wise" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardAreaWiseCheckUp(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardAreaWiseCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewcmDashboardAreaWiseCheckUp?stateId=" + stateId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewcmDashboardAreaWiseCheckUp ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for Normal Area Wise in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-health-check-up-area-wise-normal" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardAreaWiseNormalCheckUp(@RequestParam String stateId) {
		logger.info("Method : viewcmDashboardAreaWiseNormalCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardAreaWiseNormalCheckUp?stateId=" + stateId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewcmDashboardAreaWiseNormalCheckUp ends");
		return res;

	}

	/*************************************************
	 * function to get pie chart for High Risk Area Wise in dm dashboard
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/cmdashboard-health-check-up-area-wise-highrisk" })
	public @ResponseBody JsonResponse<Object> viewcmDashboardAreaWiseHighriskCheckUp(@RequestParam String stateId) {
		logger.info("Method : viewdmDashboardAreaWiseHighriskCheckUp starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewcmDashboardAreaWiseHighriskCheckUp?stateId=" + stateId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			List<DropDownModel> dataList = mapper.convertValue(res.getBody(), new TypeReference<List<DropDownModel>>() {
			});

			Double sum = 0.0;
			for (DropDownModel m : dataList) {
				sum = sum + Double.parseDouble(m.getKey());
			}
			for (DropDownModel m : dataList) {
				Double key = Double.parseDouble(m.getKey());
				Double percent = (key / sum) * 100;
				m.setCode(percent.toString());
			}
			res.setBody(dataList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");
		}
		logger.info("Method : viewcmDashboardAreaWiseHighriskCheckUp ends");
		return res;

	}

	// guest- user registratioin
	@GetMapping("/guest-register")
	public String userRegistration(Model model) {
		logger.info("Method : userRegistration starts");
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : userRegistration ends");
		return "user/guest-register";
	}

	@SuppressWarnings("unchecked")
	@PostMapping("/guest-register-generate-otp")
	public @ResponseBody JsonResponse<Object> generateOtp(HttpSession session,
			@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : generateOtp starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		session.setAttribute("USER_MOBILE", dropDownModel.getCode());
		String usermob = (String) session.getAttribute("USER_MOBILE");
		dropDownModel.setCode(usermob);
		try {
			resp = restTemplate.postForObject(env.getDoctorUrl() + "emergency-access-get-otp", dropDownModel,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});
			resp.setBody(seat);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getCode() == "" && resp.getCode() == null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : generateOtp ends");
		return resp;
	}

	// guest regd
	@SuppressWarnings("unchecked")
	@PostMapping("/guest-register-doctor-regd")
	public @ResponseBody JsonResponse<Object> guestRegd(HttpSession session,
			@RequestBody GuestRegdModel guestRegdModel) {
		logger.info("Method : guestRegd starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String password = GenerateRandomValue.generateAlphanumericWithSpecialCharacter(8);
		logger.info("password===" + password);
		String pass = null;
		if (!StringUtil.isNull(password)) {
			pass = passwordEncoder.encode(password);
			logger.info("encodedPassword===" + pass);
		}
		// String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
		guestRegdModel.setPassWord(pass);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-guestRegd", guestRegdModel, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});
			resp.setBody(seat);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getCode() == "" && resp.getCode() == null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			if (resp.getMessage().equals("")) {
				String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
						+ resp.getBody()  +" and Password is " + password
						+" By Team eHEalthSystem";
				String encodemsg = null;
				try {
					encodemsg = URLEncoder.encode(msg, "UTF-8");
				} catch (UnsupportedEncodingException e2) {
					// TODO Auto-generated catch block
					e2.printStackTrace();
				}
				try {
					CommonUsed.sendSMS(guestRegdModel.getMobileno(), encodemsg);
				} catch (ClientProtocolException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				resp.setMessage("Success");
			}
		}
		// System.out.println("resp==="+resp);
		logger.info("Method : guestRegd ends");

		return resp;
	}

	/*************************************************
	 *  
	 */
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/get-profile-swap" })
	public @ResponseBody JsonResponse<Object> profileSwap(@RequestParam String id) {
		logger.info("Method : profileSwap starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-profileSwap?id=" + id, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : profileSwap ends");
		return res;

	}

	@Autowired
	CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;

	@SuppressWarnings("unchecked")
	@GetMapping("/login-swap")
	public @ResponseBody JsonResponse<Object> loginswap(Model model, HttpServletRequest request,
			HttpServletResponse response, HttpSession session, @RequestParam String id) throws IOException {
		logger.info("Method : loginswap starts");

		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		String userId = (new String(encodeByte));

		// Authentication auth = null;
		User user = null;
		JsonResponse<User> jsonResponse = new JsonResponse<User>();
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			try {
				logger.info("Method : loginswap starts");
				jsonResponse = restTemplate.getForObject(env.getUserUrl() + "getUserByUsername?username=" + userId,
						JsonResponse.class);

				ObjectMapper mapper = new ObjectMapper();
				user = mapper.convertValue(jsonResponse.getBody(), User.class);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			/*
			 * new CustomUserDetails(user); UsernamePasswordAuthenticationToken authReq =
			 * new UsernamePasswordAuthenticationToken(user.getUser(), pw); auth =
			 * authManager.authenticate(authReq);
			 * SecurityContextHolder.getContext().setAuthentication(auth);
			 */
			try {
				customAuthenticationSuccessHandler.onAuthenticationSuccess(request, response, user);
				resp.setMessage("success");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				response.sendRedirect("patient/patientDashboard");
			}

			//
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(resp);
		logger.info("Method : loginswap ends");
		return resp;
	}

	/*
	 * View User Interest
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("/register-view-interest")
	public @ResponseBody JsonResponse<List<UserRegistrationModel>> viewUserInterest(Model model, HttpSession session) {

		logger.info("Method : viewUserInterest starts");
		JsonResponse<List<UserRegistrationModel>> resp = new JsonResponse<List<UserRegistrationModel>>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-view-interest", JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("viewUserInterest: " + e.getMessage());
		}

		if (resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Success");
		} else {
			resp.setMessage("Unsuccess");
		}
		logger.info("viewUserInterest: " + resp);
		logger.info("Method : viewUserInterest ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/login-send-otp" })
	public @ResponseBody JsonResponse<Object> getOTPForLogin(@RequestParam String mobile, HttpSession session)
			throws ClientProtocolException, IOException {
		logger.info("Method : getOTPForLogin starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		// String otp = "1234";
		String otp = GenerateRandomValue.generateRandom(4);
		String message = SMSGatewayMessage.OTP;
		message = message.replace("{otp}", otp);
		res.setCode(otp);
		session.setAttribute("OTP", passwordEncoder.encode(otp));

		if (!StringUtil.isNull((String) session.getAttribute("OTP"))) {
			String encodemsg;
			System.out.println("message ==> "+message);
			/*
			 * message = "Dear Sagar, Your OTP is 1234, \r\n" + "Team eHealthSystem.";
			 */
			System.out.println("message ==> "+message);
			try {
				encodemsg = URLEncoder.encode(message, "UTF-8");
				CommonUsed.sendSMS(mobile, encodemsg);
				logger.info("encodemsg"+encodemsg);
				res.setMessage("success");
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				res.setMessage("Something Went Wrong.");
			}

		}
		logger.info("Method : getOTPForLogin ends");
		return res;

	}

	@SuppressWarnings("unchecked")
	@GetMapping("/login-clear-otp-column")
	public @ResponseBody JsonResponse<Object> loginClearOTP(Model model, HttpServletRequest request,
			HttpServletResponse response, HttpSession session, @RequestParam String mobile) throws IOException {
		logger.info("Method : loginClearOTP starts");

		byte[] encodeByte = Base64.getDecoder().decode(mobile.getBytes());
		String userId = (new String(encodeByte));

		logger.info("Mobile Number====" + userId);

		session.setAttribute("OTP", null);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		if (StringUtil.isNull((String) session.getAttribute("OTP"))) {
			resp.setMessage("success");
		}
		logger.info("Method : loginClearOTP ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/user-account-check")
	public @ResponseBody JsonResponse<Object> checkUserAccount(@RequestParam String uhid,
			@RequestParam String username) {
		JsonResponse<Object> resp = new JsonResponse<Object>();
		logger.info("Method : checkUserAccount starts");
		try {
			resp = restTemplate.getForObject(
					env.getApiUrl() + "get-otp-for-username?uhid=" + uhid + "&username=" + username,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("checkUserAccount Error: " + e.getMessage());
		}
		logger.info("Method : checkUserAccount ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("/update-user-account")
	public @ResponseBody JsonResponse<Object> updateUserAccount(@RequestParam String uhid,
			@RequestParam String username) {
		JsonResponse<Object> resp = new JsonResponse<Object>();
		logger.info("Method : checkUserAccount starts");
		UsernameModel usernameModel = new UsernameModel();
		usernameModel.setUhid(uhid);
		usernameModel.setUsername(username);
		try {
			resp = restTemplate.postForObject(env.getApiUrl() + "post-update-username", usernameModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("updateUserAccount Error: " + e.getMessage());
		}
		logger.info("Method : checkUserAccount ends");
		return resp;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	@GetMapping(value = { "/get-generate-otp-aadhaar" })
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
			System.out.println("obbbjjeessttt-----"+ob);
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

	@GetMapping(value = { "/get-txnid-for-otp-verification" })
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

	@GetMapping(value = { "/get-txnid-for-mobile-verification" })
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

	@GetMapping(value = { "/get-txnid-for-mobile-verification-otp" })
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
			System.out.println("httpEntityhttpEntityhttpEntityhttpEntity--"+url+httpEntity);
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
		logger.info("Data for APi" + mapAbhaId.toString());
		try {
			String authToken = getJwtToken.toekn();
			String url = "https://healthidsbx.abdm.gov.in/api/v1/registration/aadhaar/createHealthIdWithPreVerified";
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.add(HttpHeaders.CONTENT_TYPE, "application/json");
			requestHeaders.add("Authorization", "Bearer " + authToken);

			HttpEntity<String> httpEntity = new HttpEntity<String>(obAbhaId.toString(), requestHeaders);
			ResponseEntity<String> stAbhaId = null;
			logger.info("OTP ResponseFinal==" + httpEntity.toString());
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
	
	@GetMapping("/customlogin")
	public String CustomLogin(Model model, @RequestParam String username, @RequestParam String redirectUrl, HttpSession session) {
		logger.info("Method : /customlogin starts");
		try {
//			String URL = env.getEhs_auth_url();
//			HttpHeaders headers = new HttpHeaders();
//			headers.set("Authorization", "Bearer "+token);
//			HttpEntity<String> entity = new HttpEntity<>("body", headers);
//			String response = restTemplate.postForObject(URL, entity, String.class);
//			JSONObject respObj = new JSONObject(response);
//			JSONObject body = respObj.getJSONObject("body");
//			JSONObject user = body.getJSONObject("user");
			model.addAttribute("username", username);
			model.addAttribute("password", "MasterPswd");
			model.addAttribute("redirectUrl", redirectUrl != null ? redirectUrl : "");
			session.setAttribute("redirectUrl",redirectUrl != null ? redirectUrl : "");
		} catch (Exception e) {
			e.printStackTrace();
			return "redirect:login";
		}
		logger.info("Method : /customlogin ends");
		return "nerp_custom_login";
	}	

}
