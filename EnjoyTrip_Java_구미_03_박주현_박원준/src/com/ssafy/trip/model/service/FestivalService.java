package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.FestivalDto;
import com.ssafy.trip.model.dto.FestivalSearchDto;

public interface FestivalService {
	public List<FestivalDto> searchAll(FestivalSearchDto festivalSearchDto);
	
	public FestivalDto Search(int num);
}
