package co.edu.comfenalco.biblioteca.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = AnioPasadoOActualValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface AnioPasadoOActual {

    String message() default "El año de publicación debe ser pasado o el actual (no futuro)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
