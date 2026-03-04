package marce.project.utils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface FilterField {
    String column()  default "";   // defaults to field name if blank
    Op     op()      default Op.EQ;
    boolean like()   default false; // convenience for LIKE wrapping

    enum Op { EQ, LIKE, GTE, LTE, IN }
}