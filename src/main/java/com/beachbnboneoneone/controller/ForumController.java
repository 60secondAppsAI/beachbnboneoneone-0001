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

import com.beachbnboneoneone.domain.Forum;
import com.beachbnboneoneone.dto.ForumDTO;
import com.beachbnboneoneone.dto.ForumSearchDTO;
import com.beachbnboneoneone.dto.ForumPageDTO;
import com.beachbnboneoneone.service.ForumService;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/forum")
@RestController
public class ForumController {

	private final static Logger logger = LoggerFactory.getLogger(ForumController.class);

	@Autowired
	ForumService forumService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Forum> getAll() {

		List<Forum> forums = forumService.findAll();
		
		return forums;	
	}

	@GetMapping(value = "/{forumId}")
	@ResponseBody
	public ForumDTO getForum(@PathVariable Integer forumId) {
		
		return (forumService.getForumDTOById(forumId));
	}

 	@RequestMapping(value = "/addForum", method = RequestMethod.POST)
	public ResponseEntity<?> addForum(@RequestBody ForumDTO forumDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = forumService.addForum(forumDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/forums")
	public ResponseEntity<ForumPageDTO> getForums(ForumSearchDTO forumSearchDTO) {
 
		return forumService.getForums(forumSearchDTO);
	}	

	@RequestMapping(value = "/updateForum", method = RequestMethod.POST)
	public ResponseEntity<?> updateForum(@RequestBody ForumDTO forumDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = forumService.updateForum(forumDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
