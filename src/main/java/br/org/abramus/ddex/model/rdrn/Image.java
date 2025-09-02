package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Image {
    
    @XmlElement(name = "ResourceReference")
    private String resourceReference;
    
    @XmlElement(name = "ReferenceTitle")
    private Map<String, Object> referenceTitle;
    
    @XmlElement(name = "ImageDetailsByTerritory")
    private Map<String, Object> detailsByTerritory;
    
    @XmlElement(name = "ResourceId")
    private Map<String, Object> resourceIds;
    
    @XmlElement(name = "TechnicalImageDetails")
    private Map<String, Object> technicalDetails;
}