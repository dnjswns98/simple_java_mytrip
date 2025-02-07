package com.ssafy.trip.util;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.trip.model.dto.FestivalDto;

public class FestivalDestinationJSONParser {
	private List<FestivalDto> festivalInfo;
	private int size;
	public int num;
	
	public FestivalDestinationJSONParser(){
		try {
			loadData();
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private void loadData() throws JsonMappingException, JsonProcessingException {
		ObjectMapper om = new ObjectMapper();
		festivalInfo = om.readValue("res/전국문화축제표준데이터.json", new TypeReference<List<FestivalDto>>() {});
		size = festivalInfo.size();
	}
	public void setFestivalInfo(List<FestivalDto> festivalInfo) {
		this.festivalInfo = festivalInfo;
	}
	public void setSize(int size) {
		this.size = size;
	}
	public void setNum(int num) {
		this.num = num;
	}
	public List<FestivalDto> getFestivalInfo() {
		return festivalInfo;
	}
	public int getSize() {
		return size;
	}
	public int getNum() {
		return num;
	}
	
}
