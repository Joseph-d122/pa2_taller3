package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Log
@Interceptor
@Priority(1) //con esto indico la prioridad del interceptor, si hay varios interceptores, se ejecutan en orden de prioridad, el interceptor con menor prioridad se ejecuta primero

public class LogInterceptor {
    @AroundInvoke 
    //indico que este metodo se va a ejecutar alrededor de la ejecucion del metodo interceptado
    public Object medir(InvocationContext context) throws Exception {
        System.out.println("Se ejecuta Log antes del metodo");
        System.out.println("Interceptado el metodo: " + context.getMethod().getName());
        Object[] args = context.getParameters(); //arreglo de argumentos
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argumento: " + args[i]);
            Object obj=args[i];
            Venta venta = (Venta) obj;
            System.out.println(venta.getCliente());
            System.out.println(venta.getTotal());
        }
        Object resultado = context.proceed(); 
       
        return resultado;
    }
}