package com.barberiacortes.clientes.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Modelo de la tabla clientes (CU-01 Registrar clientes).
 * Cada atributo corresponde a una columna del modelo de datos del proyecto;
 * Las anotaciones de validación aplican las reglas confirmadas con el cliente.
 */
@Entity 
@Table (name = "clientes")
@JsonPropertyOrder ({ "idCliente", "cedula", "nombre", "apellido", "telefono", "correo" })
public class ClienteModel {

    /** Llave primaria autoincremental: la genera MYSQL.  */
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    /** Cédula de ciudadanía: solo dígitos, sin puntos ni guiones. */
    @NotBlank(message = "La cédela es obligatoria.")
    @Size(max = 15, message = "la cédula admite máximo 15 dígitos.")
    @Pattern(regexp = "^[0-9]+$", message = "La cédula solo ádmite números, sin puntos ni guiones")
    @Column(name = "cedula", nullable = false, unique = true, length = 15)
    private String cedula;

    /** Nombre: Letras (con tildes y ñ), espacios, apostrofo y guion. */
    @NotBlank(message = " El nombre es obligatorio")
    @Size(max = 50, message = "El nombre admite máximo 50 caracteres")
    @Pattern(regexp = "^[\\p{L} '-]+$", message = "El nombre solo admite letras y espacios")
    @Column( name = "nombre", nullable = false, length = 50)
    private String nombre;

    @NotBlank(message = "El apellido es oblogatorio")
    @Size(max = 50, message = "El apellido admite máximo 50 caracteres")
    @Pattern(regexp = "^[\\p{L} '-]+$", message = "El apellido solo admite letras y espacios")
    @Column( name = "apellido", nullable = false, length = 50)
    private String apellido;

    @NotBlank(message = "El teléfono es oblogatorio")
    @Size(max = 50, message = "El teléfono admite máximo 15 digitos")
    @Pattern(regexp = "^[0-9]+$", message = "El teléfono solo admite números")
    @Column( name = "telefono", nullable = false, length = 15)
    private String telefono;

    @NotBlank(message = "El correo es oblogatorio")
    @Size(max = 100, message = "El correo admite máximo 100 caracteres")
    @Email(message = "El correo no tiene un formato válido")
    @Column( name = "correo", nullable = false, unique = true, length = 100)
    private String correo;

    /** Contraseña: minimo 8 caracteres con mayúsculas, minúscula, número y 
     * carácter especial. Máximo 72, que es el límite de BCrypt.
     * WRITE_ONLY: se recibe en el JSON de entrada pero nunca se devuelve.
     */
    @NotBlank(message = "La contraseña es oblogatoria")
    @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9]).+$", message = "La contraseña debe tener mayúscula, minúscula, número y carácter especial")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column( name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    // ---------- Getters y setters (generados con Source Action) ----------

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    
}
