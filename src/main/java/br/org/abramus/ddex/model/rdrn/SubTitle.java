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
 * Um Composite contendo detalhes de um SubTitle, incluindo Títulos de Versões usados para diferenciar
 * diferentes versões do mesmo Título, conforme exigido pelos conjuntos de metadados de referência GRid e ISRC.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubTitle {

    /**
     * O texto do SubTitle.
     */
    @XmlValue
    private String value;

    /**
     * O tipo do SubTitle que define sua origem ou a função que desempenha.
     */
    @XmlAttribute(name = "SubTitleType")
    private String subTitleType;
}