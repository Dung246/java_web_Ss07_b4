package com.example.java_web_ss07_b4.controller;

import com.example.java_web_ss07_b4.model.Food;
import com.example.java_web_ss07_b4.service.FoodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.io.File;

@Controller
@RequestMapping("/food")
public class FoodController {

    @GetMapping("/add")
    public String showForm() {
        return "add";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String category,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Chưa chọn ảnh!");
            return "add";
        }

        if (price < 0) {
            model.addAttribute("error", "Giá >= 0!");
            return "add";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            String original = file.getOriginalFilename();
            String newFileName = System.currentTimeMillis() + "_" + original;
            String fullPath = uploadDir + newFileName;
            file.transferTo(new File(fullPath));
            int id = FoodService.nextId();
            Food food = new Food(id, name, price, category, fullPath);
            FoodService.add(food);
            redirectAttributes.addFlashAttribute("success", "Thêm thành công");
            return "redirect:/food/detail?id=" + id;
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Upload lỗi!");
            return "add";
        }
    }

    @GetMapping("/detail")
    public String detail(@RequestParam int id, Model model) {
        Food food = FoodService.findById(id);
        model.addAttribute("food", food);
        return "food-detail";
    }
}