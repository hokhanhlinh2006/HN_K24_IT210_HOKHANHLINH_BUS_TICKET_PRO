package project.bus_ticket_pro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import project.bus_ticket_pro.service.TicketService;

@Controller
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final TicketService ticketService;

    @GetMapping("/tickets")
    public String pendingTickets(Model model) {
        model.addAttribute("tickets", ticketService.findPendingTickets());
        return "staff/pending-tickets";
    }

    @PostMapping("/tickets/confirm/{id}")
    public String confirmTicket(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ticketService.confirmTicket(id);
            redirectAttributes.addFlashAttribute("success", "Xác nhận thanh toán thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/staff/tickets";
    }

    @PostMapping("/tickets/cancel/{id}")
    public String cancelTicket(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ticketService.cancelTicketByStaff(id);
            redirectAttributes.addFlashAttribute("success", "Hủy vé thành công! Ghế đã được giải phóng.");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/staff/tickets";
    }
}
