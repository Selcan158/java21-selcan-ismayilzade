package az.developia.java21SelcanLibrarian.controller;

	import java.io.IOException;
	import java.io.InputStream;
	import java.nio.file.Files;
	import java.nio.file.Paths;
	import java.nio.file.StandardCopyOption;
	import java.util.UUID;

	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RequestParam;
	import org.springframework.web.bind.annotation.RestController;
	import org.springframework.web.multipart.MultipartFile;

	@RestController
	@RequestMapping("/files")
	public class FileController {

	    @PostMapping
	    public String addFile(@RequestParam("file") MultipartFile file) throws IOException {
	        long size = file.getSize();
	        if (size > 500_000) { // 500 KB limit
	            return "Error: Faylın ölçüsü maksimum 500 KB ola bilər!";
	        }

	        String originalFilename = file.getOriginalFilename();
	        InputStream inputStream = file.getInputStream();
	        String uniqueFileName = generateUniqueFileName(originalFilename);

	        // Faylı C:/java21 qovluğuna yadda saxlayır
	        Files.copy(inputStream, Paths.get("C:/java21file/" + uniqueFileName), StandardCopyOption.REPLACE_EXISTING);


	        return "Uğurla yükləndi: " + uniqueFileName;
	    }

	    private String generateUniqueFileName(String originalFileName) {
	        if (originalFileName == null || originalFileName.trim().isEmpty()) {
	            throw new IllegalArgumentException("Fayl adı boş ola bilməz.");
	        }

	        String fileExtension = "";
	        int dotIndex = originalFileName.lastIndexOf('.');
	        if (dotIndex > 0 && dotIndex < originalFileName.length() - 1) {
	            fileExtension = originalFileName.substring(dotIndex);
	        }

	        String uniqueId = UUID.randomUUID().toString();
	        return uniqueId + fileExtension;
	    }
	}
