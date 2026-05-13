package com.beachbnboneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.beachbnboneoneone.domain.Forum;
import com.beachbnboneoneone.dto.ForumDTO;
import com.beachbnboneoneone.dto.ForumSearchDTO;
import com.beachbnboneoneone.dto.ForumPageDTO;
import com.beachbnboneoneone.dto.ForumConvertCriteriaDTO;
import com.beachbnboneoneone.service.GenericService;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ForumService extends GenericService<Forum, Integer> {

	List<Forum> findAll();

	ResultDTO addForum(ForumDTO forumDTO, RequestDTO requestDTO);

	ResultDTO updateForum(ForumDTO forumDTO, RequestDTO requestDTO);

    Page<Forum> getAllForums(Pageable pageable);

    Page<Forum> getAllForums(Specification<Forum> spec, Pageable pageable);

	ResponseEntity<ForumPageDTO> getForums(ForumSearchDTO forumSearchDTO);
	
	List<ForumDTO> convertForumsToForumDTOs(List<Forum> forums, ForumConvertCriteriaDTO convertCriteria);

	ForumDTO getForumDTOById(Integer forumId);







}





