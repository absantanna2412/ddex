package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
@XmlRootElement(name = "DeclarationOfSoundRecordingRightsClaimMessage", namespace = "http://ddex.net/xml/mlc/14")
public class DeclarationOfSoundRecordingRightsClaimMessage {

    String LanguageAndScriptCode;
    String AvsVersionId;
    String xmlnsmlc;
    String xmlnsxsi;

    /**
     * Define o código de idioma e script para os elementos desta mensagem,
     * conforme especificado na RFC 5646 do IETF.
     * Representado como um atributo XML chamado "LanguageAndScriptCode".
     *
     * @param LanguageAndScriptCode Código de idioma e script no formato lang[-script][-region][-variant].
     */
    @XmlAttribute(name = "LanguageAndScriptCode")
    public void setLanguageAndScriptCode(String LanguageAndScriptCode) {
        this.LanguageAndScriptCode = LanguageAndScriptCode;
    }

    /**
     * Define o identificador da versão dos AllowedValueSets usados na mensagem.
     * Representado como um atributo XML chamado "AvsVersionId".
     *
     * @param AvsVersionId Identificador da versão dos AllowedValueSets.
     */
    @XmlAttribute(name = "AvsVersionId")
    public void setAvsVersionId(String AvsVersionId) {
        this.AvsVersionId = AvsVersionId;
    }

    @XmlAttribute(name = "xmlns")
    public void setXmlnsmlc(String xmlnsmlc) {
        this.xmlnsmlc = xmlnsmlc;
    }

    @XmlAttribute(name = "xmlnsxsi")
    public void setXmlnsxsi(String xmlnsxsi) {
        this.xmlnsxsi = xmlnsxsi;
    }

    /**
     * Cabeçalho da mensagem, representado como um elemento XML chamado "MessageHeader".
     */
    @XmlElement(name = "MessageHeader")
    private MessageHeader messageHeader;

    /**
     * Período de notificação da mensagem, representado como um elemento XML chamado "MessageNotificationPeriod".
     */
    @XmlElement(name = "MessageNotificationPeriod")
    private MessageNotificationPeriod messageNotificationPeriod;

    /**
     * Lista de recursos relacionados à declaração de direitos sobre gravações sonoras ou videos.
     * Representado como um elemento XML chamado "ResourceList".
     */
    @XmlElement(name = "ResourceList")
    private ResourceList resourceList;
}
