package az.developia.SelcanCarProject.controller;

import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import az.developia.SelcanCarProject.entity.MenuEntity;
import az.developia.SelcanCarProject.repository.MenuRepository;

@RestController
@RequestMapping("/menus")
public class MenuController {

    @Autowired
    private MenuRepository repository;

    @GetMapping
    public List<MenuEntity> getValues(@RequestHeader(value = "Accept-Language") Locale lang) {
        String language = lang.getLanguage();
        return repository.findAllByLanguage(language);
    }
}
