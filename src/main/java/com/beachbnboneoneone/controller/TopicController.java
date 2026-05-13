package com.beachbnboneoneone.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.beachbnboneoneone.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.beachbnboneoneone.domain.Topic;
import com.beachbnboneoneone.dto.TopicDTO;
import com.beachbnboneoneone.dto.TopicSearchDTO;
import com.beachbnboneoneone.dto.TopicPageDTO;
import com.beachbnboneoneone.service.TopicService;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/topic")
@RestController
public class TopicController {

	private final static Logger logger = LoggerFactory.getLogger(TopicController.class);

	@Autowired
	TopicService topicService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Topic> getAll() {

		List<Topic> topics = topicService.findAll();
		
		return topics;	
	}

	@GetMapping(value = "/{topicId}")
	@ResponseBody
	public TopicDTO getTopic(@PathVariable Integer topicId) {
		
		return (topicService.getTopicDTOById(topicId));
	}

 	@RequestMapping(value = "/addTopic", method = RequestMethod.POST)
	public ResponseEntity<?> addTopic(@RequestBody TopicDTO topicDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = topicService.addTopic(topicDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/topics")
	public ResponseEntity<TopicPageDTO> getTopics(TopicSearchDTO topicSearchDTO) {
 
		return topicService.getTopics(topicSearchDTO);
	}	

	@RequestMapping(value = "/updateTopic", method = RequestMethod.POST)
	public ResponseEntity<?> updateTopic(@RequestBody TopicDTO topicDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = topicService.updateTopic(topicDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
