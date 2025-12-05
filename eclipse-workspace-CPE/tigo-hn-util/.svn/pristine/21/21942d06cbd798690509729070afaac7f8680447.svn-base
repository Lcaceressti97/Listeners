/*
 * 
 * 
 * @Tigo Honduras (R) 2019
 */
package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.util.Collection;

/**
 * Representa una entidad a persistir en base de datos, esta interfaz es util para desacoplar lo componentes, por
 * ejemplo los de paginación JPA
 *
 * @param <T> El <i>generic type</i> que representa el identificador de la entidad
 */
public interface Persistent<T extends Serializable> extends Cloneable, Serializable {

    /**
     * Obtiene el atributo identificador de la entidad
     *
     * @return el id de la entidad o clase que representa el modelo de datos
     */
    T getId();

    /**
     * Metodo hashCode, utilizado para el manejo adecuado de la api {@link Collection} java
     *
     * @return El codigo hash del objeto
     */
    int hashCode();

    /**
     * Metodo hashCode, utilizado para el manejo adecuado de la api {@link Collection} java y la comparaciones entre
     * objetos
     *
     * @param obj Objeto a comparar
     * @return <code>true</code>, en caso de ser iguales
     */
    boolean equals(Object obj);

}
