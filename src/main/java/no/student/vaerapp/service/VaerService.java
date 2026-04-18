package no.student.vaerapp.service;

import no.student.vaerapp.model.VaerData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Tjenesteklasse som håndterer kommunikasjon med OpenWeatherMap sitt API.
 * Henter og pakker ut værdata basert på bynavn.
 */
@Service
public class VaerService {

    @Value("${vaer.api.nokkel}")
    private String apiNokkel;

    @Value("${vaer.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    /**
     * Konstruktør – Spring injiserer RestTemplate automatisk.
     *
     * @param restTemplate HTTP-klient brukt til API-kall
     */
    public VaerService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Henter værdata for en gitt by.
     * Gjør et GET-kall mot OpenWeatherMap og mapper svaret til {@link VaerData}.
     *
     * @param bynavn Navnet på byen man vil hente vær for
     * @return VaerData-objekt med relevant informasjon, eller {@code null} hvis byen ikke finnes
     */
    public VaerData hentVaer(String bynavn) {
        String url = apiUrl + "?q=" + bynavn + "&appid=" + apiNokkel + "&units=metric&lang=no";

        try {
            Map<?, ?> respons = restTemplate.getForObject(url, Map.class);
            if (respons == null) return null;

            return pakkUtVaerData(respons);

        } catch (HttpClientErrorException e) {
            // By ikke funnet eller ugyldig forespørsel
            return null;
        }
    }

    /**
     * Pakker ut rådata fra API-svaret og bygger et {@link VaerData}-objekt.
     *
     * @param respons Råsvaret fra OpenWeatherMap som et Map
     * @return Ferdig utfylt VaerData-objekt
     */
    @SuppressWarnings("unchecked")
    private VaerData pakkUtVaerData(Map<?, ?> respons) {
        Map<String, Object> hoved = (Map<String, Object>) respons.get("main");
        Map<String, Object> vind = (Map<String, Object>) respons.get("wind");
        Map<String, Object> sys = (Map<String, Object>) respons.get("sys");

        // OpenWeatherMap returnerer en liste med værbeskrivelser
        var vaerListe = (java.util.List<Map<String, Object>>) respons.get("weather");
        Map<String, Object> vaerInfo = vaerListe.get(0);

        double temp = ((Number) hoved.get("temp")).doubleValue();
        int fuktighet = ((Number) hoved.get("humidity")).intValue();
        double vindHast = ((Number) vind.get("speed")).doubleValue();

        String by = (String) respons.get("name");
        String land = (String) sys.get("country");
        String beskrivelse = (String) vaerInfo.get("description");
        String ikon = (String) vaerInfo.get("icon");

        return new VaerData(by, land, temp, beskrivelse, fuktighet, vindHast, ikon);
    }
}