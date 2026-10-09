package net.vinograd.technicalserviceapi.exception;

import lombok.Getter;

@Getter
public class EntityNotFoundException extends RuntimeException {

    private final Class<?> clazz;

    private final Object id;

    public EntityNotFoundException(Class<?> clazz, Object id) {
        super(clazz + " not found: " + id);
        this.clazz = clazz;
        this.id = id;
    }

}