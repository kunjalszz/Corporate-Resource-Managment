package com.example.CorporateResourceManagement.Mappers;

import org.springframework.stereotype.Component;

import com.example.CorporateResourceManagement.DTOs.FeedbackRequestDTO;
import com.example.CorporateResourceManagement.DTOs.FeedbackResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Feedback;
import com.example.CorporateResourceManagement.Entities.Request;

@Component
public class FeedbackMapper {

    public Feedback toEntity(FeedbackRequestDTO dto, Request request, CorporateUser givenTo) {
        Feedback feedback = new Feedback();
        feedback.setComments(dto.getComments());
        feedback.setRequest(request);
        feedback.setFeedbackType(dto.getFeedbackType());
        feedback.setGivenTo(givenTo.getUserId());
        return feedback;
    }

    public FeedbackResponseDTO toDTO(Feedback feedback,CorporateUser givenToUser) {
        FeedbackResponseDTO dto = new FeedbackResponseDTO();
        dto.setFeedbackId(feedback.getFeedbackId());
        dto.setComments(feedback.getComments());
        dto.setFeedbackAt(feedback.getFeedbackAt());
        dto.setFeedbackType(feedback.getFeedbackType());
        if (feedback.getRequest() != null) {
            dto.setRequestId(feedback.getRequest().getRequestId());
        }
        if (feedback.getGivenTo() != null) {
            dto.setGivenToId(feedback.getGivenTo());
            dto.setGivenToName(givenToUser.getName());
        }
        return dto;
    }
}
