package com.beachbnboneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.service.GenericService;
import com.beachbnboneoneone.service.impl.GenericServiceImpl;
import com.beachbnboneoneone.dao.TopicDAO;
import com.beachbnboneoneone.domain.Topic;
import com.beachbnboneoneone.dto.TopicDTO;
import com.beachbnboneoneone.dto.TopicSearchDTO;
import com.beachbnboneoneone.dto.TopicPageDTO;
import com.beachbnboneoneone.dto.TopicConvertCriteriaDTO;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;
import com.beachbnboneoneone.service.TopicService;
import com.beachbnboneoneone.util.ControllerUtils;





@Service
public class TopicServiceImpl extends GenericServiceImpl<Topic, Integer> implements TopicService {

    private final static Logger logger = LoggerFactory.getLogger(TopicServiceImpl.class);

	@Autowired
	TopicDAO topicDao;

	


	@Override
	public GenericDAO<Topic, Integer> getDAO() {
		return (GenericDAO<Topic, Integer>) topicDao;
	}
	
	public List<Topic> findAll () {
		List<Topic> topics = topicDao.findAll();
		
		return topics;	
		
	}

	public ResultDTO addTopic(TopicDTO topicDTO, RequestDTO requestDTO) {

		Topic topic = new Topic();

		topic.setTopicId(topicDTO.getTopicId());


		topic.setTitle(topicDTO.getTitle());


		topic.setContent(topicDTO.getContent());


		topic.setCreatedDate(topicDTO.getCreatedDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		topic = topicDao.save(topic);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Topic> getAllTopics(Pageable pageable) {
		return topicDao.findAll(pageable);
	}

	public Page<Topic> getAllTopics(Specification<Topic> spec, Pageable pageable) {
		return topicDao.findAll(spec, pageable);
	}

	public ResponseEntity<TopicPageDTO> getTopics(TopicSearchDTO topicSearchDTO) {
	
			Integer topicId = topicSearchDTO.getTopicId(); 
 			String title = topicSearchDTO.getTitle(); 
 			String content = topicSearchDTO.getContent(); 
   			String sortBy = topicSearchDTO.getSortBy();
			String sortOrder = topicSearchDTO.getSortOrder();
			String searchQuery = topicSearchDTO.getSearchQuery();
			Integer page = topicSearchDTO.getPage();
			Integer size = topicSearchDTO.getSize();

	        Specification<Topic> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, topicId, "topicId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Topic> topics = this.getAllTopics(spec, pageable);
		
		//System.out.println(String.valueOf(topics.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(topics.getTotalPages()));
		
		List<Topic> topicsList = topics.getContent();
		
		TopicConvertCriteriaDTO convertCriteria = new TopicConvertCriteriaDTO();
		List<TopicDTO> topicDTOs = this.convertTopicsToTopicDTOs(topicsList,convertCriteria);
		
		TopicPageDTO topicPageDTO = new TopicPageDTO();
		topicPageDTO.setTopics(topicDTOs);
		topicPageDTO.setTotalElements(topics.getTotalElements());
		return ResponseEntity.ok(topicPageDTO);
	}

	public List<TopicDTO> convertTopicsToTopicDTOs(List<Topic> topics, TopicConvertCriteriaDTO convertCriteria) {
		
		List<TopicDTO> topicDTOs = new ArrayList<TopicDTO>();
		
		for (Topic topic : topics) {
			topicDTOs.add(convertTopicToTopicDTO(topic,convertCriteria));
		}
		
		return topicDTOs;

	}
	
	public TopicDTO convertTopicToTopicDTO(Topic topic, TopicConvertCriteriaDTO convertCriteria) {
		
		TopicDTO topicDTO = new TopicDTO();
		
		topicDTO.setTopicId(topic.getTopicId());

	
		topicDTO.setTitle(topic.getTitle());

	
		topicDTO.setContent(topic.getContent());

	
		topicDTO.setCreatedDate(topic.getCreatedDate());

	

		
		return topicDTO;
	}

	public ResultDTO updateTopic(TopicDTO topicDTO, RequestDTO requestDTO) {
		
		Topic topic = topicDao.getById(topicDTO.getTopicId());

		topic.setTopicId(ControllerUtils.setValue(topic.getTopicId(), topicDTO.getTopicId()));

		topic.setTitle(ControllerUtils.setValue(topic.getTitle(), topicDTO.getTitle()));

		topic.setContent(ControllerUtils.setValue(topic.getContent(), topicDTO.getContent()));

		topic.setCreatedDate(ControllerUtils.setValue(topic.getCreatedDate(), topicDTO.getCreatedDate()));



        topic = topicDao.save(topic);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TopicDTO getTopicDTOById(Integer topicId) {
	
		Topic topic = topicDao.getById(topicId);
			
		
		TopicConvertCriteriaDTO convertCriteria = new TopicConvertCriteriaDTO();
		return(this.convertTopicToTopicDTO(topic,convertCriteria));
	}







}
