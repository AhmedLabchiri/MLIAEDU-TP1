package presentation;
import dao.idao;
import metier.imetier;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;
public class Presentation2 {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(new File("config.txt"));
        String daoClassName = scanner.nextLine();


        Class<?> cDao = Class.forName(daoClassName);
        idao dao = (idao) cDao.getDeclaredConstructor().newInstance();

        // Lecture du nom de la classe Métier depuis le fichier de configuration
        String metierClassName = scanner.nextLine();
        Class<?> cMetier = Class.forName(metierClassName);
        imetier metier = (imetier) cMetier.getDeclaredConstructor().newInstance();

        Method setDaoMethod = cMetier.getMethod("setDao", idao.class);
        setDaoMethod.invoke(metier, dao);

        System.out.println("Résultats = " + metier.calcul());

        scanner.close();
    }
}
