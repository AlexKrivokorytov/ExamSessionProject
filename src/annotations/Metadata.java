package annotations;

import java.lang.annotation.*;

/**
 * Метадані для класів.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD})
public @interface Metadata {
    String author() default "Student"; // Автор
    String description(); // Опис
}
