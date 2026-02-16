package com.foodMood.FoodMood.MyController;


import com.foodMood.FoodMood.EntityClass.Mood;
import com.foodMood.FoodMood.MYService.MYService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class MyControllerClass {

    private final MYService service;

    @GetMapping("/")
    public  String loadMain(){
        return "welcome";
    }

    @GetMapping("/wish")
    public String loadWish(){
        return "wish";
    }

    @PostMapping("/wishSave")
    public String saveInfo(Mood mood1, Model model){
service.saveInfo(mood1);
        String food = service.recomendFood(mood1.getEmotion(), mood1.getAge());
        String img = food.toLowerCase().replace(" ", "_") + ".png";

        model.addAttribute("food", food);
        model.addAttribute("name", mood1.getName());
        model.addAttribute("img", img);

        return "result";

    }
}
