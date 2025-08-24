package com.hospitalAppointment.serviceImpl;

import java.io.IOException;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.hospitalAppointment.model.SliderImage;
import com.hospitalAppointment.model.StoredImages;
import com.hospitalAppointment.repository.SliderRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.S3StorageService;
import com.hospitalAppointment.service.SliderService;

@Service
public class SliderServiceImple implements SliderService {

	@Autowired
	private SliderRepository sliderRepository;

	@Autowired
	private S3StorageService s3Storage;


	@Autowired
	ModelMapper modelMapper;

	SuccessResponse response = new SuccessResponse();


	@Override
	public SuccessResponse saveSliderImage(SliderImage sliderImage, MultipartFile sliderImageFile) {

		if (sliderImageFile == null || sliderImageFile.isEmpty()) {
			response.setMessage("Add an image");
			return response;
		}

		StoredImages storedImage;
		try {
			storedImage = s3Storage.storeFile(sliderImageFile.getOriginalFilename(), sliderImageFile.getInputStream(),
					sliderImageFile.getSize(), 3);

			sliderImage.setSlider_image_link(storedImage.getImg_link());
			sliderImage.setSlider_image_name(storedImage.getImage_name());
		} catch (IOException e) {
			e.printStackTrace();
			return response;
		}

		sliderRepository.save(sliderImage);

		response.setResponse(sliderImage);
		response.setStatus(true);
		response.setMessage("Image saved successfully..!");
		response.setStatusCode(HttpStatus.OK);
		return response;
	}

	  @Override
	    public SuccessResponse getSliderImageById(Long sliderImageId) {
	        Optional<SliderImage> optionalSliderImage = sliderRepository.findById(sliderImageId);
	        if (!optionalSliderImage.isPresent()) {
	            response.data_not_found(); 
	            return response;
	        }
	        SliderImage sliderImage = optionalSliderImage.get();
	        response.getResponse(sliderImage);
	        return response;
	    }
	
	@Override
	public SuccessResponse getAllSliderImages() {
		List<SliderImage> images = sliderRepository.findAll();
		if (images.isEmpty()) {
            response.data_not_found(); 
			return response;
		}

		response.getResponse(images);
		return response;
	}



	@Override
    public SuccessResponse deleteImages(Long sliderImageId) {
        // Check if the image exists
        Optional<SliderImage> optionalSliderImage = sliderRepository.findById(sliderImageId);
        if (optionalSliderImage.isEmpty()) {
            response.data_not_found(); 
            return response;
        }

        // Retrieve the image entity
        SliderImage sliderImage = optionalSliderImage.get();

        // Delete the image from S3
        s3Storage.deleteFile(sliderImage.getSlider_image_link());

        // Delete the image record from the database
        sliderRepository.deleteById(sliderImageId);

        // Set success response
    	response.setResponse(sliderImageId);
	 	response.setStatus(true);
	 	response.setMessage("Image deleted successfully..!");
	 	response.setStatusCode(HttpStatus.OK);      
	 	return response;
    }

}
