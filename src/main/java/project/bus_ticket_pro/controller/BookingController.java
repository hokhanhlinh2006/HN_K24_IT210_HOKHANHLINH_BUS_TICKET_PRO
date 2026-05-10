package project.bus_ticket_pro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import project.bus_ticket_pro.model.dto.BookingDTO;
import project.bus_ticket_pro.model.dto.TicketDTO;
import project.bus_ticket_pro.model.dto.TripDTO;
import project.bus_ticket_pro.model.entity.User;
import project.bus_ticket_pro.repository.LocationRepository;
import project.bus_ticket_pro.service.SeatService;
import project.bus_ticket_pro.service.TicketService;
import project.bus_ticket_pro.service.TripService;
import project.bus_ticket_pro.service.UserService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {

    private final TripService tripService;
    private final SeatService seatService;
    private final TicketService ticketService;
    private final UserService userService;
    private final LocationRepository locationRepository;

    @GetMapping("/search")
    public String searchPage(@RequestParam(required = false) Long departureId,
                             @RequestParam(required = false) Long destinationId,
                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                             Model model) {
        // Gửi danh sách địa điểm sang View
        model.addAttribute("locations", locationRepository.findAll());
        // Nếu người dùng đã nhập đủ điều kiện tìm kiếm
        if (departureId != null && destinationId != null && date != null) {
            // Tìm danh sách chuyến xe
            List<TripDTO> trips = tripService.searchTrips(departureId, destinationId, date);
            // Gửi danh sách chuyến xe sang View
            model.addAttribute("trips", trips);
            // Gửi lại dữ liệu tìm kiếm
            model.addAttribute("departureId", departureId);
            model.addAttribute("destinationId", destinationId);
            model.addAttribute("date", date);
        }

        return "booking/search";
    }

    @GetMapping("/select-seat/{tripId}")
    public String selectSeat(@PathVariable Long tripId,
                             @AuthenticationPrincipal UserDetails userDetails,
                             Model model) {
        TripDTO trip = tripService.findById(tripId);
        model.addAttribute("trip", trip);
        model.addAttribute("seats", seatService.getSeatsByTrip(tripId));
        model.addAttribute("bookingDTO", new BookingDTO());

        if (userDetails != null) {
            User user = userService.findByUsername(userDetails.getUsername());
            if (user.getProfile() != null) {
                BookingDTO dto = new BookingDTO();
                dto.setTripId(tripId);
                dto.setPassengerName(user.getProfile().getFullName());
                dto.setPassengerPhone(user.getProfile().getPhone());
                model.addAttribute("bookingDTO", dto);
            }
        }

        return "booking/select-seat";
    }

    @PostMapping("/confirm")
    public String confirmBooking(@Valid @ModelAttribute("bookingDTO") BookingDTO dto,
                                 BindingResult result,
                                 @AuthenticationPrincipal UserDetails userDetails,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("trip", tripService.findById(dto.getTripId()));
            model.addAttribute("seats", seatService.getSeatsByTrip(dto.getTripId()));
            return "booking/select-seat";
        }

        try {
            TicketDTO ticket = ticketService.bookTicket(dto, userDetails.getUsername());
            redirectAttributes.addFlashAttribute("ticket", ticket);
            redirectAttributes.addFlashAttribute("success", "Đặt vé thành công! Mã vé: " + ticket.getTicketCode());
            return "redirect:/booking/result";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/booking/select-seat/" + dto.getTripId();
        }
    }

    @GetMapping("/result")
    public String bookingResult(Model model) {
        return "booking/confirm";
    }
}
