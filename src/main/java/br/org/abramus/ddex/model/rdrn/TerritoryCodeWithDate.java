package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
/**
 * Representa um código de território com uma data de início opcional.
 * Usado para serialização XML e JSON.
 */
public class TerritoryCodeWithDate {

    /**
     * Código do território.
     */
    @XmlValue
    private String value;

    /**
     * Data de início (formato ISO 8601), opcional.
     */
    @XmlAttribute(name = "StartDate")
    private String startDate;
}