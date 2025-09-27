 package nirmalya.aathithya.webmodule.patient.controller;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.IOUtils;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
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
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import nirmalya.aathithya.webmodule.common.pagination.DataTableRequest;
import nirmalya.aathithya.webmodule.common.utils.DeleteQrImage;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.common.utils.PdfGeneratatorUtil;
import nirmalya.aathithya.webmodule.gatepass.controller.PdfGatePassController;
import nirmalya.aathithya.webmodule.patient.model.APIAiplNadiModel;
import nirmalya.aathithya.webmodule.patient.model.LabTestReportModel;

/**
 * @author Nirmalya Labs
 *
 */
@Controller
@RequestMapping(value = "user/")
public class PdfTestReportController {
	Logger logger = LoggerFactory.getLogger(PdfTestReportController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PdfGeneratatorUtil pdfGeneratorUtil;

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-patient-test-report-pdf-download" })
	public void generateAssignedAssetPdf(HttpServletResponse response, Model model,HttpSession session,
			@RequestParam("id") String encodedParam1,@RequestParam("id2") String id2) {
		
		logger.info("Method : testReport starts");

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

		String param1 = (new String(encodeByte1));

		JsonResponse<List<LabTestReportModel>> jsonResponse = new JsonResponse<List<LabTestReportModel>>();
		DataTableRequest tableRequest = new DataTableRequest();

		tableRequest.setParam1(param1);

		try { 
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-getTestTetailss?id=" + param1+"&id2="+id2,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			
			List<LabTestReportModel> gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<LabTestReportModel>>() {
					});

			
			jsonResponse.setBody(gatPatientdetails);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<LabTestReportModel> gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<List<LabTestReportModel>>() {
				});
		System.out.println("ffrg444A"+gatPatientdetails);
		Map<String, Object> data = new HashMap<String, Object>();
		
		//String qrdata = env.getBaseURL()+"/user/view-patient-test-report-pdf-download?id="+encodedParam1+"&id2="+gatPatientdetails.get(0).getTestDate();
		String qrdata = env.getBaseURL()+"user/view-patient-test-report-merge?id="+encodedParam1+"&id2="+id2;
			
		System.out.println("qrdata"+qrdata);
		
		
		
		String file1 ="QR"+gatPatientdetails.get(0).getPatientId()+new Date().getTime()+".png";
		System.out.println("file1"+file1);
		String file2 = gatPatientdetails.get(0).getDigital_signature();
		System.out.println("file2"+file2);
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
		
		String path1 = env.getUserqrcodeUrl()+file1;				
		String path2 = env.getBaseURL() + "document/qrcode/" + file1;
		System.out.println("sdefrvrd"+path2);
		String path3 = env.getBaseURL() + "document/profile/" + file2;
		
		//System.out.println("sdefrvrd"+path3);
		data.put("image", path2);
		data.put("digitalimage", path3);
		data.put("gatPatientdetails", gatPatientdetails);
	
	


		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=TestReport.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/test-report-pdf-download", data);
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
		
		DeleteQrImage.getDeleteImage(path1);
		logger.info("Method : testReport ends");
	}
	/***************************** Lab Report Download  ******************************/
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "/view-patient-test-report-pdf-download-pdf" })
	public void generateAssignedAssetPdfForLab(HttpServletResponse response, Model model,HttpSession session,
			@RequestParam("id") String encodedParam1) {
		logger.info("Method : generateAssignedAssetPdfForLab starts");

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

		String param1 = (new String(encodeByte1));

		JsonResponse<List<LabTestReportModel>> jsonResponse = new JsonResponse<List<LabTestReportModel>>();
		DataTableRequest tableRequest = new DataTableRequest();

		tableRequest.setParam1(param1);
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "getpatienttestdetails?id=" + param1,
					JsonResponse.class);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<LabTestReportModel> gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<List<LabTestReportModel>>() {
				});
		Map<String, Object> data = new HashMap<String, Object>();
		
		String path1 = env.getBaseURL() + "assets/images/e.png";

		data.put("image", path1);
		data.put("gatPatientdetails", gatPatientdetails);
	
	
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=TestReport.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/test-report-pdf-download", data);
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
		logger.info("Method : generateAssignedAssetPdfForLab ends");
	}
	
		@SuppressWarnings({ "unchecked", "deprecation" })
		@GetMapping("view-patient-test-report-pdf-download-digital")
		public String viewtestReport(HttpServletResponse response, Model model,HttpSession session,
				@RequestParam("id") String encodedParam1,@RequestParam("id2") String id2) {
		logger.info("Method : viewtestReport starts");

		byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

		String param1 = (new String(encodeByte1));
		
		byte[] encodeByte2 = Base64.getDecoder().decode(id2.getBytes());
		String date1 = (new String(encodeByte2));

		JsonResponse<List<LabTestReportModel>> jsonResponse = new JsonResponse<List<LabTestReportModel>>();
		DataTableRequest tableRequest = new DataTableRequest();
		tableRequest.setParam1(param1);
		tableRequest.setParam2(date1);
		try { 
			
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-getTestTetailss?id=" + param1+"&id2="+date1,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			
			List<LabTestReportModel> gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<LabTestReportModel>>() {
					});
		jsonResponse.setBody(gatPatientdetails);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		
		ObjectMapper mapper = new ObjectMapper();

		List<LabTestReportModel> gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<List<LabTestReportModel>>() {
				});
		
		Map<String, Object> data = new HashMap<String, Object>();
		
		String qrdata = env.getBaseURL()+"/user/view-patient-test-report-pdf-download-digital?id="+encodedParam1+"&id2="+gatPatientdetails.get(0).getTestDate();
	
		String file1 ="QR"+gatPatientdetails.get(0).getPatientId()+new Date().getTime()+".png";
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
		
		String path2 = env.getBaseURL() + "document/qrcode/" + file1;
		

		jsonResponse.setBody(gatPatientdetails);
	
		model.addAttribute("gatPatientdetails", gatPatientdetails);
		logger.info("Method : viewtestReport ends");
		return "patient/testReportDigital";
	}
	
	//pdf test report new pdf download
	    public static ByteBuffer getAsByteArray(URL url) throws IOException {
	        ByteArrayOutputStream tmpOut = new ByteArrayOutputStream();

	        URLConnection connection = url.openConnection();
	        int contentLength = connection.getContentLength();
	        InputStream in = url.openStream();
	        byte[] buf = new byte[512];
	        int len;
	        while (true) {
	            len = in.read(buf);
	            if (len == -1) {
	                break;
	            }
	            tmpOut.write(buf, 0, len);
	        }
	        tmpOut.close();
	        ByteBuffer bb = ByteBuffer.wrap(tmpOut.toByteArray(), 0, tmpOut.size());
	        // Lines below used to test if file is corrupt
	        // FileOutputStream fos = new FileOutputStream("C:\\abc.pdf");
	        // fos.write(tmpOut.toByteArray());
	        return bb;
	    }
	    @SuppressWarnings("unchecked")
	 		@GetMapping(value = "view-patient-test-report-merge")
	 		public void mergeTestReport(HttpServletResponse response, Model model,HttpSession session,
	 				@RequestParam("id") String encodedParam1,@RequestParam("id2") String id2,	@RequestParam("pname") Optional<String> pname) {
	 	    	logger.info("Method : mergeTestReport starts");
	 	    	String pdfname = null;
	 	    	String ecgname = null;
	 	    	String mergepdfname = null;
	 	    	String paramPatientNames = null;
	 	    	 if (pname.isPresent()) {
	 	    			byte[] encodeBytepname = Base64.getDecoder().decode(pname.get().getBytes());
	 	      		  paramPatientNames = (new String(encodeBytepname));
	 	    		
	 	          }
	 	    	  else
	 	    	  {
	 	    		  paramPatientNames="Test Report";
	 	    	  }
	 	    
	     		
	 	    	  LocalDateTime datetime = LocalDateTime.now();
	 	    	String url = env.getBaseURL()+"user/view-patient-test-report-pdf-download?id="+encodedParam1+"&id2="+id2;
	 	    	System.out.println("URL"+url);
	     		byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());
	     		String param1 = (new String(encodeByte1));
	     		String[] arr1 = id2.split("-");
	     		String data1 = arr1[2] + arr1[1] + arr1[0];
	     		
	     	
	 	    	try {
	                 pdfname = "pdf_"+param1+"_"+data1;
	                 ecgname = param1+"_"+data1;
	 		    	Path path = Paths.get(env.getTestReportUrl() + pdfname +".pdf");
	 	            URL url1 = new URL(url);
	 	            ByteBuffer bb = getAsByteArray(url1);
	 	            byte[] arr = bb.array();//creating pdf from a url
	 	            try {
	 	            	Files.deleteIfExists(path);
	 	                Files.write(path, arr);
	 	            } catch (Exception e) {
	 	                // TODO Auto-generated catch block
	 	                e.printStackTrace();
	 	            }
	 	    	}catch  (Exception e) {
	                 // TODO Auto-generated catch block
	                 e.printStackTrace();
	             }
	 	    	try {
	 	    		File file = new File(env.getTestReportUrl()+ pdfname +".pdf");
	 	            File file_2 = new File(env.getEcgUrl()+ecgname+".pdf");
	 	            mergepdfname = "merge_pdf_"+param1+"_"+data1;
	 	            PDFMergerUtility pdfMergerUtility = new PDFMergerUtility();
	 	            Path mergepath = Paths.get(env.getMergeTestReportUrl()+mergepdfname+".pdf");
	 	            Files.deleteIfExists(mergepath);
	 	            pdfMergerUtility.setDestinationFileName(env.getMergeTestReportUrl()+mergepdfname+".pdf");
	 	            pdfMergerUtility.addSource(file);
	 	            Path ecgpath = Paths.get(env.getEcgUrl()+ecgname+".pdf");//getting the path of ecg report before merge
	 	            
	 	            
	 	            if(Files.exists(ecgpath)) {
	 	            	 pdfMergerUtility.addSource(file_2);
	 	            }
	 	            MemoryUsageSetting memoryUsageSetting = MemoryUsageSetting.setupMainMemoryOnly();
	 	            pdfMergerUtility.mergeDocuments(memoryUsageSetting); 
	 	            
//	 	            response.setContentType("application/pdf");
	 	    	}catch(Exception e) {
	                 // TODO Auto-generated catch block
	                 e.printStackTrace();
	             }
	 	    	System.out.println("mergeTestReport = "+env.getBaseURL()+"document/mergetestreport/"+mergepdfname+".pdf");
	 	    	String mergeurl =  env.getBaseURL()+"document/mergetestreport/"+mergepdfname+".pdf";
	 	    	String mergePath = env.getMergeTestReportUrl()+mergepdfname+".pdf";
	 	    	Path pdfPath = Paths.get(mergePath);
	 	    	byte[] pdf = null;
	 	    	try {
	 				pdf = Files.readAllBytes(pdfPath);
	 			} catch (IOException e) {
	 				// TODO Auto-generated catch block
	 				e.printStackTrace();
	 			}
	 	    	
	 	    	response.setContentType("application/pdf");
	 	        response.setHeader("Content-disposition", "attachment; filename=" + paramPatientNames+"-"+datetime+".pdf");
	 	        response.setContentLength(pdf.length);

	 	        try {
	 				response.getOutputStream().write(pdf);
	 			} catch (IOException e) {
	 				// TODO Auto-generated catch block
	 				e.printStackTrace();
	 			}
	 	        try {
	 				response.getOutputStream().flush();
	 			} catch (IOException e) {
	 				// TODO Auto-generated catch block
	 				e.printStackTrace();
	 			}
	 	    	
	 	    	logger.info("Method : mergeTestReport ends");
//	 	    	return "redirect:"+mergeurl;
	 	    }
	    @SuppressWarnings("unchecked")

		@GetMapping(value = { "view-patient-test-report-nadi-download" })
		public String generateNadiPdfAyurythm(HttpServletResponse response, Model model, HttpSession session,

				@RequestParam("id") String encodedParam1, @RequestParam("id2") String id2,
				@RequestParam("pname") Optional<String> pname) {

			logger.info("Method : generateNadiPdfAyurythm starts" + pname);
			logger.info("id"+encodedParam1);
			logger.info("id"+id2);
			
			System.out.println("PatientName" + pname);
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

			String param1 = (new String(encodeByte1));

			JsonResponse<APIAiplNadiModel> jsonResponse = new JsonResponse<APIAiplNadiModel>();
			DataTableRequest tableRequest = new DataTableRequest();

			tableRequest.setParam1(param1);
			System.out.println("gjhkl"+env.getUserUrl() + "rest-getTestNadi?id=" + param1 + "&id2=" + id2);
			
			try {
				jsonResponse = restTemplate.getForObject(
						env.getUserUrl() + "rest-getTestNadi?id=" + param1 + "&id2=" + id2, JsonResponse.class);

			} catch (
					
					

			RestClientException e) {
				e.printStackTrace();
			}
			try {
				ObjectMapper mapper = new ObjectMapper();
				APIAiplNadiModel gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
						new TypeReference<APIAiplNadiModel>() {
						});

				model.addAttribute("gatPatientdetails", gatPatientdetails);
				logger.info("gatPatientdetails" + gatPatientdetails);

			} catch (RestClientException e) {
				e.printStackTrace();
			}

			logger.info("Method : generateNadiPdfAyurythm ends");
			return "patient/nadi-new-report";
		}
	    
	    @SuppressWarnings("unchecked")

		@GetMapping(value = { "view-patient-test-report-nadi-download-mobile" })
		public String generateNadiPdfAyurythmForMobile(HttpServletResponse response, Model model, HttpSession session,

				@RequestParam("id") String encodedParam1, @RequestParam("id2") String id2,
				@RequestParam("pname") Optional<String> pname) {

			logger.info("Method : generateNadiPdfAyurythmForMobile starts" + pname);
			logger.info("id"+encodedParam1);
			logger.info("id"+id2);
			
			System.out.println("PatientName" + pname);
			byte[] encodeByte1 = Base64.getDecoder().decode(encodedParam1.getBytes());

			String param1 = (new String(encodeByte1));

			JsonResponse<APIAiplNadiModel> jsonResponse = new JsonResponse<APIAiplNadiModel>();
			DataTableRequest tableRequest = new DataTableRequest();

			tableRequest.setParam1(param1);
			System.out.println("gjhkl"+env.getUserUrl() + "rest-getTestNadi?id=" + param1 + "&id2=" + id2);
			
			try {
				jsonResponse = restTemplate.getForObject(
						env.getUserUrl() + "rest-getTestNadi?id=" + param1 + "&id2=" + id2, JsonResponse.class);

			} catch (
					
					

			RestClientException e) {
				e.printStackTrace();
			}
			try {
				ObjectMapper mapper = new ObjectMapper();
				APIAiplNadiModel gatPatientdetails = mapper.convertValue(jsonResponse.getBody(),
						new TypeReference<APIAiplNadiModel>() {
						});

				model.addAttribute("gatPatientdetails", gatPatientdetails);
				logger.info("gatPatientdetails" + gatPatientdetails);

			} catch (RestClientException e) {
				e.printStackTrace();
			}

			logger.info("Method : generateNadiPdfAyurythmForMobile ends");
			return "patient/nadi-new-report-mobile";
		}
		
}
