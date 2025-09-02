package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A Composite containing details of a TerritoryCode.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CurrentTerritoryCode {

    /**
     * The territory code value.
     */
    @XmlValue
    private String value;

    /**
     * A standard used for the TerritoryCode.
     * If this Attribute is not provided, it is assumed that the code is a TerritoryCode
     * in accordance with ISO 3166-1 or 3166-2 standard (or Worldwide).
     */
    @XmlAttribute(name = "IdentifierType")
    private String identifierType;
}