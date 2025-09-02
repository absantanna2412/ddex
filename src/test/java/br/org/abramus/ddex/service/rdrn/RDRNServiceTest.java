package br.org.abramus.ddex.service.rdrn;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RDRNServiceTest {

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private XmlMapper xmlMapper;

    @InjectMocks
    private RDRNService ddexService;

    private String sampleXml;
    private String sampleBase64Xml;
    private String expectedJson;

    @BeforeEach
    void setUp() {
        sampleXml = "<NewReleaseMessage>" +
                "<MessageHeader>" +
                "<MessageId>MSG001</MessageId>" +
                "<MessageSender><PartyId>SENDER001</PartyId></MessageSender>" +
                "</MessageHeader>" +
                "</NewReleaseMessage>";
        
        sampleBase64Xml = Base64.getEncoder().encodeToString(sampleXml.getBytes());
        expectedJson = "{\"NewReleaseMessage\":{\"MessageHeader\":{\"MessageId\":\"MSG001\"}}}";
    }

    @Test
    void processXml_ValidXml_ReturnsJson() throws Exception {
        // Arrange
        when(objectMapper.writeValueAsString(any())).thenReturn(expectedJson);

        // Act
        String result = ddexService.processXml(sampleXml);

        // Assert
        assertNotNull(result);
        assertEquals(expectedJson, result);
    }

    @Test
    void processXml_EmptyXml_ThrowsException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> ddexService.processXml(""));
        assertThrows(IllegalArgumentException.class, () -> ddexService.processXml(null));
    }

    @Test
    void processBase64Xml_ValidBase64_ReturnsJson() throws Exception {
        // Arrange
        when(objectMapper.writeValueAsString(any())).thenReturn(expectedJson);

        // Act
        String result = ddexService.processBase64Xml(sampleBase64Xml);

        // Assert
        assertNotNull(result);
        assertEquals(expectedJson, result);
    }

    @Test
    void processBase64Xml_InvalidBase64_ThrowsException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> ddexService.processBase64Xml("invalid-base64"));
    }
}