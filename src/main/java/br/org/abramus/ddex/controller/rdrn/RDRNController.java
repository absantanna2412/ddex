package br.org.abramus.ddex.controller.rdrn;

import br.org.abramus.ddex.service.rdrn.RDRNService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/rdrn")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "DDEX RDR-N", description = "Endpoints for processing DDEX RDR-N (Release Delivery Notification) XML files")
public class RDRNController {

    private final RDRNService ddexService;

    @PostMapping(value = "/process-base64", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Process DDEX RDR-N XML from base64 encoded string",
            description = "Converts a base64 encoded DDEX RDR-N XML to JSON")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "XML successfully converted to JSON",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Invalid base64 content or XML format",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    public ResponseEntity<String> processBase64Xml(@RequestBody String base64Xml) {
        log.info("Received request to process base64 encoded XML");
        String jsonResult = ddexService.processBase64Xml(base64Xml);
        return ResponseEntity.ok(jsonResult);
    }

    @PostMapping(value = "/process-xml", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Process DDEX RDR-N XML",
            description = "Converts a DDEX RDR-N XML to JSON")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "XML successfully converted to JSON",
                    content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Invalid XML format or content",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    public ResponseEntity<String> processXml(@RequestBody String xmlContent) {
        log.info("Received request to process XML");
        String jsonResult = ddexService.processXml(xmlContent);
        return ResponseEntity.ok(jsonResult);
    }
}