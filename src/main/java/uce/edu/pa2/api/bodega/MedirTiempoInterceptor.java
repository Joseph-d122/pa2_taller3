package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(2) //con esto indico la prioridad del interceptor, si hay varios interceptores, se ejecutan en orden de prioridad, el interceptor con menor prioridad se ejecuta primero
public class MedirTiempoInterceptor {
    @AroundInvoke 
    //indico que este metodo se va a ejecutar alrededor de la ejecucion del metodo interceptado
    public Object medir(InvocationContext context) throws Exception {
        System.out.println("Se ejecuta antes del metodo interceptado");
        System.out.println("Metodo interceptado: " + context.getMethod().getName());
        
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed(); //con esto se ejecuta el metodo interceptado
        //si no se llama a este metodo, el metodo interceptado no se ejecuta
        //pasa cuando el metodo interceptado termina, ya sea de forma normal o por una excepcion
        long fin = System.currentTimeMillis();
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo de transcurrido: " + tiempoTranscurrido + " ms");
        return resultado;
    }
}


//dentro de CDI estandar no se lanza el interceptor en llamadas internas, salvo en implementaciones 
//especificas, como es el caso de Quarkus, que si lanza el interceptor en llamadas internas, 
//pero esto no es lo estandar, no garantiza la implementacion.

