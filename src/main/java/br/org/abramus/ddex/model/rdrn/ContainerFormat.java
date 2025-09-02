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
 * A Composite containing details of a ContainerFormat.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerFormat {

    /**
     * The container format value.
     */
    @XmlValue
    private String value;

    /**
     * The Namespace of the ContainerFormat.
     */
    @XmlAttribute(name = "Namespace")
    private String namespace;

    /**
     * A UserDefined value of the ContainerFormat.
     */
    @XmlAttribute(name = "UserDefinedValue")
    private String userDefinedValue;
}