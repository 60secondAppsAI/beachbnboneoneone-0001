package com.beachbnboneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.beachbnboneoneone.domain.PropertyType;
import com.beachbnboneoneone.dto.PropertyTypeDTO;
import com.beachbnboneoneone.dto.PropertyTypeSearchDTO;
import com.beachbnboneoneone.dto.PropertyTypePageDTO;
import com.beachbnboneoneone.dto.PropertyTypeConvertCriteriaDTO;
import com.beachbnboneoneone.service.GenericService;
import com.beachbnboneoneone.dto.common.RequestDTO;
import com.beachbnboneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyTypeService extends GenericService<PropertyType, Integer> {

	List<PropertyType> findAll();

	ResultDTO addPropertyType(PropertyTypeDTO propertyTypeDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyType(PropertyTypeDTO propertyTypeDTO, RequestDTO requestDTO);

    Page<PropertyType> getAllPropertyTypes(Pageable pageable);

    Page<PropertyType> getAllPropertyTypes(Specification<PropertyType> spec, Pageable pageable);

	ResponseEntity<PropertyTypePageDTO> getPropertyTypes(PropertyTypeSearchDTO propertyTypeSearchDTO);
	
	List<PropertyTypeDTO> convertPropertyTypesToPropertyTypeDTOs(List<PropertyType> propertyTypes, PropertyTypeConvertCriteriaDTO convertCriteria);

	PropertyTypeDTO getPropertyTypeDTOById(Integer propertyTypeId);







}





