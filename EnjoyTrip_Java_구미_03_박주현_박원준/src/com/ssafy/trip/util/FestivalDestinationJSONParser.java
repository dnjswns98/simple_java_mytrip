package com.ssafy.trip.util;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.trip.model.dto.FestivalDto;

public class FestivalDestinationJSONParser {
	private List<FestivalDto> festivalInfo;
	private int size;
	public int num;
	
	public FestivalDestinationJSONParser(){
			try {
				loadData();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	private void loadData() throws IOException {
		ObjectMapper om = new ObjectMapper();
		File file = new File("res/전국문화축제표준데이터.json");
		
		JsonNode rootNode = om.readTree(file);  // 전체 JSON 구조 읽기
	    JsonNode festivalsNode = rootNode.get("records");  // "festivals" 배열 추출
	    
		festivalInfo = om.readValue(festivalsNode.traverse(), new TypeReference<List<FestivalDto>>() {});
		size = festivalInfo.size();
		for(int i=0;i<size;i++) {
			festivalInfo.get(i).setNum(i);
		}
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
