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
public class MessageNotificationPeriod {

    /**
     * Data de início do período de notificação.
     * Representada no formato ISO 8601: YYYY[-MM[-DD]].
     */
    @XmlElement(name = "StartDate")
    private String startDate;

    /**
     * Data de término do período de notificação.
     * Representada no formato ISO 8601: YYYY[-MM[-DD]].
     */
    @XmlElement(name = "EndDate")
    private String endDate;

}
