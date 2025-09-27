package nirmalya.aathithya.webmodule.vlelab.controller;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import java.net.URLEncoder;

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
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;
import nirmalya.aathithya.webmodule.util.GenerateRandomValue;
import nirmalya.aathithya.webmodule.util.GetJwtToken;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;

@Controller
@RequestMapping(value = { "vlelab/" })
public class VleLabWalkinUserController {
	Logger logger = LoggerFactory.getLogger(VleLabWalkinUserController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	GetJwtToken getJwtToken;

	/*
	 * Get Mapping for view-lab-walkin
	 */

	@GetMapping("view-walkin-user")
	public String viewWalkinUser(Model model, HttpSession session) {
		logger.info("Method : viewWalkinUser starts");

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
		// return "lab/demo";
		return "vlelab/walkinUserRegistration";
	}
	/*
	 * get user address	
	 */
		@SuppressWarnings("unchecked")
		@GetMapping("view-walkin-user-getAddress")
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
	// dropdown for state list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/view-walkin-user-getStateList" })
	public @ResponseBody JsonResponse<Object> getStateListss(@RequestParam Integer country) {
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

	@GetMapping(value = { "view-walkin-user-getDistList" })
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

	@GetMapping(value = { "view-walkin-user-getCityList" })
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
	
	public static String generateRandom(int length) {
		Random random = new Random();
		char[] digits = new char[length];
		digits[0] = (char) (random.nextInt(9) + '1');
		for (int i = 1; i < length; i++) {
			digits[i] = (char) (random.nextInt(10) + '0');
		}
		return new String(digits);
	}

	/**
	 * Function to add registration walkinUser form for e-healthSystem
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/view-walkin-user-add-user")
	public @ResponseBody JsonResponse<Object> addUserRegistration(HttpSession session,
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
				// String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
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
					userId = (String) session.getAttribute("USER_ID");
					regdModel.setCreatedBy(userId);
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
							logger.info("msg in esle===" + msg);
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
		logger.info("Method : addWalkinUserRegistration ends");

		return resp;
	}

/*	@SuppressWarnings("unchecked")
	@PostMapping("/view-walkin-user-add-user")
	public @ResponseBody JsonResponse<Object> addWalkInUserRegistration(HttpSession session,
			@RequestBody UserRegistrationModel regdModel) {
		logger.info("Method : addWalkInUserRegistration starts");
		// int n = 8;
		// String pass = AutoPasswordGenerator.getAlphaNumericString(n);
		String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
		String userId = "";
		JsonResponse<Object> resp = new JsonResponse<Object>();

		// QR CODE

		String file = null;
		BigInteger UId = regdModel.getPatientId();

		try {
			String ccode = null;
			String scode = null;
			if (regdModel.getCountryCode() != null) {

				ccode = regdModel.getCountryCode().toString();
				ccode = ccode.substring(0, 2);
				scode = regdModel.getStateCode().toString();
				if(scode.length()==1) {
					scode = "0"+scode;
				}
				scode = scode.substring(0, 2);
			} else {
				ccode = "10";
				scode = "50";
			}


			String randomNumber = generateRandom(12);
			String genCode = ccode.concat(scode).concat(randomNumber);

			BigInteger pId = new BigInteger(genCode);
			regdModel.setPatientId(pId);

			// QR CODE

			file = "QR" + pId + ".png";

			
			 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
			 * regdModel.setPassword(pass); }
			 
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
					imageName = saveAllImage(bytes, fileType[1]);

					regdModel.setFileProfileimg(imageName);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}

			
			 * String imageName = ""; regdModel.setFileProfileimg(imageName);
			 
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
			String msg = "Welcome to eHealthSystem. You are registered successfully! Your UserId is "
					+ regdModel.getPatientId() + " or " + regdModel.getMob() + " and password is User@123 ";

			String encodemsg = null;
			try {
				encodemsg = URLEncoder.encode(msg, "UTF-8" );
			} catch (UnsupportedEncodingException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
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
			String qrdata = "UniqueId : " + regdModel.getPatientId() + "\nMobile : " + regdModel.getMob() + "\nName : "
					+ regdModel.getfName() + "  " + regdModel.getlName();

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
		logger.info("Method : addWalkInUserRegistration ends");

		return resp;
	}*/
	/*@SuppressWarnings("unchecked")

	@PostMapping("/view-walkin-user-add-user")
	public @ResponseBody JsonResponse<Object> addWalkinUserRegistration(HttpSession session,

			@RequestBody UserRegistrationModel regdModel) {
		logger.info("Method : addWalkinUserRegistration starts"); // int n = 8;
		// String pass = AutoPasswordGenerator.getAlphaNumericString(n); String
		String pass = "$2a$10$SkYOZORZ4PUSURzL1fmvk.RcUwCfLk/R826sxBXKx/ZZyoQvkcaa6";
		String userId = "";
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			String ccode = null;
			String scode = null;
			if (regdModel.getCountryCode() != null) {

				ccode = regdModel.getCountryCode().toString();
				ccode = ccode.substring(0, 2);
				scode = regdModel.getStateCode().toString();
				scode = scode.substring(0, 2);
			} else {
				ccode = "10";
				scode = "50";
			}

			String randomNumber = generateRandom(12);
			String genCode = ccode.concat(scode).concat(randomNumber);

			BigInteger pId = new BigInteger(genCode);
			regdModel.setPatientId(pId);

			
			 * if (pass != null && pass != "") { pass = passwordEncoder.encode(pass);
			 * regdModel.setPassword(pass); }
			 
			regdModel.setPassword(pass);

			userId = (String) session.getAttribute("USER_ID");
			regdModel.setCreatedBy(userId);

			MultipartFile inputFile = (MultipartFile) session.getAttribute("registerProfileImg");
			byte[] bytes;
			String imageName = null;

			if (inputFile != null) {
				try {
					bytes = inputFile.getBytes();
					String[] fileType = inputFile.getContentType().split("/");
					imageName = saveAllImage(bytes, fileType[1]);
					System.out.println(imageName);

					regdModel.setFileProfileimg(imageName);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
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
			resp.setMessage("Success");
		}
		logger.info("Method : addWalkinUserRegistration ends");

		return resp;
	}*/

	// Upload image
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
	@PostMapping("/view-walkin-user-upload-profileImage")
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

	@PostMapping("/view-walkin-user-delete-profileImage")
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
	@SuppressWarnings({ "unchecked", "unused" })
	@GetMapping(value = { "/view-walkin-user-get-generate-otp-aadhaar" })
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

	@GetMapping(value = { "/view-walkin-user-get-txnid-for-otp-verification" })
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

	@GetMapping(value = { "/view-walkin-user-get-txnid-for-mobile-verification" })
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

	@GetMapping(value = { "/view-walkin-user-get-txnid-for-mobile-verification-otp" })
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
}
