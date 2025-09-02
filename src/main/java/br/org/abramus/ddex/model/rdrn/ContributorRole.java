package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A Composite containing details of a ContributorRole.
 * Note: this can be used in a DdexMessage in relation to any Work, Performance or Fixation
 * any of which may form the whole or part of the Resource itself.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContributorRole {

    /**
     * The contributor role value.
     */
    @XmlValue
    private String value;

    /**
     * The Namespace of the ContributorRole.
     */
    @XmlAttribute(name = "Namespace")
    private String namespace;

    /**
     * A UserDefined value of the ContributorRole.
     */
    @XmlAttribute(name = "UserDefinedValue")
    private String userDefinedValue;
}