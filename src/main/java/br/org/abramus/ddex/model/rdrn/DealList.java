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
public class DealList {
    
    @XmlElement(name = "ReleaseDeal")
    private List<ReleaseDeal> releaseDeals;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ReleaseDeal {
        
        @XmlElement(name = "DealReleaseReference")
        private String dealReleaseReference;
        
        @XmlElement(name = "Deal")
        private Deal deal;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @XmlAccessorType(XmlAccessType.FIELD)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Deal {
        
        @XmlElement(name = "DealTerms")
        private Map<String, Object> dealTerms;
        
        @XmlElement(name = "DealReference")
        private String dealReference;
        
        @XmlElement(name = "DealPartnerReference")
        private String dealPartnerReference;
    }
}