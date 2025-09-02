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
 * A Composite containing details of a CourtesyLine.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CourtesyLine {

    /**
     * The courtesy line text.
     */
    @XmlValue
    private String value;

    /**
     * The Language and script of the CourtesyLine as defined in IETF RfC 5646.
     * The default is the same as indicated for the containing composite.
     * Language and Script are provided as lang[-script][-region][-variant].
     */
    @XmlAttribute(name = "LanguageAndScriptCode")
    private String languageAndScriptCode;
}