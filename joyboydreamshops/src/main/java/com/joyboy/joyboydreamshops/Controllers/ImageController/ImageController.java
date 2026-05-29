package com.joyboy.joyboydreamshops.Controllers.ImageController;

import java.sql.SQLException;
import java.util.List;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.joyboy.joyboydreamshops.DTO.ImageDTO;
import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.model.Image;
import com.joyboy.joyboydreamshops.service.ImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/images")
@RequiredArgsConstructor
public class ImageController {

    private final ImageService imageService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse> saveImages( @RequestParam List<MultipartFile> files, @RequestParam Long productId ) {
        try {
            List<ImageDTO> imageDtos = imageService.saveImages(files, productId);
            return ResponseEntity.ok(ApiResponse.of("Upload successful!", imageDtos));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Upload failed!", e.getMessage()));
        }
    }

    @GetMapping("/image/download/{imageId}")
    public ResponseEntity<Resource> downloadImage(@PathVariable Long imageId){
        Image image = imageService.getImageById(imageId);
        ByteArrayResource resource;

        try {
            resource = new ByteArrayResource(image.getImage().getBytes(1, (int)image.getImage().length()));
                return ResponseEntity.ok().contentType(MediaType.parseMediaType(image.getFileType()))
                .header("Content-Disposition", "attachment; filename=\"" + image.getFileName() + "\"")
                .body(resource);
        } catch (SQLException e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/image/update/{imageId}")
    public ResponseEntity<ApiResponse> updateImage (@PathVariable Long imageId, @RequestParam MultipartFile file) {
        try {
            Image image = imageService.getImageById(imageId);
            if(image != null){
                imageService.updateImage(file, imageId);
                return ResponseEntity.ok(ApiResponse.of("Update successful!", image));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Update failed!", e.getMessage()));
        }
        return ResponseEntity.status(404).body(ApiResponse.of("Image not found!", null));
    }

    @DeleteMapping("/image/delete/{imageId}")
    public ResponseEntity<ApiResponse> deleteImage (@PathVariable Long imageId) {
        try {
            imageService.deleteImageById(imageId);
            return ResponseEntity.ok(ApiResponse.of("Delete successful!", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Delete failed!", e.getMessage()));
        }
    }


}
