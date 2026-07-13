//package com.example.server.services.impl;
//
//import com.example.server.model.PaginatedResponse;
//import com.example.server.model.Region;
//import com.example.server.model.dto.RegionDto;
//import com.example.server.repository.RegionRepository;
//import com.example.server.services.RegionService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.stereotype.Service;
//
//import java.awt.print.Pageable;
//import java.util.List;
//import java.util.stream.Stream;
//
//
//@Service
//    public class RegionImpl implements RegionService {
//        @Autowired
//        private RegionRepository RegionyRepository;
//        @Autowired
//
//        private PaginationResponseImpl paginationResponse;
//        @Override
//        public RegionDto createRegion(RegionDto constituencyDto) {
//            Region constituency = new Region();
//            constituency.setCon_id(constituencyDto.getCon_id());
//            constituency.setName(constituencyDto.getName());
//            constituency.setCode(constituencyDto.getCode());
//            constituency.setState(constituencyDto.getState());
//            Region save = RegionRepository.save(Region);
//            RegionDto dto = new RegionDto();
//            dto.setCon_id(save.getCon_id());
//            return dto;
//        }
//
//        @Override
//        public List<RegionDto> createConstituencies(List<RegionDto> constituencyDtoList) {
//            //java8 features learn
//            Stream<Region> conStream = constituencyDtoList.stream().toList().stream().map(this::RegionRequest);
//            List<Region> employeeList = RegionRepository.saveAll(conStream.toList());
//            return employeeList.stream().toList().stream().map(this::RegionResponse).toList();
//
//        }
//
//        @Override
//        public PaginatedResponse<RegionDto> getAllRegions(int size, int pageNo, Sort sort) {
//            Pageable page = PageRequest.of(pageNo, size, sort);
//            Page<Constituency> all = RegionRepository.findAll(page);
//            List<RegionDto> collect = all.getContent().stream().map(this::constituencyResponse).toList();
//            return paginationResponse.buildPaginatedResponse(collect, all);
//        }
//
//        @Override
//        public ConstituencyDto getConstituencyById(Long con_id) {
//            Optional<Constituency> byId = constituencyRepo.findById(con_id);
//            if(byId.isPresent()){
//                ConstituencyDto dto = new ConstituencyDto();
//                dto.setCon_id(byId.get().getCon_id());
//                dto.setName(byId.get().getName());
//                dto.setCode(byId.get().getCode());
//                dto.setState(byId.get().getState());
//                return dto;
//            }
//            return null;
//
//        }
//
//        //dto-class --> request
//        //class - dto -->response
//        public ConstituencyDto constituencyResponse(Constituency constituency){
//            ConstituencyDto constituencyDtoDto = new ConstituencyDto();
//            constituencyDtoDto.setCon_id(constituency.getCon_id());
//            constituencyDtoDto.setName(constituency.getName());
//            constituencyDtoDto.setCode(constituency.getCode());
//            constituencyDtoDto.setState(constituency.getState());
//            return constituencyDtoDto;
//
//        }
//
//        public Constituency constituencyRequest(ConstituencyDto constituencyDto){
//            Constituency constituency = new Constituency();
//            //employeeDto.setId(employee.getId());
//            //while inserting we are not consider id
//            constituency.setCon_id(constituencyDto.getCon_id());
//            constituency.setName(constituencyDto.getName());
//            constituency.setCode(constituencyDto.getCode());
//            constituency.setState(constituencyDto.getState());
//            return constituency;
//
//        }
//    }
//
//
