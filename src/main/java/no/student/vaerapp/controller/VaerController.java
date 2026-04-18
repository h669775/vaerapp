package no.student.vaerapp.controller;

import no.student.vaerapp.model.VaerData;
import no.student.vaerapp.service.VaerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Kontroller som håndterer HTTP-forespørsler for værapplikasjonen.
 * Mottar input fra brukeren, kaller tjenesten og sender data til visningslaget.
 */
@Controller
public class VaerController {

    private final VaerService vaerService;

    /**
     * Konstruktørinjeksjon av VaerService.
     *
     * @param vaerService Tjenesten som henter værdata
     */
    public VaerController(VaerService vaerService) {
        this.vaerService = vaerService;
    }

    /**
     * Viser startsiden. Ingen søk er utført ennå.
     *
     * @param model Spring MVC-modellen som sendes til Thymeleaf
     * @return Navn på HTML-malen som skal vises
     */
    @GetMapping("/")
    public String visStartside(Model model) {
        return "index";
    }

    /**
     * Håndterer værsøk basert på bynavn oppgitt av brukeren.
     * Legger til resultat eller feilmelding i modellen avhengig av om byen ble funnet.
     *
     * @param bynavn Bynavnet fra søkeskjemaet
     * @param model  Spring MVC-modellen
     * @return Navn på HTML-malen som skal vises
     */
    @GetMapping("/vær")
    public String sokEtterVaer(@RequestParam(name = "by", defaultValue = "") String bynavn, Model model) {
        if (bynavn.isBlank()) {
            model.addAttribute("feil", "Vennligst skriv inn et bynavn.");
            return "index";
        }

        VaerData data = vaerService.hentVaer(bynavn.trim());

        if (data == null) {
            model.addAttribute("feil", "Fant ingen by med navn \"" + bynavn + "\". Sjekk stavemåten og prøv igjen.");
        } else {
            model.addAttribute("vaer", data);
        }

        model.addAttribute("sokeord", bynavn);
        return "index";
    }
}