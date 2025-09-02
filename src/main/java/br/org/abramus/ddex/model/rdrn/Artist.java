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

/**
 * Um Composite contendo detalhes de um Artista.
 * Um Artista pode ser descrito por Nome, Identificador e Funções.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Artist {

    /**
     * Um Composite contendo detalhes dos PartyName(s).
     */
    @XmlElement(name = "PartyName")
    private List<PartyName> partyName;

    /**
     * Um Composite contendo detalhes do PartyId para a Parte.
     */
    @XmlElement(name = "PartyId")
    private List<ExtendedPartyId> partyId;

    /**
     * Um Composite contendo detalhes do ContributorRole desempenhado pelo DisplayArtist.
     */
    @XmlElement(name = "DisplayArtistRole", required = true)
    private List<DisplayArtistRole> displayArtistRole;

    /**
     * Nacionalidade do Artista.
     */
    @XmlElement(name = "Nationality")
    private List<String> nationality;

    /**
     * O número que indica a ordem do Artista em um grupo de Artistas.
     */
    @XmlAttribute(name = "SequenceNumber")
    private Integer sequenceNumber;
}