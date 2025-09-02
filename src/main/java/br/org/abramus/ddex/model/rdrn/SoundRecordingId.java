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

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SoundRecordingId {

    /**
     * Indica se o identificador foi substituído.
     */
    @XmlAttribute(name = "IsReplaced")
    private boolean isReplaced;

    /**
     * Código ISRC (International Standard Recording Code) que identifica unicamente a gravação sonora.
     */
    @XmlElement(name = "ISRC", required = true)
    private String ISRC;

    /**
     * Número de catálogo atribuído à gravação sonora.
     */
    @XmlElement(name = "CatalogNumber")
    private CatalogNumber catalogNumber;

    /**
     * Lista de identificadores proprietários associados à gravação sonora.
     */
    @XmlElement(name="ProprietaryId")
    private List<ProprietaryId> proprietaryId;

}
