package project.bus_ticket_pro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import project.bus_ticket_pro.model.dto.BusDTO;
import project.bus_ticket_pro.service.BusService;

@Controller
@RequestMapping("/admin/bus")
@RequiredArgsConstructor
public class AdminBusController {

    private final BusService busService;
    // Hiển thị danh sách xe
    @GetMapping
    public String list(Model model) {
        // Gửi danh sách xe sang View
        model.addAttribute("buses", busService.findAll());
        return "admin/bus-list";
    }
    // Hiển thị form thêm xe
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("busDTO", new BusDTO());
        return "admin/bus-form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("busDTO") BusDTO dto,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/bus-form";
        }
        try {
            busService.create(dto);
            redirectAttributes.addFlashAttribute("success", "Thêm xe thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/bus";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("busDTO", busService.findById(id));
        return "admin/bus-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("busDTO") BusDTO dto,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/bus-form";
        }
        try {
            busService.update(id, dto);
            redirectAttributes.addFlashAttribute("success", "Cập nhật xe thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/bus";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            busService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa xe thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/bus";
    }
}
