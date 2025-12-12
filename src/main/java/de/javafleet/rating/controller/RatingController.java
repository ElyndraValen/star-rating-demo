package de.javafleet.rating.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RatingController {

    // Simulierter aktueller Wert (in echt: aus der Datenbank)
    private int currentRating = 0;
    
    @Value("${myvalue}")
    private String value;

    /**
     * Zeigt die Seite mit der Sternchenbewertung
     */
    @GetMapping("/")
    public String showRatingPage(Model model) {
        System.out.println("Wert aus der application Properties:"+value);
        model.addAttribute("rating", currentRating);
        model.addAttribute("productName", "Java Fleet Kaffeetasse ☕");
        return "rating";
    }

    /**
     * Verarbeitet die abgegebene Bewertung
     */
    @PostMapping("/rate")
    public String submitRating(
            @RequestParam(value = "rating", required = false) Integer rating,
            RedirectAttributes redirectAttributes) {
        
        // Null-Check: Wurde überhaupt ein Stern ausgewählt?
        if (rating == null) {
            redirectAttributes.addFlashAttribute("error", 
                "Bitte wähle mindestens einen Stern aus.");
            return "redirect:/";
        }
        
        // Validierung: Nur Werte von 1-5 akzeptieren
        if (rating < 1 || rating > 5) {
            redirectAttributes.addFlashAttribute("error", 
                "Ungültige Bewertung. Bitte wähle 1-5 Sterne.");
            return "redirect:/";
        }
        
        // Bewertung speichern (hier nur in-memory)
        this.currentRating = rating;
        
        // Erfolgsmeldung
        String message = switch (rating) {
            case 1 -> "Schade! Nur 1 Stern. Wir arbeiten daran, besser zu werden!";
            case 2 -> "2 Sterne - da ist noch Luft nach oben.";
            case 3 -> "3 Sterne - solide Mitte. Danke!";
            case 4 -> "4 Sterne - fast perfekt! 🌟";
            case 5 -> "5 Sterne - Wow, danke für die Bestnote! 🎉";
            default -> "Danke für deine Bewertung!";
        };
        
        redirectAttributes.addFlashAttribute("success", message);
        
        return "redirect:/";
    }
}
