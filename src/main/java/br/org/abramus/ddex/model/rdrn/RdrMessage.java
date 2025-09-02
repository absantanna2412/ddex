package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonRootName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Root class for DDEX RDR-N message
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "NewReleaseMessage")
@XmlAccessorType(XmlAccessType.FIELD)
@JsonRootName("NewReleaseMessage")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RdrMessage {
    
    @XmlElement(name = "MessageHeader")
    private MessageHeader messageHeader;
    
    @XmlElement(name = "ResourceList")
    private ResourceList resourceList;
    
    @XmlElement(name = "ReleaseList")
    private ReleaseList releaseList;
    
    @XmlElement(name = "DealList")
    private DealList dealList;
}