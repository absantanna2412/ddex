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
 * Um Composite contendo detalhes de um DisplayArtistRole.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DisplayArtistRole {

    /**
     * O valor do DisplayArtistRole.
     */
    @XmlValue
    private String value;

    /**
     * O Namespace do DisplayArtistRole.
     */
    @XmlAttribute(name = "Namespace")
    private String namespace;

    /**
     * Um valor definido pelo usuário para o DisplayArtistRole.
     */
    @XmlAttribute(name = "UserDefinedValue")
    private String userDefinedValue;
}