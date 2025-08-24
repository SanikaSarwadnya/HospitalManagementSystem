package com.hospitalAppointment.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.springframework.stereotype.Service;

import com.hospitalAppointment.model.StoredImages;

@Service
public interface S3StorageService {

	StoredImages storeFile(String filename, InputStream content, long length, Integer recordId);

	ByteArrayOutputStream downloadFile(String blobitem);

	List<String> listFiles();

	void deleteFile(String keyName);

}
