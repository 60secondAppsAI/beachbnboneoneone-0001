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
import com.beachbnboneoneone.dao.ForumDAO;
import com.beachbnboneoneone.domain.Forum;
import com.beachbnboneoneone.dto.ForumDTO;
import com.beachbnboneoneone.dto.ForumSearchDTO;
import com.beachbnboneoneone.dto.ForumPageDTO;
import com.beachbnboneoneone.dto.ForumConvertCriteriaDTO;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;
import com.beachbnboneoneone.service.ForumService;
import com.beachbnboneoneone.util.ControllerUtils;





@Service
public class ForumServiceImpl extends GenericServiceImpl<Forum, Integer> implements ForumService {

    private final static Logger logger = LoggerFactory.getLogger(ForumServiceImpl.class);

	@Autowired
	ForumDAO forumDao;

	


	@Override
	public GenericDAO<Forum, Integer> getDAO() {
		return (GenericDAO<Forum, Integer>) forumDao;
	}
	
	public List<Forum> findAll () {
		List<Forum> forums = forumDao.findAll();
		
		return forums;	
		
	}

	public ResultDTO addForum(ForumDTO forumDTO, RequestDTO requestDTO) {

		Forum forum = new Forum();

		forum.setForumId(forumDTO.getForumId());


		forum.setTitle(forumDTO.getTitle());


		forum.setDescription(forumDTO.getDescription());


		forum.setCreatedDate(forumDTO.getCreatedDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		forum = forumDao.save(forum);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Forum> getAllForums(Pageable pageable) {
		return forumDao.findAll(pageable);
	}

	public Page<Forum> getAllForums(Specification<Forum> spec, Pageable pageable) {
		return forumDao.findAll(spec, pageable);
	}

	public ResponseEntity<ForumPageDTO> getForums(ForumSearchDTO forumSearchDTO) {
	
			Integer forumId = forumSearchDTO.getForumId(); 
 			String title = forumSearchDTO.getTitle(); 
 			String description = forumSearchDTO.getDescription(); 
   			String sortBy = forumSearchDTO.getSortBy();
			String sortOrder = forumSearchDTO.getSortOrder();
			String searchQuery = forumSearchDTO.getSearchQuery();
			Integer page = forumSearchDTO.getPage();
			Integer size = forumSearchDTO.getSize();

	        Specification<Forum> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, forumId, "forumId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Forum> forums = this.getAllForums(spec, pageable);
		
		//System.out.println(String.valueOf(forums.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(forums.getTotalPages()));
		
		List<Forum> forumsList = forums.getContent();
		
		ForumConvertCriteriaDTO convertCriteria = new ForumConvertCriteriaDTO();
		List<ForumDTO> forumDTOs = this.convertForumsToForumDTOs(forumsList,convertCriteria);
		
		ForumPageDTO forumPageDTO = new ForumPageDTO();
		forumPageDTO.setForums(forumDTOs);
		forumPageDTO.setTotalElements(forums.getTotalElements());
		return ResponseEntity.ok(forumPageDTO);
	}

	public List<ForumDTO> convertForumsToForumDTOs(List<Forum> forums, ForumConvertCriteriaDTO convertCriteria) {
		
		List<ForumDTO> forumDTOs = new ArrayList<ForumDTO>();
		
		for (Forum forum : forums) {
			forumDTOs.add(convertForumToForumDTO(forum,convertCriteria));
		}
		
		return forumDTOs;

	}
	
	public ForumDTO convertForumToForumDTO(Forum forum, ForumConvertCriteriaDTO convertCriteria) {
		
		ForumDTO forumDTO = new ForumDTO();
		
		forumDTO.setForumId(forum.getForumId());

	
		forumDTO.setTitle(forum.getTitle());

	
		forumDTO.setDescription(forum.getDescription());

	
		forumDTO.setCreatedDate(forum.getCreatedDate());

	

		
		return forumDTO;
	}

	public ResultDTO updateForum(ForumDTO forumDTO, RequestDTO requestDTO) {
		
		Forum forum = forumDao.getById(forumDTO.getForumId());

		forum.setForumId(ControllerUtils.setValue(forum.getForumId(), forumDTO.getForumId()));

		forum.setTitle(ControllerUtils.setValue(forum.getTitle(), forumDTO.getTitle()));

		forum.setDescription(ControllerUtils.setValue(forum.getDescription(), forumDTO.getDescription()));

		forum.setCreatedDate(ControllerUtils.setValue(forum.getCreatedDate(), forumDTO.getCreatedDate()));



        forum = forumDao.save(forum);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ForumDTO getForumDTOById(Integer forumId) {
	
		Forum forum = forumDao.getById(forumId);
			
		
		ForumConvertCriteriaDTO convertCriteria = new ForumConvertCriteriaDTO();
		return(this.convertForumToForumDTO(forum,convertCriteria));
	}







}
