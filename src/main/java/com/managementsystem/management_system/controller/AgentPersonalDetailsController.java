package com.managementsystem.management_system.controller;

import com.managementsystem.management_system.dto.request.AgentPersonalDetailsRequestDto;
import com.managementsystem.management_system.dto.response.AgentPersonalDetailsResponseDto;
import com.managementsystem.management_system.dto.response.ResponseMessageDto;
import com.managementsystem.management_system.exception.AgentIDIsNullException;
import com.managementsystem.management_system.exception.InternalServerError;
import com.managementsystem.management_system.service.AgentPersonalDetailsService;
import com.managementsystem.management_system.utility.common.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/agent")
public class AgentPersonalDetailsController {

    private final AgentPersonalDetailsService agentPersonalDetailsService;

    public AgentPersonalDetailsController(AgentPersonalDetailsService agentPersonalDetailsService) {
        this.agentPersonalDetailsService = agentPersonalDetailsService;
    }

    @PostMapping("/add-personal-details")
    public ResponseEntity<ResponseMessageDto<?>> addPersonalDetails(
            @RequestBody AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto) {
        try {
            if (agentPersonalDetailsRequestDto.getFirstName() == null || agentPersonalDetailsRequestDto.getFirstName().isEmpty()
                    || agentPersonalDetailsRequestDto.getMobileNumber() == null || agentPersonalDetailsRequestDto.getMobileNumber().isEmpty()
                    || agentPersonalDetailsRequestDto.getAdvanceFeeAmount() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                        "Agent's first name, mobile number, advance fee amount cannot be empty."));
            }

            AgentPersonalDetailsResponseDto insertAgentResponse = agentPersonalDetailsService.insertAgentPersonalDetails(agentPersonalDetailsRequestDto);

            if ((insertAgentResponse != null)) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessageDto<>(ResponseStatus.SUCCESS.getValue(),
                        "Agent created successfully", Collections.singletonList(insertAgentResponse)));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                        "Agent creation failed"));
            }
        } catch (Exception e) {
            throw new InternalServerError("INTERNAL SERVER ERROR");
        }
    }

    @PutMapping("/update/{agentId}")
    public ResponseEntity<ResponseMessageDto<?>> updateAgentPersonalDetails(
            @PathVariable Long agentId,
            @RequestBody AgentPersonalDetailsRequestDto agentPersonalDetailsRequestDto) {
        try {
            if (agentId != null) {
                AgentPersonalDetailsResponseDto updatePersonalDetailsResponse =
                        agentPersonalDetailsService.updateAgentPersonalDetails(agentId, agentPersonalDetailsRequestDto);
                if (updatePersonalDetailsResponse != null) {
                    return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessageDto<>(ResponseStatus.SUCCESS.getValue(),
                            "Agent personal details successfully updated." + agentId, Collections.singletonList(updatePersonalDetailsResponse)));
                } else {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                            "Agent personal details update failed." + agentId));
                }
            } else {
                throw new AgentIDIsNullException("Agent ID cannot be null.");
            }
        } catch (Exception e) {
            throw new InternalServerError("INTERNAL SERVER ERROR");
        }
    }

    @GetMapping("/all-agents-list")
    public ResponseEntity<ResponseMessageDto<?>> getAllAgentsList() {
        try {
            List<AgentPersonalDetailsResponseDto> allAgentsListResponse = agentPersonalDetailsService.getAllAgents();

            if (allAgentsListResponse != null) {
                return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessageDto<>(ResponseStatus.SUCCESS.getValue(),
                        "All agents list fetched successfully.", allAgentsListResponse));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                        "Agents list fetching failed."));
            }
        } catch (Exception e) {
            throw new InternalServerError("INTERNAL SERVER ERROR");
        }
    }

    @GetMapping("/byID/{agentId}")
    public ResponseEntity<ResponseMessageDto<?>> getAgentDetailsByID(@PathVariable Long agentId) {
        try {
            if (agentId != null) {
                AgentPersonalDetailsResponseDto agentDetailsByIDResponse = agentPersonalDetailsService.getAgentDetailsByID(agentId);

                if (agentDetailsByIDResponse != null) {
                    return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessageDto<>(ResponseStatus.SUCCESS.getValue(),
                            "Fetched agent details.", Collections.singletonList(agentDetailsByIDResponse)));
                } else {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                            "Cannot fetched agent details."));
                }
            } else {
                throw new AgentIDIsNullException("Agent ID cannot be null");
            }
        } catch (Exception e) {
            throw new InternalServerError("INTERNAL SERVER ERROR");
        }
    }

    @DeleteMapping("/delete/{agentId}")
    public ResponseEntity<ResponseMessageDto<?>> deleteAgentDetails(@PathVariable Long agentId) {
        try {
            if (agentId != null) {
                agentPersonalDetailsService.deleteAgentByID(agentId);
                return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessageDto<>(ResponseStatus.SUCCESS.getValue(),
                        "Agent personal details deleted successfully. " + agentId));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessageDto<>(ResponseStatus.FAILED.getValue(),
                        "Agent personal details deletion failed." + agentId));
            }
        } catch (Exception e) {
            throw new InternalServerError("INTERNAL SERVER ERROR");
        }
    }
}
