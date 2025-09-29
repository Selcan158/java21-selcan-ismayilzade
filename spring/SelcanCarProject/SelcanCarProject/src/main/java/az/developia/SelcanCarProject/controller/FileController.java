package az.developia.SelcanCarProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import az.developia.SelcanCarProject.config.MyVars;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private MyVars myVars;

    @GetMapping
    public void downloadFile() {
        System.out.println(myVars.getFileLocation());
    }
}
