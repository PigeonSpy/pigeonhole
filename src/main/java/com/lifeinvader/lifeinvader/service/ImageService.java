package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.model.Image;

public interface ImageService {
    /**
     * Add an image given the image content
     * @param image
     * @return the added image
     */
    Image addImage(Image image);
    
    /**
     * Get an image by the supplied id
     * @param id the image id
     */
    Image getImageById(Long id);

    /**
     * Remove an image by its id
     * @param id the image id
     */
    void removeImageById(Long id);

    /**
     * Update the content of an image
     * @param id the image to update
     * @param img the updated content
     * @return the updated image
     */
    Image updateImage(Long id, Image img);
}
