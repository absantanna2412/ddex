package br.org.abramus.ddex.service.rdrn;

import br.org.abramus.ddex.exception.XmlProcessingException;
import br.org.abramus.ddex.model.rdrn.RdrMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;
import java.util.Base64;

@Service
@Slf4j
@RequiredArgsConstructor
public class RDRNService {

    private final ObjectMapper objectMapper;
    private final XmlMapper xmlMapper;

    /**
     * Decodifica uma string Base64 contendo XML, processa o XML e retorna sua representação JSON.
     *
     * @param base64Xml String em Base64 contendo o XML
     * @return String JSON resultante do processamento do XML
     * @throws IllegalArgumentException se o conteúdo Base64 for inválido
     * @throws XmlProcessingException se ocorrer erro ao processar o XML
     */
    public String processBase64Xml(String base64Xml) {
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(base64Xml);
            String xmlContent = new String(decodedBytes);
            return processXml(xmlContent);
        } catch (IllegalArgumentException e) {
            log.error("Error decoding base64 content", e);
            throw new IllegalArgumentException("Invalid base64 content: " + e.getMessage());
        } catch (Exception e) {
            log.error("Error processing base64 XML", e);
            throw new XmlProcessingException("Error processing XML content", e);
        }
    }

    /**
     * Processa o conteúdo XML fornecido, convertendo-o para JSON.
     *
     * Tenta primeiro desserializar o XML usando JAXB. Se falhar, utiliza o XmlMapper.
     *
     * @param xmlContent Conteúdo XML em formato String
     * @return Representação JSON do objeto desserializado
     * @throws IllegalArgumentException se o conteúdo XML for nulo ou vazio
     * @throws XmlProcessingException se ocorrer erro ao processar ou converter o XML
     */
    public String processXml(String xmlContent) {
        if (xmlContent == null || xmlContent.trim().isEmpty()) {
            throw new IllegalArgumentException("XML content cannot be empty");
        }
        
        try {
            // First try with JAXB
            try {
                JAXBContext jaxbContext = JAXBContext.newInstance(RdrMessage.class);
                Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                RdrMessage rdrMessage = (RdrMessage) unmarshaller.unmarshal(new StringReader(xmlContent));
                return objectMapper.writeValueAsString(rdrMessage);
            } catch (JAXBException e) {
                log.warn("JAXB parsing failed, trying with XmlMapper", e);
                // If JAXB fails, try with XmlMapper
                RdrMessage rdrMessage = xmlMapper.readValue(xmlContent, RdrMessage.class);
                return objectMapper.writeValueAsString(rdrMessage);
            }
        } catch (JsonProcessingException e) {
            log.error("Error converting XML to JSON", e);
            throw new XmlProcessingException("Error converting XML to JSON", e);
        } catch (IOException e) {
            log.error("Error reading XML content", e);
            throw new XmlProcessingException("Error reading XML content", e);
        }
    }
}