package com.ssafy.trip.model.dao;

import java.util.LinkedList;
import java.util.List;

import com.ssafy.trip.model.dto.FestivalDto;
import com.ssafy.trip.model.dto.FestivalSearchDto;
import com.ssafy.trip.util.FestivalDestinationJSONParser;

public class FestivalDaoImpl implements FestivalDao{
	private List<FestivalDto> festivalInfo;
	
	public FestivalDaoImpl() {
		loadData();
	}

	@Override
	public void loadData() {
		FestivalDestinationJSONParser parser = new FestivalDestinationJSONParser();
		festivalInfo = parser.getFestivalInfo();
	}

	@Override
	public List<FestivalDto> searchAll(FestivalSearchDto festivalSearchDto) {
		List<FestivalDto> finds = new LinkedList<FestivalDto>();
		
		String festivalDestination = festivalSearchDto.getFestivalDestination();
		String sido = festivalSearchDto.getSido();
		
		if(festivalDestination != null) {
			for(FestivalDto festival : festivalInfo) {
				if(festival.getDestination().contains(festivalDestination))
					finds.add(festival);
			}
		}
		else if(sido != null) {
			for(FestivalDto festival : festivalInfo) {
				if(festival.getStreetAddress().contains(sido))
					finds.add(festival);
			}
		}else
			finds = festivalInfo;
		return finds;
	}

	@Override
	public FestivalDto search(int num) {
		for(FestivalDto festival : festivalInfo) {
			if(festival.getNum() == num)
				return festival;
		}
		return null;
	}
}
