package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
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
public class SoundRecordingCollectionReferenceList {

    /**
     * O número de Coleções referenciadas (tipicamente Capítulos).
     */
    @XmlElement(name = "NumberOfCollections")
    private Integer numberOfCollections;

    /**
     * Um Composto contendo uma SoundRecordingCollectionReference para uma Coleção 
     * (específica para esta Mensagem).
     */
    @XmlElement(name = "SoundRecordingCollectionReference")
    private List<SoundRecordingCollectionReference> soundRecordingCollectionReferences;
}