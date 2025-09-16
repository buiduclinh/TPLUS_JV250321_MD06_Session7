package ra.edu.image.service;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
    @Autowired
    private Cloudinary cloudinary;
    public String uploadImage(String fileName, MultipartFile file) throws IOException {
        Map<String,Object> map = cloudinary.uploader().upload(fileName.getBytes(),Map.of("file",file));
        return String.valueOf(map.get("id"));
    }
}
