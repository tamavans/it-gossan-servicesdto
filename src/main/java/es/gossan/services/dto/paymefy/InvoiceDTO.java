package es.gossan.services.dto.paymefy;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class InvoiceDTO {
    private Long id;
    private String number;
    private Double amount;
    private String currency;
    private Date dueDate;
    private String language;
    private List<InvoiceConceptDTO> concepts;
    private String sepaCode;
    private String fileUrl;
    private Long issueId;
    private Date returnDate;

    public InvoiceDTO() {

    }

    @JsonProperty("Id")
    public final Long getId() {
        return id;
    }

    @JsonProperty("Id")
    public final void setId(Long id) {
        this.id = id;
    }

    @JsonProperty("Number")
    public final String getNumber() {
        return number;
    }

    @JsonProperty("Number")
    public final void setNumber(String number) {
        this.number = number;
    }

    @JsonProperty("Amount")
    public final Double getAmount() {
        return amount;
    }

    @JsonProperty("Amount")
    public final void setAmount(Double amount) {
        this.amount = amount;
    }

    @JsonProperty("Currency")
    public final String getCurrency() {
        return currency;
    }

    @JsonProperty("Currency")
    public final void setCurrency(String currency) {
        this.currency = currency;
    }

    @JsonProperty("DueDate")
    @JsonSerialize(using = StringDateSerializer.class)
    public final Date getDueDate() {
        return dueDate;
    }

    @JsonProperty("DueDate")
    @JsonDeserialize(using = StringDateDeserializer.class)
    public final void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    @JsonProperty("Language")
    public final String getLanguage() {
        return language;
    }

    @JsonProperty("Language")
    public final void setLanguage(String language) {
        this.language = language;
    }

    @JsonProperty("Concepts")
    public final List<InvoiceConceptDTO> getConcepts() {
        return concepts;
    }

    @JsonProperty("Concepts")
    public final void setConcepts(List<InvoiceConceptDTO> concepts) {
        this.concepts = concepts;
    }

    @JsonProperty("SepaCode")
    public final String getSepaCode() {
        return sepaCode;
    }

    @JsonProperty("SepaCode")
    public final void setSepaCode(String sepaCode) {
        this.sepaCode = sepaCode;
    }

    @JsonProperty("FileUrl")
    public final String getFileUrl() {
        return fileUrl;
    }

    @JsonProperty("FileUrl")
    public final void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    @JsonProperty("IssueId")
    public Long getIssueId() {
        return issueId;
    }

    @JsonProperty("IssueId")
    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }

    @JsonProperty("ReturnDate")
    @JsonSerialize(using = StringDateSerializer.class)
    public Date getReturnDate() {
        return returnDate;
    }

    @JsonProperty("ReturnDate")
    @JsonDeserialize(using = StringDateDeserializer.class)
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public static class StringDateSerializer extends JsonSerializer<Date> {

        public StringDateSerializer() {
        }

        @Override
        public void serialize(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider)
                throws IOException, JsonProcessingException {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            jsonGenerator.writeString(sdf.format(date));
        }
    }

    public static class StringDateDeserializer extends JsonDeserializer<Date> {

        public StringDateDeserializer() {
        }

        @Override
        public Date deserialize(JsonParser parser, DeserializationContext context) throws IOException, JsonProcessingException {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            try {
                return sdf.parse(parser.getText());
            } catch (ParseException e) {
                return null;
            }
        }
    }
}
