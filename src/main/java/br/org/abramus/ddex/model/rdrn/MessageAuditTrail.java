package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageAuditTrail {

    @XmlElement(name = "MessageAuditTrailEvent")
    public MessageAuditTrailEvent messageAuditTrailEvent;

    /**A Type of Message according to its operational status.
     * LiveMessage - A Message containing data which is expected to be used for commercial purposes.
     * TestMessage - A Message containing data which is expected to be used for testing purposes.
     * */
    @XmlElement(name = "MessageAuditTrailEvent")
    public String MessageControlType;
}
