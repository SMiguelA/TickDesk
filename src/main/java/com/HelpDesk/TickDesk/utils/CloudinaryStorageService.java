package com.HelpDesk.TickDesk.utils;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

public class CloudinaryStorageService {
    private final Cloudinary cloudinary;

    public CloudinaryStorageService(Cloudinary cloudinary){
        this.cloudinary = cloudinary;
    }

    public Map<String, Object> uploadImage(MultipartFile file, String folder) throws IOException {
        if(file.isEmpty()){
            throw new IllegalArgumentException("Empty file.");
        }

        Map<String, Object> params = ObjectUtils.asMap(
                "folder", folder,
                "resource_type", "image"
        );

        return cloudinary.uploader().upload(file.getBytes(), params);
    }
}
