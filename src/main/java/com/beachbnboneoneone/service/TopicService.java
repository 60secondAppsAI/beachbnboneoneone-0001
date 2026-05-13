package com.beachbnboneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.beachbnboneoneone.domain.Topic;
import com.beachbnboneoneone.dto.TopicDTO;
import com.beachbnboneoneone.dto.TopicSearchDTO;
import com.beachbnboneoneone.dto.TopicPageDTO;
import com.beachbnboneoneone.dto.TopicConvertCriteriaDTO;
import com.beachbnboneoneone.service.GenericService;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TopicService extends GenericService<Topic, Integer> {

	List<Topic> findAll();

	ResultDTO addTopic(TopicDTO topicDTO, RequestDTO requestDTO);

	ResultDTO updateTopic(TopicDTO topicDTO, RequestDTO requestDTO);

    Page<Topic> getAllTopics(Pageable pageable);

    Page<Topic> getAllTopics(Specification<Topic> spec, Pageable pageable);

	ResponseEntity<TopicPageDTO> getTopics(TopicSearchDTO topicSearchDTO);
	
	List<TopicDTO> convertTopicsToTopicDTOs(List<Topic> topics, TopicConvertCriteriaDTO convertCriteria);

	TopicDTO getTopicDTOById(Integer topicId);







}





