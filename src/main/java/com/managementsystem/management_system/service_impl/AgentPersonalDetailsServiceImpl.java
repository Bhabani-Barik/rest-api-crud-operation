package com.managementsystem.management_system.service_impl;

import com.managementsystem.management_system.dto.request.AgentPersonalDetailsRequestDto;
import com.managementsystem.management_system.dto.response.AgentPersonalDetailsResponseDto;
import com.managementsystem.management_system.entity.AgentPersonalDetailsEntity;
import com.managementsystem.management_system.exception.AgentNotFoundException;
import com.managementsystem.management_system.repository.AgentPersonalDetailsRepository;
import com.managementsystem.management_system.service.AgentPersonalDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgentPersonalDetailsServiceImpl implements AgentPersonalDetailsService {

    private final AgentPersonalDetailsRepository agentPersonalDetailsRepository;

    public AgentPersonalDetailsServiceImpl(AgentPersonalDetailsRepository agentPersonalDetailsRepository) {
        this.agentPersonalDetailsRepository = agentPersonalDetailsRepository;
    }

    // Utility method for mapping DTO -> Entity
    private AgentPersonalDetailsEntity toEntity(AgentPersonalDetailsRequestDto dto) {
        AgentPersonalDetailsEntity entity = new AgentPersonalDetailsEntity();
        entity.setFirstName(dto.getFirstName());
        entity.setMiddleName((dto.getMiddleName()));
        entity.setLastName(dto.getLastName());
        entity.setGender(dto.getGender());
        entity.setMobileNumber(dto.getMobileNumber());
        entity.setAdvanceFeeAmount(dto.getAdvanceFeeAmount());
        return entity;
    }

    // Utility method for mapping Entity -> DTO
    private AgentPersonalDetailsResponseDto toResponseDto(AgentPersonalDetailsEntity entity) {
        AgentPersonalDetailsResponseDto dto = new AgentPersonalDetailsResponseDto();
        dto.setAgentId(entity.getAgentId());
        dto.setFirstName(entity.getFirstName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setLastName(entity.getLastName());
        dto.setGender(entity.getGender());
        dto.setMobileNumber((entity.getMobileNumber()));
        dto.setAdvanceFeeAmount(entity.getAdvanceFeeAmount());
        return dto;
    }

    @Override
    public AgentPersonalDetailsResponseDto insertAgentPersonalDetails(AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto) {
        AgentPersonalDetailsEntity entity = toEntity(agentPersonalDetailsRequestDto);
        AgentPersonalDetailsEntity savedEntity = agentPersonalDetailsRepository.save(entity);
        return toResponseDto(savedEntity);
    }

    @Override
    public AgentPersonalDetailsResponseDto updateAgentPersonalDetails(Long agentId, AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto) {
        AgentPersonalDetailsEntity existID = agentPersonalDetailsRepository.findById(agentId)
                .orElseThrow(() -> new AgentNotFoundException("Agent details not found with ID " + agentId));

        existID.setFirstName(agentPersonalDetailsRequestDto.getFirstName());
        existID.setMiddleName(agentPersonalDetailsRequestDto.getMiddleName());
        existID.setLastName(agentPersonalDetailsRequestDto.getLastName());
        existID.setGender(agentPersonalDetailsRequestDto.getGender());
        existID.setMobileNumber(agentPersonalDetailsRequestDto.getMobileNumber());
        existID.setAdvanceFeeAmount(agentPersonalDetailsRequestDto.getAdvanceFeeAmount());
        AgentPersonalDetailsEntity updatedEntity = agentPersonalDetailsRepository.save(existID);
        return toResponseDto(updatedEntity);
    }

    @Override
    public List<AgentPersonalDetailsResponseDto> getAllAgents() {
        return agentPersonalDetailsRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public AgentPersonalDetailsResponseDto getAgentDetailsByID(Long agentId) {
        AgentPersonalDetailsEntity existAgentDetailsEntity = agentPersonalDetailsRepository.findById(agentId)
                .orElseThrow(() -> new AgentNotFoundException("Agent details not found with ID " + agentId));
        return toResponseDto(existAgentDetailsEntity);
    }

    @Override
    public void deleteAgentByID(Long agentId) {
        if (!agentPersonalDetailsRepository.existsById(agentId)){
            throw new AgentNotFoundException("Agent details not found in Database with ID " + agentId);
        }
        agentPersonalDetailsRepository.deleteById(agentId);

    }
}
