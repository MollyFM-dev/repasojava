package Ejercicios.jdbc;

import com.mysql.cj.x.protobuf.MysqlxPrepare;

import java.sql.*;
import java.util.Scanner;

public class mainJDBC {
    static void main() {
        String url = "jdbc:mysql://localhost:3306/coches";
        String user = "user-coches";
        String password = "coches001";
        String sqlInsertP = "INSERT INTO `coche` (`id`, `marca`, `modelo`) VALUES (?, ?, ?)";
        try(Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            PreparedStatement sp = con.prepareStatement(sqlInsertP);
            Scanner teclado = new Scanner(System.in);){

            System.out.println("Conexion correcta");
             /*String creacionTable = "CREATE TABLE `coches`.`coche` (`id` INT NOT NULL , `marca` VARCHAR(255) NOT NULL , `modelo` VARCHAR(255) NOT NULL , PRIMARY KEY (`id`)) ENGINE = InnoDB;";
             st.execute(creacionTable);*/
           /*  System.out.println("Creacion de la tabla correcta");
             String insertarC1 = "INSERT INTO `coche` (`id`, `marca`, `modelo`) VALUES ('1', 'Audi', 'Q5')";
             st.executeUpdate(insertarC1);
            String insertarC2 = "INSERT INTO `coche` (`id`, `marca`, `modelo`) VALUES ('2', 'Renault', 'Clio')";
            st.executeUpdate(insertarC2);
            String modificarC2 = "UPDATE `coche` SET `modelo` = 'Clio Etech' WHERE `coche`.`id` = 2";
            st.executeUpdate(modificarC2);
            String borrarC1 = "DELETE FROM coche WHERE `coche`.`id` = 1";
            st.executeUpdate(borrarC1);*/

            System.out.println("Introduce Id, marca y modelo: ");
            int ID = teclado.nextInt();
            String mar = teclado.next();
            String mod = teclado.next();
            sp.setInt(1, ID);
            sp.setString(2, mar);
            sp.setString(3, mod);

            sp.executeUpdate();

            System.out.println("---- Tabla coches -----");
            String sentenciaSelect ="SELECT * FROM `coche`;";

            ResultSet rs = st.executeQuery(sentenciaSelect);

            while (rs.next()){
                int id = rs.getInt(1);
                String marca = rs.getString(2);
                String modelo = rs.getString(3);

                System.out.println("ID: "+id+" Marca: "+marca+" Modelo: "+ modelo);
            }


        }catch (SQLException e){
            System.out.println("Error: "+e.getMessage());
        }

    }
}
