package uce.edu.pa2.api.bodega;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding //con esto indico que va a ser un interceptor
@Target({ElementType.METHOD, ElementType.TYPE}) //indico que se puede aplicar a metodos y Clases
@Retention(RetentionPolicy.RUNTIME)
public @interface MedirTiempo {

}
//mientras no tenga proced no da pasoa la ejecucion del metodo, con esto se puede medir el tiempo que tarda en ejecutar el metodo
//El interceptor se va a ejecutar antes y despues del metodo, con esto se puede medir el tiempo que tarda en ejecutar el metodo.
//Solo se ejecuta sobre beans que esten administrados por el contenedor de CDI, es decir, que tengan anotaciones como @ApplicationScoped, @RequestScoped, @Singleton, etc.
//Si se aplica a una clase, se va a aplicar a todos los metodos de la clase
//No se ejecuta cuando hay llamadas internas dentro de la misma clase, es decir, si un metodo llama a otro metodo dentro de la misma 
//clase, el interceptor no se va a ejecutar para el segundo metodo, solo para el primero.


//La intercepcion siempre debe ser external, es decir, no se puede llamar a un metodo interceptado
//desde otro metodo de la misma clase, porque el interceptor no se va a ejecutar, solo se ejecuta 
//cuando se llama desde fuera de la clase.

//No tendria sentido aplicar el interceptor a si mismo, porque pierde el sentido.