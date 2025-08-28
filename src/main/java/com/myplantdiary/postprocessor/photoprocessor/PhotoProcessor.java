package com.myplantdiary.postprocessor.photoprocessor;

import net.coobird.thumbnailator.Thumbnails;
import net.coobird.thumbnailator.geometry.Positions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class PhotoProcessor {

    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;


    @KafkaListener(topics="photo-topic")
    public void processPhoto(String path) {
        System.out.println("Path is: " + path);
        Path photoPath = Paths.get(path).getParent();
        Path fileName = Paths.get(path).getFileName();
        /** Orignal png file with full path */
        File file = new File(path);

        String thumbnailPath = photoPath + File.separator + "thumbnail" + File.separator + fileName;
        /** thumbnail  png file with full path */

        File thumbnailFile = new File(thumbnailPath);

//        String watermarkPath = photoPath + File.separator + "watermark.png";

        try {
            //  above 2 file objects original and thumbnail, created to see the size and reduce them
            Thumbnails.of(file).size(100, 100).toFile(thumbnailFile);

            kafkaTemplate.send("photoOut", path);//success topic
        } catch (IOException e) {
            e.printStackTrace();
            kafkaTemplate.send("photoException", path); //exception topic
        }

    }


}
