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

    @XmlAttribute(name = "Namespace")
    private String namespace;

    @XmlAttribute(name = "UserDefinedValue")
    private String userDefinedValue;

    @XmlElement(name = "IsArtistRelated")
    private Boolean isArtistRelated;

    @XmlElement(name = "SoundRecordingId", required = true)
    private List<SoundRecordingId> soundRecordingId;

    @XmlElement(name = "AssociatedSoundRecordingId")
    private List<SoundRecordingId> associatedSoundRecordingId;

    @XmlElement(name = "MusicalWorkId")
    private List<MusicalWorkId> musicalWorkId;

    @XmlElement(name = "ResourceReference")
    private String resourceReference;

    @XmlElement(name = "ReferenceTitle")
    private ReferenceTitle referenceTitle;

    @XmlElement(name = "VersionType")
    private VersionType versionType;

    @XmlElement(name = "OriginalPurpose")
    private OriginalPurpose originalPurpose;

    @XmlElement(name = "InstrumentationDescription")
    private InstrumentationDescription instrumentationDescription;

    @XmlElement(name = "Keywords")
    private Keywords keywords;

    @XmlElement(name = "Synopsis")
    private Synopsis synopsis;

    @XmlElement(name = "IsMedley")
    private Boolean isMedley;

    @XmlElement(name = "IsPotpourri")
    private Boolean isPotpourri;

    @XmlElement(name = "IsInstrumental")
    private Boolean isInstrumental;

    @XmlElement(name = "IsBackground")
    private Boolean isBackground;

    @XmlElement(name = "IsHiddenResource")
    private Boolean isHiddenResource;

    @XmlElement(name = "IsBonusResource")
    private Boolean isBonusResource;

    @XmlElement(name = "IsComputerGenerated")
    private Boolean isComputerGenerated;

    @XmlElement(name = "NoSilenceBefore")
    private Boolean noSilenceBefore;

    @XmlElement(name = "NoSilenceAfter")
    private Boolean noSilenceAfter;

    @XmlElement(name = "ContainsSamples")
    private Boolean containsSamples;

}
