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
public class SoundRecordingType {

    @XmlAttribute(name ="Namespace")
    private String namespace;

    @XmlAttribute(name ="UserDefinedValue")
    private String userDefinedValue;

    @XmlElement(name="IsArtistRelated")
    private Boolean isArtistRelated;

    @XmlElement(name="SoundRecordingId")
    private List<SoundRecordingId> soundRecordingId; //TODO Confirmar mapeamento

}
