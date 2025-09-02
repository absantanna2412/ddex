package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa o cabeçalho de uma mensagem RDRN, contendo informações de identificação,
 * remetente, destinatário, trilha de auditoria e metadados de controle.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageHeader {

    /**
     * Identificador do thread da mensagem.
     */
    @XmlElement(name = "MessageThreadId")
    private String messageThreadId;

    /**
     * Identificador único da mensagem.
     */
    @XmlElement(name = "MessageId")
    private String messageId;

    /**
     * Nome do arquivo da mensagem.
     */
    @XmlElement(name = "MessageFileName")
    private String messageFileName;

    /**
     * Parte que enviou a mensagem.
     */
    @XmlElement(name = "MessageSender")
    private Party messageSender;

    /**
     * Parte que enviou a mensagem em nome de outra parte.
     */
    @XmlElement(name = "SentOnBehalfOf")
    private Party sentOnBehalfOf;

    /**
     * Parte que receberá a mensagem.
     */
    @XmlElement(name = "MessageRecipient")
    private Party messageRecipient;

    /**
     * Data e hora em que a mensagem foi criada.
     * Formato esperado: ISO 8601.
     */
    @XmlElement(name = "MessageCreatedDateTime")
    private String messageCreatedDateTime;

    /**
     * Trilhas de auditoria da mensagem, contendo informações sobre o histórico de processamento.
     */
    @XmlElement(name = "MessageAuditTrail")
    private MessageAuditTrail messageAuditTrail;

    /**
     * Tipo de controle da mensagem, utilizado para identificar ações específicas de processamento.
     */
    @XmlElement(name = "MessageControlType")
    private String messageControlType;

}