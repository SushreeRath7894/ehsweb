package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class LiveStreamingModel {

	private String liveStreamId;
	private String liveStreamName;
	private String liveStreamType;
	private String liveStreamUrl;
	private String streamStartDate;
	private String createdBy;
	private String createdOn;
	private String streamEndDate;
	private String liveStreamStatus;
	private String fromTime;
	private String toTime;
	private String contentType;
	private String runtime;
	private String liveStreamactive;
	
	public LiveStreamingModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getLiveStreamId() {
		return liveStreamId;
	}

	public void setLiveStreamId(String liveStreamId) {
		this.liveStreamId = liveStreamId;
	}

	public String getLiveStreamName() {
		return liveStreamName;
	}

	public void setLiveStreamName(String liveStreamName) {
		this.liveStreamName = liveStreamName;
	}

	public String getLiveStreamType() {
		return liveStreamType;
	}

	public void setLiveStreamType(String liveStreamType) {
		this.liveStreamType = liveStreamType;
	}

	public String getLiveStreamUrl() {
		return liveStreamUrl;
	}

	public void setLiveStreamUrl(String liveStreamUrl) {
		this.liveStreamUrl = liveStreamUrl;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	
	public String getStreamStartDate() {
		return streamStartDate;
	}

	public void setStreamStartDate(String streamStartDate) {
		this.streamStartDate = streamStartDate;
	}

	public String getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

	public String getStreamEndDate() {
		return streamEndDate;
	}

	public void setStreamEndDate(String streamEndDate) {
		this.streamEndDate = streamEndDate;
	}

	public String getLiveStreamStatus() {
		return liveStreamStatus;
	}

	public void setLiveStreamStatus(String liveStreamStatus) {
		this.liveStreamStatus = liveStreamStatus;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	public String getRuntime() {
		return runtime;
	}

	public void setRuntime(String runtime) {
		this.runtime = runtime;
	}

	public String getLiveStreamactive() {
		return liveStreamactive;
	}

	public void setLiveStreamactive(String liveStreamactive) {
		this.liveStreamactive = liveStreamactive;
	}

	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}
	
}
