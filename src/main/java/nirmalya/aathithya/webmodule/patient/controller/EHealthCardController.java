package nirmalya.aathithya.webmodule.patient.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.PdfGeneratatorUtil;
import nirmalya.aathithya.webmodule.patient.model.EHealthCardModel;

@Controller
@RequestMapping(value = "user/")
public class EHealthCardController {
	Logger logger = LoggerFactory.getLogger(EHealthCardController.class);
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PdfGeneratatorUtil pdfGeneratorUtil;
	
	@GetMapping("ehealthcard-download")
	public String ehealthcardDetails(Model model, HttpSession session) {
		logger.info("Method : ehealthcardDetails starts");

		String userId = "";
		String path1 = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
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

			String file1 = "QR" + eHealthCardDetails.getPatientId() + new Date().getTime() + ".png";

			try {
				String qrCodeData = qrdata;

				String filePath = env.getUserqrcodeUrl() + file1;
				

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
			System.out.println("profilePath------------"+profilePath);
			model.addAttribute("qRCode", path2);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		//DeleteQrImage.getDeleteImage(path1);
		logger.info("Method : ehealthcardDetails ends");
		return "patient/ehealthCard";
	}
	/*********************** pdf download****************/
	@GetMapping("ehealthcard-download-pdf")
	public void ehealthCardPdfDownload(HttpSession session, HttpServletResponse response) {
		logger.info("Method : ehealthCardPdfDownload starts");

		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		 
		EHealthCardModel title = new EHealthCardModel();
		try {
			 title = restTemplate.getForObject(env.getUserUrl() + "getEhealthCardInformation?id=" + userId, EHealthCardModel.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		Map<String, Object> data = new HashMap<String, Object>();
		data.put("cardDetails", title);

		Map<String, String> map = new HashMap<String, String>();

		map.put("REG_UID", title.getPatientId());
		map.put("PATIENT_NAME", title.getCardHldrName());
		map.put("GENDER", title.getGender());
		map.put("DOB", title.getDob());
		String qrdata = map.toString();
		ObjectMapper mapper = new ObjectMapper();
		EHealthCardModel eHealthCardDetails = mapper.convertValue(title,
				new TypeReference<EHealthCardModel>() {
				});
		
		
		String profilePath = null;
		String qRPath = null;
		String path1="";
		if(eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "" )
		{
			profilePath= "../assets/eHealth/images/user_img.jpg";
		}else {
			profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
		}
		
		
		if(eHealthCardDetails.getQrCode() == null || eHealthCardDetails.getQrCode() == "" ) {
			qRPath= "../assets/eHealth/images/not_qrcode1.jpg";
		}else {
			qRPath = env.getBaseURL() + "document/qrcode/" + eHealthCardDetails.getQrCode();
		}
		
		
		logger.info("qRPath"+qRPath);
		data.put("qrdate", qRPath);
		
		String bg1 = env.getBaseURL()+"assets/images/indiaFlag.png";
		String bg2 = env.getBaseURL()+"assets/images/ehealth.png";
		String bg3 = env.getBaseURL()+"assets/images/cardbg02.png";
		String icon1 = env.getBaseURL()+"assets/images/ico-1.png";
		String icon2 = env.getBaseURL()+"assets/images/ico-2.png";
		String icon3 = env.getBaseURL()+"assets/images/ico-3.png";
		String organ = env.getBaseURL()+"assets/images/organ-donor.png";
		
		
		data.put("bg1", bg1);
		data.put("bg2", bg2);
		data.put("bg3", bg3);
		data.put("icon1", icon1);
		data.put("icon2", icon2);
		data.put("icon3", icon3);
		data.put("organ", organ);
		System.out.println("datadata-----------"+data);
		
		data.put("profileimg", profilePath);
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=healthCard.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/eHealthCard-pdf-download", data);
			InputStream in = new FileInputStream(file);
			fileData = IOUtils.toByteArray(in);
			response.setContentLength(fileData.length);
			response.getOutputStream().write(fileData);
			response.getOutputStream().flush();

		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : ehealthCardPdfDownload ends");
		
	}
	/*********************** pdf download****************/
	@GetMapping("mobile-ehealthcard-download-pdf")
	public void ehealthCardPdfDownloadmobile(HttpSession session, HttpServletResponse response, @RequestParam ("idd") String encodedid) {
		logger.info("Method : ehealthCardPdfDownload starts");
		
		String userId = "";
		
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedid.getBytes());
		userId = (new String(encodeByte1));
		EHealthCardModel title = new EHealthCardModel();
		try {
			title = restTemplate.getForObject(env.getUserUrl() + "getEhealthCardInformation-mobile?id=" + userId, EHealthCardModel.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		Map<String, Object> data = new HashMap<String, Object>();
		data.put("cardDetails", title);
		
		ObjectMapper mapper = new ObjectMapper();
		EHealthCardModel eHealthCardDetails = mapper.convertValue(title,
				new TypeReference<EHealthCardModel>() {
		});
		
		
		String profilePath = null;
		String qRPath = null;
		String path1="";
		if(eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "" )
		{
			profilePath= "../assets/eHealth/images/user_img.jpg";
		}else {
			profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
		}
		
		
		if(eHealthCardDetails.getQrCode() == null || eHealthCardDetails.getQrCode() == "" ) {
			qRPath= "../assets/eHealth/images/not_qrcode1.jpg";
		}else {
			qRPath = env.getBaseURL() + "document/qrcode/" + eHealthCardDetails.getQrCode();
		}
		
		
		logger.info("qRPath"+qRPath);
		data.put("qrdate", qRPath);
		
		String bg1 = env.getBaseURL()+"assets/images/indiaFlag.png";
		String bg2 = env.getBaseURL()+"assets/images/ehealth.png";
		String bg3 = env.getBaseURL()+"assets/images/cardbg02.png";
		String icon1 = env.getBaseURL()+"assets/images/ico-1.png";
		String icon2 = env.getBaseURL()+"assets/images/ico-2.png";
		String icon3 = env.getBaseURL()+"assets/images/ico-3.png";
		String organ = env.getBaseURL()+"assets/images/organ-donor.png";
		
		
		data.put("bg1", bg1);
		data.put("bg2", bg2);
		data.put("bg3", bg3);
		data.put("icon1", icon1);
		data.put("icon2", icon2);
		data.put("icon3", icon3);
		data.put("organ", organ);
		System.out.println("datadata-----------"+data);

		
		data.put("profileimg", profilePath);
		
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=healthCard.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/eHealthCard-pdf-download", data);
			InputStream in = new FileInputStream(file);
			fileData = IOUtils.toByteArray(in);
			response.setContentLength(fileData.length);
			response.getOutputStream().write(fileData);
			response.getOutputStream().flush();
			
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : ehealthCardPdfDownload ends");
		
	}
	///////////////********** abha card view ******///////////////

	@GetMapping("abhaidCard-download")
	public String abhaidCardDetails(Model model, HttpSession session) {
		logger.info("Method : abhaidCardDetails starts");

		String userId = "";
		String path1 = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			EHealthCardModel title = restTemplate
					.getForObject(env.getUserUrl() + "getabhaCardInformation?id=" + userId, EHealthCardModel.class);
			EHealthCardModel cardDetails = title;
			System.out.println("data in abhaaaaaaaaa======"+title);
			model.addAttribute("cardDetails", cardDetails);

			ObjectMapper mapper = new ObjectMapper();
			EHealthCardModel eHealthCardDetails = mapper.convertValue(cardDetails,
					new TypeReference<EHealthCardModel>() {

					});
			String profilePath = null;
			String qRPath = null;
			Map<String, String> map = new HashMap<String, String>();

			
			map.put("ABHA_ID", cardDetails.getAbhaHealthId());
			map.put("REG_UID", cardDetails.getPatientId());
			map.put("PATIENT_NAME", cardDetails.getCardHldrName());
			map.put("GENDER", cardDetails.getGender());
			map.put("DOB", cardDetails.getDob());
			map.put("MOB", cardDetails.getMobile());
			map.put("DISTRICT", cardDetails.getDistName());
			map.put("HEALTHID", cardDetails.getStateName());
			map.put("COUNTRY", cardDetails.getCountryName());
			String qrdata = map.toString();
			System.out.println("data in abhaaaaaaaaa======"+map);
			if (eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "") {
				profilePath = "../assets/eHealth/images/noimage_card.jpg";
			} else {
				profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
			}
			logger.info("profilePath"+profilePath);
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
		//DeleteQrImage.getDeleteImage(path1);
		logger.info("Method : abhaidCardDetails ends");
		return "patient/abhaidCardNew";
	}

	/************************************Pdf Donload For ABHA CARd*********************************************************/
	
	/*********************** pdf download ****************/
	@GetMapping("abhaIdCard-download-pdf")
	public void abhaIdCardPdfDownload(HttpSession session, HttpServletResponse response,@RequestParam ("id") String encodedid) {
		logger.info("Method : abhaIdCardPdfDownload starts"+encodedid);

		String userId = "";

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedid.getBytes());
		userId = (new String(encodeByte1));
		EHealthCardModel title = new EHealthCardModel();
		System.out.println("IDDDDDDDDDDDDDDDDDDDDDDDDDDDDDD_______----"+userId);	
		try {
			 title = restTemplate.getForObject(env.getUserUrl() + "getabhaCardInformation?id=" + userId, EHealthCardModel.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		Map<String, Object> data = new HashMap<String, Object>();
		data.put("cardDetails", title);

		Map<String, String> map = new HashMap<String, String>();

		
		
		map.put("ABHA_ID", title.getAbhaHealthId());
		map.put("REG_UID", title.getPatientId());
		map.put("PATIENT_NAME", title.getCardHldrName());
		map.put("GENDER", title.getGender());
		map.put("DOB", title.getDob());
		map.put("MOB", title.getMobile());
		map.put("DISTRICT", title.getDistName());
		map.put("STATE", title.getStateName());
		map.put("COUNTRY", title.getCountryName());
		String qrdata = map.toString();
		ObjectMapper mapper = new ObjectMapper();
		EHealthCardModel eHealthCardDetails = mapper.convertValue(title,
				new TypeReference<EHealthCardModel>() {
				});
		
		
		String profilePath = null;
		String qRPath = null;
		String path1="";
		if(eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "" )
		{
			profilePath= "../assets/eHealth/images/user_img.jpg";
		}else {
			profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
		}
		String bg1 = env.getBaseURL()+"assets/eHealth/images/abhacard.jpg";
		String file1 = "QR" + eHealthCardDetails.getPatientId() + new Date().getTime() + ".png";
		
		
		if(eHealthCardDetails.getQrCode() == null || eHealthCardDetails.getQrCode() == "" ) {
			qRPath= "../assets/eHealth/images/not_qrcode1.jpg";
		}else {
			qRPath = env.getBaseURL() + "document/qrcode/" + eHealthCardDetails.getQrCode();
		}
		
		
		
		
		
		data.put("qRCode", qRPath);
		data.put("bg1", bg1);
		data.put("profileimg", profilePath);
		logger.info("qr pathhhhhh------------"+data);
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=abhaCard.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/abhaidCard-pdf-download-new", data);
			InputStream in = new FileInputStream(file);
			fileData = IOUtils.toByteArray(in);
			response.setContentLength(fileData.length);
			response.getOutputStream().write(fileData);
			response.getOutputStream().flush();

		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : abhaIdCardPdfDownload ends");
		
	}
	
	
	/////Abha pdf download///////////
	
	@GetMapping("mobile-abhaIdCard-download-pdf")
	public void abhacardPdfDownloadmobile(HttpSession session, HttpServletResponse response, @RequestParam ("iddmobile") String encodedid) {
		logger.info("Method : ehealthCardPdfDownload starts");
		
		String userId = "";
		
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedid.getBytes());
		userId = (new String(encodeByte1));
		EHealthCardModel title = new EHealthCardModel();
		try {
			title = restTemplate.getForObject(env.getUserUrl() + "getabhaCardInformation-mobile?id=" + userId, EHealthCardModel.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		Map<String, Object> data = new HashMap<String, Object>();
		data.put("cardDetails", title);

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
		ObjectMapper mapper = new ObjectMapper();
		EHealthCardModel eHealthCardDetails = mapper.convertValue(title,
				new TypeReference<EHealthCardModel>() {
				});
		
		
		String profilePath = null;
		String qRPath = null;
		String path1="";
		if(eHealthCardDetails.getProfileImg() == null || eHealthCardDetails.getProfileImg() == "" )
		{
			profilePath= "../assets/eHealth/images/user_img.jpg";
		}else {
			profilePath = env.getBaseURL() + "document/profile/" + eHealthCardDetails.getProfileImg();
		}
	//	String bg1 = env.getBaseURL()+"assets/eHealth/images/abhacard.jpg";
		String file1 = "QR" + eHealthCardDetails.getPatientId() + new Date().getTime() + ".png";
		
		
		if(eHealthCardDetails.getQrCode() == null || eHealthCardDetails.getQrCode() == "" ) {
			qRPath= "../assets/eHealth/images/not_qrcode1.jpg";
		}else {
			qRPath = env.getBaseURL() + "document/qrcode/" + eHealthCardDetails.getQrCode();
		}
		
		///assets/images/top-header-with-icons.png
		
		String bg9 = env.getBaseURL()+"assets/images/top-header-with-icons.png";
		
		
		data.put("qRCode", qRPath);
	//	data.put("bg1", bg1);
		data.put("bg9", bg9);
		logger.info("bg9"+bg9);
		data.put("profileimg", profilePath);
		logger.info("qr pathhhhhh------------"+data);
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=abhaCard.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/abhaidCard-pdf-download-new", data);
			InputStream in = new FileInputStream(file);
			fileData = IOUtils.toByteArray(in);
			response.setContentLength(fileData.length);
			response.getOutputStream().write(fileData);
			response.getOutputStream().flush();

		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : ehealthCardPdfDownload ends");
		
	}
	
	
}
