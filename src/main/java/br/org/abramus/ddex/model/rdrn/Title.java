package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Um Composite contendo detalhes de um Título.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Title {

    /**
     * O texto do Título.
     */
    @XmlElement(name = "TitleText", required = true)
    private String titleText;

    /**
     * Um Composite contendo detalhes de um SubTitle do Título.
     */
    @XmlElement(name = "SubTitle")
    private List<SubTitle> subTitle;

    /**
     * O idioma e o script dos elementos do Título conforme definido na IETF RfC 5646.
     */
    @XmlAttribute(name = "LanguageAndScriptCode")
    private String languageAndScriptCode;

    /**
     * O tipo do Título que define sua origem ou a função que desempenha em relação a uma Criação.
     */
    @XmlAttribute(name = "TitleType")
    private String titleType;

    /**
     * O Namespace do TitleType.
     */
    @XmlAttribute(name = "Namespace")
    private String namespace;
}