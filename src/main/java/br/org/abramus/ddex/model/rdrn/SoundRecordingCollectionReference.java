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
public class SoundRecordingCollectionReference {

    /**
     * O número que indica a ordem da Coleção em um grupo de Coleções dentro de um Medley, 
     * Gravação Sonora ou outra Coleção.
     */
    @XmlElement(name = "SequenceNumber")
    private Integer sequenceNumber;

    /**
     * Uma Referência para uma Coleção (específica para esta Mensagem). 
     * Esta é uma LocalCollectionAnchorReference começando com a letra X. 
     * A Coleção referenciada deve ser do tipo CollectionType Series, Season ou Episode.
     */
    @XmlElement(name = "SoundRecordingCollectionReference")
    private String soundRecordingCollectionReference;

    /**
     * O tempo de início da Criação, medido a partir do início do Recurso a partir do qual 
     * a CueSheet é referenciada (usando o formato ISO 8601 PT[[hhH]mmM]ssS, onde caracteres 
     * minúsculos indicam variáveis, caracteres maiúsculos são parte da string xs, por exemplo, 
     * uma hora, dois minutos e três segundos seria PT1H2M3S). A seção de segundos ss pode incluir 
     * frações (por exemplo, um minuto e 30,5 segundos seria PT1M30.5S).
     */
    @XmlElement(name = "StartTime")
    private String startTime;

    /**
     * A Duração do uso da Criação que é referenciada na CueCreationReference (usando o formato 
     * ISO 8601 PT[[hhH]mmM]ssS, onde caracteres minúsculos indicam variáveis, caracteres maiúsculos 
     * são parte da string xs, por exemplo, uma hora, dois minutos e três segundos seria PT1H2M3S). 
     * A seção de segundos ss pode incluir frações (por exemplo, um minuto e 30,5 segundos seria PT1M30.5S).
     */
    @XmlElement(name = "Duration")
    private String duration;

    /**
     * O tempo final da Criação, medido a partir do início do Recurso a partir do qual a CueSheet 
     * é referenciada (usando o formato ISO 8601 PT[[hhH]mmM]ssS, onde caracteres minúsculos indicam 
     * variáveis, caracteres maiúsculos são parte da string xs, por exemplo, uma hora, dois minutos 
     * e três segundos seria PT1H2M3S). A seção de segundos ss pode incluir frações (por exemplo, 
     * um minuto e 30,5 segundos seria PT1M30.5S).
     */
    @XmlElement(name = "EndTime")
    private String endTime;

    /**
     * Um Tipo de Coleção no contexto de um Vídeo. Isso é representado em um esquema XML como um 
     * Atributo XML.
     */
    @XmlAttribute(name = "ReleaseResourceType")
    private String releaseResourceType;
}