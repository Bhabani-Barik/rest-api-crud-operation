package com.managementsystem.management_system.service;

import com.managementsystem.management_system.dto.request.AgentPersonalDetailsRequestDto;
import com.managementsystem.management_system.dto.response.AgentPersonalDetailsResponseDto;

import java.util.List;

public interface AgentPersonalDetailsService {
    public AgentPersonalDetailsResponseDto insertAgentPersonalDetails(AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto);
    public AgentPersonalDetailsResponseDto updateAgentPersonalDetails(Long agentId, AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto);
    public List<AgentPersonalDetailsResponseDto> getAllAgents();
    public AgentPersonalDetailsResponseDto getAgentDetailsByID(Long agentId);
    public void deleteAgentByID(Long agentId);
}
