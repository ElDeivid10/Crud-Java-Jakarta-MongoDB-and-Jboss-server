package com.example.crud;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import jakarta.json.bind.annotation.JsonbTransient;
import java.util.Date;
import java.util.List;

public class VersionSoftware {

    @BsonId
    private ObjectId id;

    @BsonProperty("nombre_paquete")
    private String nombrePaquete;

    @BsonProperty("version")
    private String version;

    @BsonProperty("dependencias")
    private List<String> dependencias;

    @BsonProperty("checksum")
    private String checksum;

    @BsonProperty("fecha_lanzamiento")
    private Date fechaLanzamiento;

    @BsonProperty("notas_cambios")
    private String notasCambios;

    public VersionSoftware() {
    }

    @JsonbTransient
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getStringId(){
        return id != null ? id.toHexString() : null;
    }

    public String getNombrePaquete() {
        return nombrePaquete;
    }

    public void setNombrePaquete(String nombrePaquete) {
        this.nombrePaquete = nombrePaquete;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public List<String> getDependencias() {
        return dependencias;
    }

    public void setDependencias(List<String> dependencias) {
        this.dependencias = dependencias;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public Date getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(Date fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getNotasCambios() {
        return notasCambios;
    }

    public void setNotasCambios(String notasCambios) {
        this.notasCambios = notasCambios;
    }
}
