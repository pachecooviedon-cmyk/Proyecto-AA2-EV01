package principal;

import dao.UsuarioDAO;
import modelo.Usuario;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== GESTIÓN DE USUARIOS =====");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Ver todos los usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: "); String nom = entrada.nextLine();
                    System.out.print("Correo: "); String cor = entrada.nextLine();
                    System.out.print("Teléfono: "); String tel = entrada.nextLine();
                    if (dao.insertar(new Usuario(nom, cor, tel)))
                        System.out.println("✅ Guardado correctamente");
                    else System.out.println("❌ Error al guardar");
                    break;
                case 2:
                    List<Usuario> lista = dao.consultarTodos();
                    if (lista.isEmpty()) System.out.println("ℹ️ No hay registros");
                    else lista.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("ID: "); int id = entrada.nextInt(); entrada.nextLine();
                    System.out.print("Nuevo nombre: "); String nNom = entrada.nextLine();
                    System.out.print("Nuevo correo: "); String nCor = entrada.nextLine();
                    System.out.print("Nuevo teléfono: "); String nTel = entrada.nextLine();
                    if (dao.actualizar(new Usuario(id, nNom, nCor, nTel)))
                        System.out.println("✅ Actualizado");
                    else System.out.println("❌ Error al actualizar");
                    break;
                case 4:
                    System.out.print("ID: "); int idElim = entrada.nextInt();
                    if (dao.eliminar(idElim)) System.out.println("✅ Eliminado");
                    else System.out.println("❌ Error al eliminar");
                    break;
                case 5:
                    System.out.println("👋 Fin del programa");
                    break;
                default:
                    System.out.println("⚠️ Opción inválida");
            }
        } while (opcion != 5);
        entrada.close();
    }
}
