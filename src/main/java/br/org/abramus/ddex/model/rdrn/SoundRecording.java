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
public class SoundRecording {

    /**
     * Indica se o registro foi atualizado.
     */
    @XmlAttribute(name = "IsUpdated")
    private Boolean isUpdated;

    /**
     * Código de idioma e script utilizado.
     */
    @XmlAttribute(name ="LanguageAndScriptCode")
    private String languageAndScriptCode;

    /**
     * Data da última atualização do registro.
     */
    @XmlAttribute(name = "RecordLastUpdatedDate")
    private String recordLastUpdatedDate;

    /**
     * Código do gestor do repertório.
     */
    @XmlAttribute(name = "RepertoireManagerCode")
    private String repertoireManagerCode;

    /**
     * Indica se os metadados estão sob revisão.
     */
    @XmlAttribute(name="MetadataIsUnderReview")
    private Boolean metadataIsUnderReview;

    /**
     * Indica se o acesso aos metadados está restrito.
     */
    @XmlAttribute(name="MetadataIsAccessRestricted")
    private Boolean metadataIsAccessRestricted;

    /**
     * Tipo de gravação sonora.
     */
    @XmlElement(name = "SoundRecordingType")
    private SoundRecordingType soundRecordingType;
    
    /**
     * Detalhes dos territórios em que a gravação sonora está disponível para venda e/ou distribuição ao público em geral.
     */
    @XmlElement(name = "CommercialAvailbility")
    private CommercialAvailbility commercialAvailbility;

    /**
     * Lista de gravações sonoras que foram sampleadas nesta gravação.
     */
    @XmlElement(name = "SampledSoundRecording")
    private List<SampledSoundRecording> sampledSoundRecording;

    /**
     * Código do idioma da performance.
     */
    @XmlAttribute(name = "LanguageOfPerformance")
    private String languageOfPerformance;

    /**
     * Duração da gravação sonora (usando o formato ISO 8601 PT[[hhH]mmM]ssS).
     */
    @XmlAttribute(name = "Duration")
    private String duration;
    
    /**
     * Um Composto contendo detalhes de uma ou mais Coleções. A Coleção referenciada deve ser do tipo 
     * CollectionType AudioChapter. (Nota: este Composto não é necessário para comunicação com Empresas 
     * de Licenciamento de Música, mas está incluído nesta Mensagem para manter a compatibilidade com o 
     * Padrão de Conjunto de Mensagens de Notificação de Lançamento.)
     */
    @XmlElement(name = "SoundRecordingCollectionReferenceList")
    private SoundRecordingCollectionReferenceList soundRecordingCollectionReferenceList;
    
    /**
     * Identificadores da gravação sonora, como ISRC, número de catálogo e identificadores proprietários.
     */
    @XmlElement(name = "SoundRecordingId")
    private List<SoundRecordingId> soundRecordingId;

}