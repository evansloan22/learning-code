package com.tamingthymeleaf.tamingthymeleaf;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
public class RootController {

    /*
    (Model model) {...} →
        Model型のmodelオブジェクトを引数として受け取ります。
        Modelは、ControllerからThymeleafなどのViewへデータを渡すために使用します。
        Modelに入れたデータを index.html から利用できます。
     */
    @GetMapping
    public String index(Model model) {
        model.addAttribute("pageTitle", "Taming Thymeleaf"); // Modelに「pageTitle」という名前で「Taming Thymeleaf」というデータを登録します。
        model.addAttribute("scientists", List.of("Albert Einstein",  // Modelに「scientists」という名前で、科学者3人のリストを登録します。
                "Niels Bohr", "James Clerk Maxwell"));

        return "index";
    }
}
