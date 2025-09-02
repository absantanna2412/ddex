package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * A Composite containing details of contact Identifiers of a Party.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactId {

    /**
     * An EmailAddress of the Party.
     */
    @XmlElement(name = "EmailAddress")
    private List<String> emailAddress;

    /**
     * A PhoneNumber of the Party.
     */
    @XmlElement(name = "PhoneNumber")
    private List<String> phoneNumber;

    /**
     * A FaxNumber of the Party.
     */
    @XmlElement(name = "FaxNumber")
    private List<String> faxNumber;
}