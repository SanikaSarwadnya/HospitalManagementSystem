
package com.hospitalAppointment.serviceImpl;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hospitalAppointment.dto.AppointmentDTO;
import com.hospitalAppointment.dto.LoginRequest;
import com.hospitalAppointment.dto.PatientDTO;
import com.hospitalAppointment.dto.PatientLoginResponse;
import com.hospitalAppointment.dto.SlotDTO;
import com.hospitalAppointment.enums.Slot_Type;
import com.hospitalAppointment.model.Appointment;
import com.hospitalAppointment.model.Patient;
import com.hospitalAppointment.model.Slot;
import com.hospitalAppointment.model.StoredImages;
import com.hospitalAppointment.repository.AppointmentRepository;
import com.hospitalAppointment.repository.PatientRepository;
import com.hospitalAppointment.repository.SlotRepository;
import com.hospitalAppointment.response.SuccessResponse;
import com.hospitalAppointment.service.AppointmentService;
import com.hospitalAppointment.service.PatientService;
import com.hospitalAppointment.service.S3StorageService;
import com.hospitalAppointment.service.SlotService;

@Service
public class SlotServiceImple implements SlotService {

	@Autowired
	private SlotRepository slotRepository;

	@Autowired
	private S3StorageService s3Storage;

	@Autowired
	private ModelMapper modelMapper;

	private SuccessResponse response = new SuccessResponse();

	@Override
	public SuccessResponse saveOrUpdateSlot(SlotDTO slotDTO) {

		Slot slot = modelMapper.map(slotDTO, Slot.class);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();

		if (slotDTO.getSlot_id() != null) {
			Optional<Slot> byId = slotRepository.findById(slotDTO.getSlot_id());
			if (byId.isEmpty()) {
				response.idNotFound();
				return response;
			}
			slot.setCreation_time(byId.get().getCreation_time());
			slotRepository.save(slot);
			
			response.updateResponse(slotDTO);
		} else {
			slot.setCreation_time(formatter.format(now));
			slotRepository.save(slot);
			response.saveResponse(slotDTO);

		}

		return response;
	}

	@Override
    public SuccessResponse getAllSlot() {
        List<Slot> slots = slotRepository.findAll();
        List<SlotDTO> slotDTOs = slots.stream()
                                      .map(slot -> modelMapper.map(slot, SlotDTO.class))
                                      .collect(Collectors.toList());
        response.getResponse(slotDTOs);
        return response;
    }

    @Override
    public SuccessResponse getSlotById(Long id) {
        Optional<Slot> slot = slotRepository.findById(id);
        if (slot.isEmpty()) {
            response.idNotFound();
            return response;
        }
        SlotDTO slotDTO = modelMapper.map(slot.get(), SlotDTO.class);
        response.getResponse(slotDTO);
        return response;
    }

    @Override
    public SuccessResponse deleteSlot(Long id) {
        Optional<Slot> slot = slotRepository.findById(id);
        if (slot.isEmpty()) {
            response.idNotFound();
            return response;
        }
        Slot slot2=slot.get();
        slot2.setSlot_status(false);
        slotRepository.save(slot2);
        response.deleteResponse(slot2);
        return response;
    }

}
