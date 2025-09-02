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
public class MusicalWorkId {

    @XmlAttribute(name = "IsReplaced")
    private boolean isReplaced;

    @XmlElement(name = "ISWC")
    private String ISWC;

    @XmlElement(name = "OpusNumber")
    private String opusNumber;

    @XmlElement(name = "ComposerCatalogNumber")
    private String composerCatalogNumber;

    @XmlElement(name="ProprietaryId")
    private List<ProprietaryId> proprietaryId;

}
