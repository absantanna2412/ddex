package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Um Composite contendo detalhes de um PartyId.
 * Este Composite é chamado ExtendedPartyId para diferenciá-lo do Composite básico PartyId.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExtendedPartyId {

    /**
     * Um Identificador Padrão Internacional de Nome, o Identificador Padrão ISO 27729 para nomes.
     */
    @XmlElement(name = "ISNI")
    private String isni;

    /**
     * Um Identificador de Parte conforme o padrão DdexPartyId DDEX-DPID.
     */
    @XmlElement(name = "DPID")
    private String dpid;

    /**
     * Um Identificador de Parte Interessada, padrão CISAC.
     */
    @XmlElement(name = "IpiNameNumber")
    private String ipiNameNumber;

    /**
     * Um Número Internacional de Intérprete, identificador IPDA.
     */
    @XmlElement(name = "IPN")
    private String ipn;

    /**
     * Um Identificador de Sociedade CISAC, padrão CISAC para sociedades de direitos musicais.
     */
    @XmlElement(name = "CisacSocietyId")
    private String cisacSocietyId;

    /**
     * Um Composite contendo detalhes de um ProprietaryIdentifier da Parte.
     */
    @XmlElement(name = "ProprietaryId")
    private List<ProprietaryId> proprietaryId;
}