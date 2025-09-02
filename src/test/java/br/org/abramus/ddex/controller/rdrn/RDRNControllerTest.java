package br.org.abramus.ddex.controller.rdrn;

import br.org.abramus.ddex.exception.XmlProcessingException;
import br.org.abramus.ddex.service.rdrn.RDRNService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Base64;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RDRNControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RDRNService ddexService;
    
    @InjectMocks
    private RDRNController ddexController;

    private String sampleXml;
    private String sampleBase64Xml;
    private String expectedJson;

    @BeforeEach
    void setUp() {
        // Initialize MockMvc
        mockMvc = MockMvcBuilders.standaloneSetup(ddexController)
                .setControllerAdvice(new br.org.abramus.ddex.exception.DdexExceptionHandler())
                .build();
                
        // Prepare test data
        sampleXml = "<NewReleaseMessage>" +
                "<MessageHeader>" +
                "<MessageId>MSG001</MessageId>" +
                "</MessageHeader>" +
                "</NewReleaseMessage>";
        
        sampleBase64Xml = Base64.getEncoder().encodeToString(sampleXml.getBytes());
        expectedJson = "{\"NewReleaseMessage\":{\"MessageHeader\":{\"MessageId\":\"MSG001\"}}}";
    }

    @Test
    void processBase64Xml_ValidBase64_ReturnsJson() throws Exception {
        // Arrange
        when(ddexService.processBase64Xml(anyString())).thenReturn(expectedJson);

        // Act & Assert
        mockMvc.perform(post("/api/ddex/process-base64")
                .contentType(MediaType.TEXT_PLAIN)
                .content(sampleBase64Xml))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }

    @Test
    void processBase64Xml_InvalidBase64_ReturnsBadRequest() throws Exception {
        // Arrange
        when(ddexService.processBase64Xml(anyString()))
                .thenThrow(new IllegalArgumentException("Invalid base64 content"));

        // Act & Assert
        mockMvc.perform(post("/api/ddex/process-base64")
                .contentType(MediaType.TEXT_PLAIN)
                .content("invalid-base64"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void processXml_ValidXml_ReturnsJson() throws Exception {
        // Arrange
        when(ddexService.processXml(anyString())).thenReturn(expectedJson);

        // Act & Assert
        mockMvc.perform(post("/api/ddex/process-xml")
                .contentType(MediaType.APPLICATION_XML)
                .content(sampleXml))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }

    @Test
    void processXml_InvalidXml_ReturnsBadRequest() throws Exception {
        // Arrange
        when(ddexService.processXml(anyString()))
                .thenThrow(new XmlProcessingException("Invalid XML content"));

        // Act & Assert
        mockMvc.perform(post("/api/ddex/process-xml")
                .contentType(MediaType.APPLICATION_XML)
                .content("<invalid>xml</invalid>"))
                .andExpect(status().isBadRequest());
    }
}