import java.util.ArrayList;
import java.util.Scanner;

public class TodosApp {
    private static ArrayList<String> todos = new ArrayList<String>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        while(true){
            showMenu();
            System.out.println("Pilih menu: ");
            int pilihan = Integer.parseInt(scanner.nextLine());

            switch (pilihan) {
                case 1:
                    showTodos();
                    break;

                case 2:
                    addTodos();
                    break;
                case 3: 
                    removeTodos();
                    break;

                case 4: 
                    System.out.println("Terima kasih");
                    return;
                default:
                    System.out.println("Gak jelas lu");
            }
        }
    }

    private static void showMenu(){
        System.out.println("\n=== Todo List ===");
        System.out.println("1. Lihat todo");
        System.out.println("2. Tambah todo");
        System.out.println("3. Hapus todo");
        System.out.println("4. Keluar");
    }
    
    private static void showTodos(){
        System.out.println("\n === Daftar todos ===");
        if(todos.isEmpty()){
            System.out.println("Belum ada todo");
            return;
        }
        for(int i = 0; i < todos.size(); i++){
            System.out.println((i+1) + ". " + todos.get(i) );
        }
    }

    private static void addTodos(){
        System.out.print("Masukkan todos baru: ");
        String todo = scanner.nextLine();
        todos.add(todo);
        System.out.println("Todo berhasil ditambahkan");
    }

    private static void removeTodos(){
        showTodos();
        if(todos.isEmpty()){
            System.out.println("Tidak ada todos");
            return;
        }
        System.out.println("Pilih nomor untuk dihapus");
        int number = Integer.parseInt(scanner.nextLine()) - 1;
        if(number < 0 || number >= todos.size()){
            System.out.println("Masukkan pilihan yang bener woi, sok asik lu");
            return;
        }
        todos.remove(number);
        System.out.println("Data berhasil dihapus");
    }
}
