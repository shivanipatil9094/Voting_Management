package com.example.server.services;

import com.example.server.model.PaginatedResponse;
import com.example.server.model.dto.VoterDto;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface VoterService {
    VoterDto createVoter(VoterDto voter);

        List<VoterDto> createVoters(List<VoterDto> voterDtoList);

        PaginatedResponse<VoterDto> getAllVoters(int size, int pageNo, Sort sort);


        VoterDto getVoterById(Long id);


    }

