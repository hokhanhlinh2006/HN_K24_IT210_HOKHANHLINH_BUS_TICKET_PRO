package project.bus_ticket_pro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import project.bus_ticket_pro.model.dto.TicketDTO;
import project.bus_ticket_pro.model.dto.TicketSearchDTO;
import project.bus_ticket_pro.model.entity.User;
import project.bus_ticket_pro.service.TicketService;
import project.bus_ticket_pro.service.UserService;

@Controller
@RequestMapping("/ticket")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final UserService userService;

    @GetMapping("/lookup")
    public String lookupPage(Model model) {
        model.addAttribute("searchDTO", new TicketSearchDTO());
        return "ticket/lookup";
    }

    @PostMapping("/lookup")
    public String lookup(@ModelAttribute("searchDTO") TicketSearchDTO dto, Model model) {
        TicketDTO ticket = ticketService.searchTicket(dto.getTicketCode(), dto.getPhone());
        if (ticket != null) {
            model.addAttribute("ticket", ticket);
        } else {
            model.addAttribute("notFound", true);
        }
        return "ticket/lookup";
    }

    @GetMapping("/my-tickets")
    public String myTickets(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("tickets", ticketService.findByUserId(user.getId()));
        return "ticket/my-tickets";
    }

    @PostMapping("/cancel/{id}")
    public String cancelTicket(@PathVariable Long id,
                               @AuthenticationPrincipal UserDetails userDetails,
                               RedirectAttributes redirectAttributes) {
        try {
            ticketService.cancelTicketByPassenger(id, userDetails.getUsername());
            redirectAttributes.addFlashAttribute("success", "Hủy vé thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/ticket/my-tickets";
    }
}
