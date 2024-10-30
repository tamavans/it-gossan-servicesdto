/**
 * 
 */
package es.gossan.core.dto;

import java.io.Serializable;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class BasicDTO implements Serializable, Comparable<BasicDTO> {

    private static final long serialVersionUID = -5042983900271906900L;

    private Long id;
    private String name;
    private String description;

    /**
     * Permite almacenar información temporal necesaria para el usuario a la hora de realizar ciertas operaciones
     */
    private transient Object userData;

    /**
     * Identifiicador de existencia único, sólo en memoria.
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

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
                // uno no es nulo y el otro sí
                return false;
            } else {
                // los dos son nulos
                return this.getDtoID().equals(basic.getDtoID());
            }
        }
    }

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

    public int compareTo(BasicDTO o) {
        return (id != null) ? this.getId().compareTo(o.id) : -1;
    }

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
