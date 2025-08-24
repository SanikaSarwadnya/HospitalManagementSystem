package com.hospitalAppointment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.model.SliderImage;
import com.hospitalAppointment.response.SuccessResponse;


@Service
public interface SliderService {
	
	public SuccessResponse saveSliderImage(SliderImage sliderImage, MultipartFile listImages);
	
	public SuccessResponse getAllSliderImages();

	public SuccessResponse deleteImages(Long sliderImageId);

	public SuccessResponse getSliderImageById(Long sliderImageId);

}
