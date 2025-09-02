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
 * Um Composite contendo detalhes de um DisplayArtistName.
 * Este Composite é chamado DisplayArtistNameWithDefault para diferenciá-lo do Composite básico DisplayArtistName.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DisplayArtistNameWithDefault {

    /**
     * O nome do artista para exibição.
     */
    @XmlValue
    private String value;

    /**
     * O idioma e o script do nome conforme definido na IETF RfC 5646.
     */
    @XmlAttribute(name = "LanguageAndScriptCode")
    private String languageAndScriptCode;

    /**
     * O território ao qual o nome se aplica.
     */
    @XmlAttribute(name = "ApplicableTerritoryCode")
    private String applicableTerritoryCode;

    /**
     * Flag que indica se este Composite fornece valores padrão (=true).
     */
    @XmlAttribute(name = "IsDefault")
    private Boolean isDefault;
}