package uce.edu.pa2.api.bodega;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding //con esto indico que va a ser un interceptor
@Target({ElementType.METHOD, ElementType.TYPE}) //indico que se puede aplicar a metodos y Clases
@Retention(RetentionPolicy.RUNTIME)
public @interface Log{

}

//Un nuevo interceptor lock que registre cuando entro al metodo y con que valores entro al metodo
