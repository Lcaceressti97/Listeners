/*
 * 
 * 
 * @Tigo Honduras (R) 2019
 */
package hn.com.tigo.util.application.exception;

import java.text.MessageFormat;

import javax.persistence.EntityNotFoundException;
import javax.persistence.PersistenceException;

/**
 * Encapsula la excepciones de una Tigo App.
 */
public class AppException extends Exception {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 4427081726345759617L;

    /**
     * Detalle de la excepción
     */
    private String detail;

    /**
     * Argumentos o parámetros para usar en mensajes interpolados
     */
    private Object[] vargs;

    /**
     * Instantiates a new app exception.
     *
     * @param type the type
     */
    public AppException(Type type) {
        super(type.getMessage());
        this.detail = type.getMessage();
    }

    /**
     * Instantiates a new app exception.
     *
     * @param type   the type
     * @param detail the detail
     * @param vargs  the vargs
     */
    public AppException(Type type, String detail, Object... vargs) {
        super(type.getMessage());
        this.detail = MessageFormat.format(detail, vargs);
        this.vargs = vargs;
    }

    /**
     * Instantiates a new app exception.
     *
     * @param type   the type
     * @param detail the detail
     * @param cause  the cause
     * @param vargs  the vargs
     */
    public AppException(Type type, String detail, Throwable cause, Object... vargs) {
        super(type.getMessage(), cause);
        this.detail = MessageFormat.format(detail, vargs);
        this.vargs = vargs;
    }

    /**
     * Instantiates a new app exception.
     *
     * @param type  the type
     * @param cause the cause
     */
    public AppException(Type type, Throwable cause) {
        super(type.getMessage(), cause);
        this.detail = cause.getMessage();
    }

    /**
     * Detalle del error
     *
     * @return the detail
     */
    public String getDetail() {
        return detail;
    }

    /**
     * Parámetros del detalle
     *
     * @return parámetros
     */
    public Object[] getVargs() {
        return vargs;
    }

    /**
     * Clasificación general de tipos de errores, para facilitar a los desarrolladores clasificar los errores y a la vez
     * estándarizarlos. Cada {@link Type} tiene su mensaje asociado que se encuentra internacionalizado en archivo de
     * messages, los mensajes se puede sobreescribir agregando en un archivo messages.properties en la raíz del jar y
     * con los siguientes keys: <br/>
     * <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.BUSINESS_ERROR=Error de validación <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.CONNECTION_ERROR=Error de conexión <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.BAD_REQUEST=Parámetros inválidos <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.NOT_FOUND=No encontrado <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.PERSISTENCE_ERROR=Error de persistencia <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.UNAUTHORIZED=No autorizado <br/>
     * hn.com.tigo.api.upsell.commons.exception.AppException.UNKNOW_ERROR=Error desconocido
     */
    public enum Type {

        /**
         * Errores no esperados o no manejados que no se pueden anticipar durante la implementación, por ejmplo
         * {@link NullPointerException} o {@link ArrayIndexOutOfBoundsException}
         */
        UNKNOW_ERROR(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.UNKNOW_ERROR")), // $NON-NLS-1$
        /**
         * Indica errores de conexión, por ejemplo cuando el servicio no está disponible, o timeout
         */
        CONNECTION_ERROR(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.CONNECTION_ERROR")), // $NON-NLS-1$
        /**
         * Errores de persistencia a bases de datos, por ejemplo los heredados de {@link PersistenceException}, como por
         * ejemplo el {@link EntityNotFoundException}
         */
        PERSISTENCE_ERROR(
                Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.PERSISTENCE_ERROR")), // $NON-NLS-1$
        /**
         * Es de tipo validación, cuando se tiene una validación de la existencia de un recurso, por ejemplo al buscar
         * un registro en base de datos y este no está disponible, en vez de usar {@link Type#PERSISTENCE_ERROR}.
         */
        NOT_FOUND(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.NOT_FOUND")), // $NON-NLS-1$
        /**
         * Es de tipo validación, cuándo uno de los parámetros de entrada no cumple con la validaciones, por ejemplo
         * valores mínimos o máximos, expresiones regulares, campos obligatorios
         */
        BAD_REQUEST(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.BAD_REQUEST")), // $NON-NLS-1$
        /**
         * Errores de credenciales, de accesos a recursos, falta de permisos, etc, puede ser a servicios o recursos
         * persistentes
         */
        UNAUTHORIZED(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.UNAUTHORIZED")),
        /**
         * Validaciones de negocio, depende de las reglas de negocio.
         */
        BUSINESS_ERROR(Messages.getString("hn.com.tigo.api.upsell.commons.exception.AppException.BUSINESS_ERROR")); //$NON-NLS-1$

        /**
         * El mensaje
         */
        private String message;

        /**
         * Instantiates a new type.
         *
         * @param message the message
         */
        private Type(String message) {
            this.message = message;
        }

        /**
         * Mensaje asociado a la enumeración
         *
         * @return the message
         */
        public String getMessage() {
            return message;
        }

    }
}
