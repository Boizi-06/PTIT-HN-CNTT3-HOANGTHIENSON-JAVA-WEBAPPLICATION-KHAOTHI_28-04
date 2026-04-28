package com.example.spacecraftmanagement.controller;

import com.example.spacecraftmanagement.entity.Spacecraft;
import com.example.spacecraftmanagement.service.SpacecraftService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/spacecraft")
public class SpacecraftController {

    private final SpacecraftService service;

    public SpacecraftController(SpacecraftService service) {
        this.service = service;
    }

    // Danh sách + Phân trang + Tìm kiếm
    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "5") int size,
                       @RequestParam(required = false) String keyword,
                       Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Spacecraft> spacecraftPage = service.searchSpacecraft(keyword, pageable);

        model.addAttribute("spacecraftPage", spacecraftPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", spacecraftPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("spacecraftList", spacecraftPage.getContent());

        return "spacecraft/list";   // templates/spacecraft/list.html
    }

    // Form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("spacecraft", new Spacecraft());
        return "spacecraft/add";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("spacecraft") Spacecraft spacecraft,
                      BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "spacecraft/add";
        }
        service.save(spacecraft);
        return "redirect:/spacecraft";
    }

    // Form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Spacecraft sc = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid spacecraft Id:" + id));
        model.addAttribute("spacecraft", sc);
        return "spacecraft/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("spacecraft") Spacecraft spacecraft,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "spacecraft/edit";
        }
        spacecraft.setId(id);
        service.save(spacecraft);
        return "redirect:/spacecraft";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/spacecraft";
    }
}