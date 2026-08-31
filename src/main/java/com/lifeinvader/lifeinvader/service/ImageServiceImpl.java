package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.model.Image;
import com.lifeinvader.lifeinvader.repository.ImageRepository;
import com.lifeinvader.lifeinvader.service.ImageService;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifeinvader.lifeinvader.exception.ErrorMessage;

@Service
public class ImageServiceImpl implements ImageService {
    private ImageRepository imageRepository;
    
    private static final Tika TIKA = new Tika();

    private boolean isValidImage(byte[] imageBytes){
        if (imageBytes == null || imageBytes.length == 0){
            return false;
        }
        String mimeType = TIKA.detect(imageBytes);

        return mimeType != null && mimeType.startsWith("image/");
    }

    public ImageServiceImpl(ImageRepository imageRepository){
        this.imageRepository = imageRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Image addImage(Image image){
        byte[] imageBytes = image.getContent();
        
        boolean hasName = !image.getName().equals(null);
        if (!isValidImage(imageBytes) || !hasName){
            throw new IllegalArgumentException(
                ErrorMessage.IMAGE_INVALID_CONTENT.format(image.getId())
            );
        }
        
        return imageRepository.save(image);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Image getImageById(Long id){
        Optional<Image> image = imageRepository.findById(id);

        if (!image.isPresent()){
            throw new RuntimeException(ErrorMessage.IMAGE_DOES_NOT_EXIST.format(id));
        }
        return image.get();
    }

    /**
     * Remove an image by its id
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void removeImageById(Long id){
        Optional<Image> image = imageRepository.findById(id);

        if (!image.isPresent()){
            throw new RuntimeException(ErrorMessage.IMAGE_DOES_NOT_EXIST.format(id));
        }

        imageRepository.delete(image.get());
    };

    /**
     * Update the content of an image
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Image updateImage(Long id, Image newImg){
        Optional<Image> image = imageRepository.findById(id);

        if (!image.isPresent()){
            throw new RuntimeException(ErrorMessage.IMAGE_DOES_NOT_EXIST.format(id));
        }

        Image img = image.get();
        img.setId(newImg.getId());
        img.setContent(newImg.getContent());
        img.setName(newImg.getName());

        return imageRepository.save(img);
    };
}
