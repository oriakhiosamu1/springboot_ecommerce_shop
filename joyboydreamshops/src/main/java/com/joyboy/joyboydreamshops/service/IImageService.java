package com.joyboy.joyboydreamshops.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.joyboy.joyboydreamshops.model.Image;

import com.joyboy.joyboydreamshops.DTO.ImageDTO;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    List<ImageDTO> saveImages(List<MultipartFile> files, Long productId);
    void updateImage (MultipartFile file, Long id);
}
