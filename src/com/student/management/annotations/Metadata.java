package com.student.management.annotations;

import java.lang.annotation.*;

/**
 * Користувацька анотація для документування метаданих класів.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD})
public @interface Metadata {
    String author() default "Student"; // Автор компонента
    String description(); // Опис призначення
}
