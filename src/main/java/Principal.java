
import util.JPAUtil;
import java.math.BigDecimal;


public class Principal {

    public static void main(String[] args) {
        JPAUtil.getEntityManagerFactory();
        JPAUtil.cerrar();
    }
}
