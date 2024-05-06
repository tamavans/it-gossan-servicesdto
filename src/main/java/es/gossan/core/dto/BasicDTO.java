/**
 * 
 */
package es.gossan.core.dto;

import java.io.Serializable;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * @author jmsanchezmartagon
 * 
 */
@XmlRootElement
public class BasicDTO implements Serializable, Comparable<BasicDTO> {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -5042983900271906900L;
    /**
     * identificador del dto.
     */
    private Long id;
    /**
     * nombre.
     */
    private String name;
    /**
     * descripcion.
     */
    private String description;
    /**
     * Permite almacenar información temporal necesaria para el usuario a la hora de realizar ciertas operaciones
     */
    private transient Object userData;

    /**
     * identifiicador de existencia único, sólo en memoria.
     */
    private Long dtoID;

    public BasicDTO() {
        dtoID = null;
    }

    public BasicDTO(Long id, String name) {
        this();
        this.id = id;
        this.name = name;
    }

    /**
     * @return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     *            the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description
     *            the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Dos objetos son iguales si tienen el mismo id.
     */
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if ((obj == null) || (obj.getClass() != this.getClass()))
            return false;
        BasicDTO basic = (BasicDTO) obj;
        if (this.id != null) {
            return this.id.equals(basic.getId());
        } else {
            if (basic.id != null) {
                return false;
                // uno no es nulo y el otro sí
                /*
                 * return (name == basic.name || (name != null && this.name.equalsIgnoreCase(basic.name))) && (description == basic.description ||
                 * (description != null && this.description.equalsIgnoreCase(basic.description)));
                 */
            } else {
                // los dos son nulos
                return this.getDtoID().equals(basic.getDtoID());
            }
        }
    }

    /**
     * @return the dtoID
     */
    @JsonIgnore
    public Long getDtoID() {
        if (dtoID == null) {
            dtoID = Math.abs(UUID.randomUUID().getMostSignificantBits());
        }
        return dtoID;
    }

    /**
     * El hashcode depende del id del dto, si no existe se cacula con el resto de campos
     */
    public int hashCode() {
        int hash = 7;
        if (this.getId() != null) {
            hash = 31 * hash + this.id.intValue();
        } else {
            if (this.getDtoID() != null) {
                hash = 31 * hash + this.getDtoID().intValue();
            } else {
                hash = 31 * hash + (null == this.name ? 0 : this.name.hashCode());
                hash = 31 * hash + (null == this.description ? 0 : this.description.hashCode());
            }
        }

        return hash;
    }

    // @Override
    public int compareTo(BasicDTO o) {
        return (id != null) ? this.getId().compareTo(o.id) : -1;
    }

    /**
     * @param dtoID
     *            the dtoID to set
     */
    public void setDtoID(Long dtoID) {
        this.dtoID = dtoID;
    }

    public Object getUserData() {
        return userData;
    }

    public void setUserData(Object userData) {
        this.userData = userData;
    }
}
