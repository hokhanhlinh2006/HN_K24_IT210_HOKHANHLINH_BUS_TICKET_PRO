package project.bus_ticket_pro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import project.bus_ticket_pro.model.dto.TripDTO;
import project.bus_ticket_pro.repository.LocationRepository;
import project.bus_ticket_pro.repository.RouteRepository;
import project.bus_ticket_pro.service.BusService;
import project.bus_ticket_pro.service.TripService;

@Controller
@RequestMapping("/admin/trip")
@RequiredArgsConstructor
public class AdminTripController {

    private final TripService tripService;
    private final BusService busService;
    private final LocationRepository locationRepository;
    private final RouteRepository routeRepository;

    // Hiển thị danh sách chuyến xe
    @GetMapping
    public String list(Model model) {
        model.addAttribute("trips", tripService.findAll());
        return "admin/trip-list";
    }
    // Hiển thị form tạo chuyến xe
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("tripDTO", new TripDTO());
        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        model.addAttribute("buses", busService.findAll());
        return "admin/trip-form";
    }
    // Xử lý tạo chuyến xe
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("tripDTO") TripDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("locations", locationRepository.findAll());
            model.addAttribute("routes", routeRepository.findAll());
            model.addAttribute("buses", busService.findAll());
            return "admin/trip-form";
        }
        try {
            // Gọi service tạo chuyến xe
            tripService.createTrip(dto);
            redirectAttributes.addFlashAttribute("success", "Tạo chuyến xe thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/trip";
    }
}
