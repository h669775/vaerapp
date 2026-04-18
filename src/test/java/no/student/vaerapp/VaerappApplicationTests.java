package no.student.vaerapp;

import no.student.vaerapp.model.VaerData;
import no.student.vaerapp.service.VaerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;

/**
 * Enkle tester for VaerService.
 * Bruker Mockito til å simulere API-kallet slik at vi ikke
 * trenger en ekte nøkkel under testing.
 */
@SpringBootTest
class VaerServiceTest {

    @Autowired
    private VaerService vaerService;

    @MockBean
    private RestTemplate restTemplate;

    /**
     * Tester at hentVaer() returnerer null når API-svaret er null.
     * Simulerer en situasjon der nettverket er nede eller URL er feil.
     */
    @Test
    void skalReturnerNullNaarApiSvarerMedNull() {
        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(null);

        VaerData resultat = vaerService.hentVaer("Oslo");
        assertNull(resultat, "Forventet null når API returnerer null");
    }

    /**
     * Tester at VaerData-objektet fylles ut korrekt fra et simulert API-svar.
     */
    @Test
    void skalParseVaerdataKorrekt() {
        Map<String, Object> mockSvar = Map.of(
            "name", "Oslo",
            "sys", Map.of("country", "NO"),
            "main", Map.of("temp", 8.5, "humidity", 72),
            "wind", Map.of("speed", 3.2),
            "weather", List.of(Map.of("description", "lettskyet", "icon", "02d"))
        );

        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(mockSvar);

        VaerData resultat = vaerService.hentVaer("Oslo");

        assertNotNull(resultat);
        assertEquals("Oslo", resultat.getBy());
        assertEquals("NO", resultat.getLand());
        assertEquals(8.5, resultat.getTemperatur());
        assertEquals(72, resultat.getFuktighet());
    }
}