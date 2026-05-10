package project.bus_ticket_pro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import project.bus_ticket_pro.repository.LocationRepository;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final LocationRepository locationRepository;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        return "home";
    }
}
