package com.miitotravel.common;

import java.nio.file.Path;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

    public void jpeg(Path input, Path output, double quality) {
        try {
            Thumbnails.of(input.toFile())
                    .scale(1.0)
                    .outputFormat("jpg")
                    .outputQuality(quality)
                    .toFile(output.toFile());
        } catch (Exception ex) {
            throw new IllegalStateException(ex.getMessage(), ex);
        }
    }
}
