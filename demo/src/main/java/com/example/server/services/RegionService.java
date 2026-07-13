package com.example.server.services;

import com.example.server.model.dto.RegionDto;
import com.example.server.model.dto.VoterDto;
import com.example.server.model.PaginatedResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface RegionService {
    RegionDto createRegion(RegionDto RegionDto);

    List<RegionDto> createRegion(List<RegionDto> RegionDtoList);

    PaginatedResponse<RegionDto> getAllRegions(int size, int pageNo, Sort sort);


    RegionDto getRegionById(Long con_id);
}