package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SoundRecordingId {

    @XmlAttribute(name = "IsReplaced")
    private boolean isReplaced;

    @XmlElement(name = "ISRC")
    private String ISRC;

    @XmlElement(name = "CatalogNumber")
    private CatalogNumber catalogNumber; //TODO Confirmar mapeamento

    @XmlElement(name="ProprietaryId")
    private ProprietaryId proprietaryId;  //TODO Confirmar mapeamento

}
