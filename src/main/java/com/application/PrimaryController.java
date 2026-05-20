package com.application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PrimaryController {
    
    @FXML
    ImageView imgMyImage;
    Button btnMyButton;
    
    Image happyImage = new Image(getClass().getResourceAsStream("Happy.png"));
    Image sadImage = new Image(getClass().getResourceAsStream("Sad.png"));
    
    public void displayImage() {
        if (imgMyImage.getImage() == happyImage) {
            imgMyImage.setImage(sadImage);
        } else {
            imgMyImage.setImage(happyImage);
        }
    }
}