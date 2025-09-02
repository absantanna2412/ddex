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
 * Um Composite contendo detalhes de uma Gravação Sonora Amostrada.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SampledSoundRecording {

    /**
     * Um Composite contendo detalhes de um SoundRecordingId.
     */
    @XmlElement(name = "SoundRecordingId")
    private List<SoundRecordingId> soundRecordingId;

    /**
     * Um Composite contendo detalhes de um Título.
     */
    @XmlElement(name = "Title")
    private List<Title> title;

    /**
     * Um Composite contendo o nome a ser utilizado por um DSP ao apresentar detalhes do Artista do Recurso para o Consumidor.
     */
    @XmlElement(name = "DisplayArtistName")
    private List<DisplayArtistNameWithDefault> displayArtistName;

    /**
     * Um Composite contendo detalhes de um DisplayArtist. Um DisplayArtist pode ser descrito por Nome, Identificador e Funções.
     */
    @XmlElement(name = "DisplayArtist")
    private List<Artist> displayArtist;
}