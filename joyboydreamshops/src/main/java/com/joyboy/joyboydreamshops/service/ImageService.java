package com.joyboy.joyboydreamshops.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.joyboy.joyboydreamshops.DTO.ImageDTO;
import com.joyboy.joyboydreamshops.Exception.ImageNotFoundException;
import com.joyboy.joyboydreamshops.Repository.ImageRepository;
import com.joyboy.joyboydreamshops.model.Image;
import com.joyboy.joyboydreamshops.model.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService {

    private final ImageRepository imageRepository;
    private final ProductService productService;

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id).orElseThrow(() -> new ImageNotFoundException("Image not found with id: " + id));
    }

    @Override
    public void deleteImageById(Long id) {
        imageRepository.findById(id).ifPresentOrElse(imageRepository::delete, () -> new ImageNotFoundException("Image not found with id: " + id));
    }

    @Override
    public List<ImageDTO> saveImages(List<MultipartFile> files, Long productId) {
        Product product = productService.getProductById(productId);
        List<ImageDTO> imageDTOs = new ArrayList <> ();

        // for(MultipartFile file : files) {
        //     try {
        //         Image image = new Image();
        //         image.setFileName(file.getOriginalFilename());
        //         image.setFileType(file.getContentType());
        //         image.setImage(new SerialBlob(file.getBytes()));
        //         image.setProduct(product);

        //         String buildDownloadUrl = "/api/v1/images/image/download/";
        //         String downloadUrl = buildDownloadUrl + image.getId();
        //         image.setDownloadUrl(downloadUrl);
                
        //         Image imageSaved = imageRepository.save(image);

        //         imageSaved.setDownloadUrl(buildDownloadUrl + imageSaved.getId());
        //         imageRepository.save(imageSaved);

        //         ImageDTO imageDTO = new ImageDTO();
        //         imageDTO.setId(imageSaved.getId());
        //         imageDTO.setFileName(imageSaved.getFileName());
        //         imageDTO.setDownloadUrl(imageSaved.getDownloadUrl());
        //         imageDTOs.add(imageDTO);

        //     } catch (IOException e) {
        //         throw new RuntimeException("Failed to read file data: " + e.getMessage());
        //     } catch (SQLException e) {
        //         throw new RuntimeException("Failed to store image in DB: " + e.getMessage());
        //     }
        // }

        for (MultipartFile file : files) {
            try {
                Image image = new Image();
                image.setFileName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

                // ✅ Save first to generate the ID
                Image imageSaved = imageRepository.save(image);

                // ✅ Then set the download URL using the generated ID
                String buildDownloadUrl = "/api/v1/images/image/download/";
                imageSaved.setDownloadUrl(buildDownloadUrl + imageSaved.getId());
                imageRepository.save(imageSaved);

                ImageDTO imageDTO = new ImageDTO();
                imageDTO.setImageId(imageSaved.getId());
                imageDTO.setImageName(imageSaved.getFileName());
                imageDTO.setDownloadUrl(imageSaved.getDownloadUrl());
                imageDTOs.add(imageDTO);

            } catch (IOException e) {
                throw new RuntimeException("Failed to read file data: " + e.getMessage());
            } catch (SQLException e) {
                throw new RuntimeException("Failed to store image in DB: " + e.getMessage());
            }
        }

        return null;

    }

    @Override
    public void updateImage(MultipartFile file, Long id) {
        // Null check
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File must not be empty");
        }

        Image image = getImageById(id);

        try {
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setImage(new SerialBlob(file.getBytes()));
            imageRepository.save(image);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file data: " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException("Failed to store image in DB: " + e.getMessage());
        }
    }

}
