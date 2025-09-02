package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PartyName {

    @XmlElement(name = "FullName")
    private String fullName;

    @XmlElement(name = "FullNameIndexed")
    private String fullNameIndexed;

    @XmlElement(name = "NamesBeforeKeyName")
    private String namesBeforeKeyName;

    @XmlElement(name = "KeyName")
    private String keyName;

    @XmlElement(name = "NamesAfterKeyName")
    private String namesAfterKeyName;

    @XmlElement(name = "AbbreviatedName")
    private String abbreviatedName;

}
