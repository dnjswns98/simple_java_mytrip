package com.ssafy.trip.model.dto;

public class FestivalSearchDto {
	private String festivalDestination;
	private String sido;
	
	public String getfestivalDestination() {
		return festivalDestination;
	}
	public String getSido(String sido) {
		return sido;
	}
	public void setFestivalDestination(String festivalDestination) {
		this.festivalDestination = festivalDestination;
	}

	public void setSido(String sido) {
		this.sido = sido;
	}
	@Override
	public String toString() {
		return "FestivalSearchDto [festivalDestination=" + festivalDestination + ", sido=" + sido + "]";
	}
}