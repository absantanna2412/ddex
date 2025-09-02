package br.org.abramus.ddex.model.rdrn;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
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
/**
 * Representa a disponibilidade comercial de um produto em determinados territórios.
 * Utiliza anotações para serialização XML e JSON.
 */
public class CommercialAvailbility {

    /**
     * Lista de códigos de território com datas associadas.
     */
    @XmlElement(name = "TerritoryCode")
    private List<TerritoryCodeWithDate> territoryCodes;

    /**
     * Indica se o produto está comercialmente disponível.
     */
    @XmlElement(name = "IsCommerciallyAvailable")
    private Boolean isCommerciallyAvailable;
}