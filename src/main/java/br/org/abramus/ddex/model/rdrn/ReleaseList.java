package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReleaseList {
    
    @XmlElement(name = "Release")
    private List<Release> releases;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Release {
        
        @XmlElement(name = "ReleaseId")
        private Map<String, Object> releaseId;
        
        @XmlElement(name = "ReleaseReference")
        private String releaseReference;
        
        @XmlElement(name = "ReferenceTitle")
        private Map<String, Object> referenceTitle;
        
        @XmlElement(name = "ReleaseResourceReferenceList")
        private Map<String, Object> resourceReferenceList;
        
        @XmlElement(name = "ReleaseDetailsByTerritory")
        private Map<String, Object> detailsByTerritory;
    }
}