package com.ssafy.trip.model.dao;

import java.util.List;

import com.ssafy.trip.model.dto.FestivalDto;
import com.ssafy.trip.model.dto.FestivalSearchDto;

public class FestivalDaoImpl implements FestivalDao{
	private List<FestivalDto> feativalInfo;
	
	public FestivalDaoImpl() {
		loadData();
	}

	@Override
	public void loadData() {
		
	}

	@Override
	public List<FestivalDto> searchAll(FestivalSearchDto tripSearchDto) {
		
		return null;
	}

	@Override
	public FestivalDto search(int num) {
		
		return null;
	}
	
}
