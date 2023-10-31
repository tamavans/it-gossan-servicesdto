package es.gossan.services.dto.paymefy;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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
public class PayerDTO {
    private Long id;
    private String NIF;
    private String name;
    private String lastName;
    private Date creationDate;
    private Date deletionDate;
    private Long phone;
    private String email;
    private String zipCode;
    private Date birthDate;
    private String nationality;
    private PayerHistoryDTO history;

    public PayerDTO() {

    }

    @JsonProperty("Id")
    public final Long getId() {
        return id;
    }

    @JsonProperty("Id")
    public final void setId(Long id) {
        this.id = id;
    }

    @JsonProperty("NIF")
    public final String getNIF() {
        return NIF;
    }

    @JsonProperty("NIF")
    public final void setNIF(String NIF) {
        this.NIF = NIF;
    }

    @JsonProperty("Name")
    public final String getName() {
        return name;
    }

    @JsonProperty("Name")
    public final void setName(String name) {
        this.name = name;
    }

    @JsonProperty("LastName")
    public final String getLastName() {
        return lastName;
    }

    @JsonProperty("LastName")
    public final void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @JsonProperty("CreationDate")
    @JsonSerialize(using = StringDateSerializer.class)
    public final Date getCreationDate() {
        return creationDate;
    }

    @JsonProperty("CreationDate")
    @JsonDeserialize(using = StringDateDeserializer.class)
    public final void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    @JsonProperty("DeletionDate")
    @JsonSerialize(using = StringDateSerializer.class)
    public final Date getDeletionDate() {
        return deletionDate;
    }

    @JsonProperty("DeletionDate")
    @JsonDeserialize(using = StringDateDeserializer.class)
    public final void setDeletionDate(Date deletionDate) {
        this.deletionDate = deletionDate;
    }

    @JsonProperty("Phone")
    public final Long getPhone() {
        return phone;
    }

    @JsonProperty("Phone")
    public final void setPhone(Long phone) {
        this.phone = phone;
    }

    @JsonProperty("Email")
    public final String getEmail() {
        return email;
    }

    @JsonProperty("Email")
    public final void setEmail(String email) {
        this.email = email;
    }

    @JsonProperty("ZipCode")
    public final String getZipCode() {
        return zipCode;
    }

    @JsonProperty("ZipCode")
    public final void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    @JsonProperty("BirthDate")
    @JsonSerialize(using = StringDateSerializer.class)
    public final Date getBirthDate() {
        return birthDate;
    }

    @JsonProperty("BirthDate")
    @JsonDeserialize(using = StringDateDeserializer.class)
    public final void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    @JsonProperty("Nationality")
    public final String getNationality() {
        return nationality;
    }

    @JsonProperty("Nationality")
    public final void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @JsonProperty("History")
    public final PayerHistoryDTO getHistory() {
        return history;
    }

    @JsonProperty("History")
    public final void setHistory(PayerHistoryDTO history) {
        this.history = history;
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
