package es.gossan.services.dto.telefonia.movil;

import java.util.Date;

public class ClienteTelfoniaDTO {

    // AN
    private Integer cod;
    // MM: referencia identificativa del cliente
    private String referencia;
    // AN: obligatorio Si ; Tipo de cliente final ***.
    private Integer subscriberType;
    // AN: obligatorio Si ; Consentimiento del cliente final para recibir información ***.
    private Integer marketingConsent;
    // AN: OBL Si Tipo de documentación del titular de la línea ***.
    // MM: activate/individualDetails/identityType
    private Integer documentType;
    // AN: OBL Si ; Número identificativo de la documentación delcliente, por ejemplo: 123456789A.
    // MM: activate/individualDetails/identityValue
    private String fiscalId;
    // AN: OBL No ; Razón social de la empresa cliente (Obligatorio en caso de elegir tipo de cliente empresa).
    // MM: activate/individualDetails/Name
    // MM: activate/individualDetails/companyName
    private String name;
    // AN: OBL Si; Nombre del titular de la línea.
    // MM: activate/contact/contactName
    private String contactName;
    // AN: OBL Si ; Primer apellido del titular de la línea.
    private String contactFamilyName1;
    // AN: OBL No ; Segundo apellido del titular de la línea.
    private String contactFamilyName2;
    // AN: OBL Si ; Fecha de nacimiento del titular de la línea, por ejemplo: 12/10/1980.
    private String birthday;
    // AN: Fecha de inserción del cliente final.
    private String fecha;
    // AN: Fecha de inserción del cliente final.
    private String hora;
    // AN: OBL No ; Tipo de documentación de la persona de contacto ***.
    private String contactDocumentType;
    // AN: OBL No ; Número identificativo de la documentación de la persona de contacto, solo es obligatorio en caso de que el tipo de cliente sea
    // empresa.
    private String contactFiscalId;
    // AN: OBL No; Email del titular de la línea.
    // MM: activate/contact/contactEmail
    private String emailAddress;
    // AN: OBL Si ; Teléfono de contacto del de la línea.
    // MM: activate/contact/contactPhone
    private String contactPhone;
    // MM: activate/contact/contactMobile
    private String contactMobile;
    // MM: activate/contact/contactFax
    private String contactFax;

    // AN: Nacionalidad del cliente final
    // MM: activate/address/country Se regirá por la norma ISO-3166
    private String nationality;
    // MM: activate/address/country
    private String addressCountry;
    // AN: OBL Si ; Comunidad autónoma del titular de la línea.
    private String addressRegion;
    // AN: OBL Si ; Provincia del titular de la línea.
    private String addressProvince;
    // AN: OBL Si ; adressCity Ciudad del titular de la línea.
    // MM: activate/address/locality
    private String addressCity;
    // AN: OBL Si ; Código postal del titular de la línea.
    // MM: activate/address/postcode
    private String addressPostalCode;
    // AN: OBL Si ; Calle del titular de la línea.
    // MM: activate/address/streetName
    private String addressStreet;
    // AN: OBL Si ; Número de puerta del titular de la línea.
    private String addressNumber;
    // AN: OBL Si ; Piso del titular de la línea.
    private String addressPiso;
    // AN: OBL No ; Comunidad autónoma para el envío.
    private String shippingAddressRegion;
    // AN: OBL No ; Provincia para el envío.
    private String shippingAddressProvince;
    // AN: OBL No ; Ciudad para el envío.
    private String shippingAddressCity;
    // AN: OBL No ; Código postal para el envío.
    private String shippingAddressPostalCode;
    // AN: OBL No ; Calle para el envío.
    private String shippingAddressStreet;
    // AN: OBL No ; Número de puerta para el envío.
    private String shippingAddressNumber;
    // AN: OBL No ; Descripción del envío.
    private String shippingAddressDescription;

    // MM: activate/bankDetails/holderName titular de la cuenta
    private String holderName;
    // MM: activate/bankDetails/bankAccountName nombre del banco
    private String bankAccountName;

    // MM: activate/bankDetails/bankCode
    // MM: activate/bankDetails/branchCode
    // MM: activate/bankDetails/checkDigit
    // MM: activate/bankDetails/bankAccountNumber
    // AN: OBL No ; Entidad cuenta bancaria.
    private String iban;

    // MM: activate/services/defaultTariffPlan
    private String defaultPlanTarif;

    // MM: status 000 Activo - 300 Bloqueado - 400 Baja
    private String status;

    // MM: fec alta
    private Date activateDate;

    // AN
    private String documento;
    // AN
    private String nombreDocumento;

    public ClienteTelfoniaDTO() {
    }

    public Integer getCod() {
        return cod;
    }

    public void setCod(Integer cod) {
        this.cod = cod;
    }

    public Integer getSubscriberType() {
        return subscriberType;
    }

    public void setSubscriberType(Integer subscriberType) {
        this.subscriberType = subscriberType;
    }

    public Integer getMarketingConsent() {
        return marketingConsent;
    }

    public void setMarketingConsent(Integer marketingConsent) {
        this.marketingConsent = marketingConsent;
    }

    public Integer getDocumentType() {
        return documentType;
    }

    public void setDocumentType(Integer documentType) {
        this.documentType = documentType;
    }

    public String getFiscalId() {
        return fiscalId;
    }

    public void setFiscalId(String fiscalId) {
        this.fiscalId = fiscalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactFamilyName1() {
        return contactFamilyName1;
    }

    public void setContactFamilyName1(String contactFamilyName1) {
        this.contactFamilyName1 = contactFamilyName1;
    }

    public String getContactFamilyName2() {
        return contactFamilyName2;
    }

    public void setContactFamilyName2(String contactFamilyName2) {
        this.contactFamilyName2 = contactFamilyName2;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getContactDocumentType() {
        return contactDocumentType;
    }

    public void setContactDocumentType(String contactDocumentType) {
        this.contactDocumentType = contactDocumentType;
    }

    public String getContactFiscalId() {
        return contactFiscalId;
    }

    public void setContactFiscalId(String contactFiscalId) {
        this.contactFiscalId = contactFiscalId;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getAddressRegion() {
        return addressRegion;
    }

    public void setAddressRegion(String addressRegion) {
        this.addressRegion = addressRegion;
    }

    public String getAddressProvince() {
        return addressProvince;
    }

    public void setAddressProvince(String addressProvince) {
        this.addressProvince = addressProvince;
    }

    public String getAddressCity() {
        return addressCity;
    }

    public void setAddressCity(String addressCity) {
        this.addressCity = addressCity;
    }

    public String getAddressPostalCode() {
        return addressPostalCode;
    }

    public void setAddressPostalCode(String addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
    }

    public String getAddressStreet() {
        return addressStreet;
    }

    public void setAddressStreet(String addressStreet) {
        this.addressStreet = addressStreet;
    }

    public String getAddressNumber() {
        return addressNumber;
    }

    public void setAddressNumber(String addressNumber) {
        this.addressNumber = addressNumber;
    }

    public String getShippingAddressRegion() {
        return shippingAddressRegion;
    }

    public void setShippingAddressRegion(String shippingAddressRegion) {
        this.shippingAddressRegion = shippingAddressRegion;
    }

    public String getShippingAddressProvince() {
        return shippingAddressProvince;
    }

    public void setShippingAddressProvince(String shippingAddressProvince) {
        this.shippingAddressProvince = shippingAddressProvince;
    }

    public String getShippingAddressCity() {
        return shippingAddressCity;
    }

    public void setShippingAddressCity(String shippingAddressCity) {
        this.shippingAddressCity = shippingAddressCity;
    }

    public String getShippingAddressPostalCode() {
        return shippingAddressPostalCode;
    }

    public void setShippingAddressPostalCode(String shippingAddressPostalCode) {
        this.shippingAddressPostalCode = shippingAddressPostalCode;
    }

    public String getShippingAddressStreet() {
        return shippingAddressStreet;
    }

    public void setShippingAddressStreet(String shippingAddressStreet) {
        this.shippingAddressStreet = shippingAddressStreet;
    }

    public String getShippingAddressNumber() {
        return shippingAddressNumber;
    }

    public void setShippingAddressNumber(String shippingAddressNumber) {
        this.shippingAddressNumber = shippingAddressNumber;
    }

    public String getShippingAddressDescription() {
        return shippingAddressDescription;
    }

    public void setShippingAddressDescription(String shippingAddressDescription) {
        this.shippingAddressDescription = shippingAddressDescription;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getContactMobile() {
        return contactMobile;
    }

    public void setContactMobile(String contactMobile) {
        this.contactMobile = contactMobile;
    }

    public String getContactFax() {
        return contactFax;
    }

    public void setContactFax(String contactFax) {
        this.contactFax = contactFax;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getBankAccountName() {
        return bankAccountName;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public String getDefaultPlanTarif() {
        return defaultPlanTarif;
    }

    public void setDefaultPlanTarif(String defaultPlanTarif) {
        this.defaultPlanTarif = defaultPlanTarif;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getActivateDate() {
        return activateDate;
    }

    public void setActivateDate(Date activateDate) {
        this.activateDate = activateDate;
    }

    public String getAddressCountry() {
        return addressCountry;
    }

    public void setAddressCountry(String addressCountry) {
        this.addressCountry = addressCountry;
    }

    public String getAddressPiso() {
        return addressPiso;
    }

    public void setAddressPiso(String addressPiso) {
        this.addressPiso = addressPiso;
    }

}
