import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;


class CopyFile{
    public static boolean copyFile(Path source, Path target){
        if(!Files.exists(source)){
            System.out.println("Первоначального файла не существует ");
            return false;
        }
        if(!Files.isRegularFile(source)){
            System.out.println("Источник не является файлом ");
            return  false;
        }
        if(!Files.isReadable(source)){
            System.out.println("Первоначальный файл нельзя прочитать ");
            return false;
        }
        try {
            Files.copy(source,target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Файл успешко скопирован ");
            return true;
        } catch (IOException e){
            System.err.println("Ошибка при копировании "+ e.getMessage());
            return false;
        }
    }
}
class AsynCopyFile{
    public static CompletableFuture<Boolean> copyFileAsync(Path source, Path target) {
        return CompletableFuture.supplyAsync(() -> {
            if (!Files.exists(source)) {
                System.out.println("Первоначального файла не существует ");
                return false;
            }
            if (!Files.isRegularFile(source)) {
                System.out.println("Источник не является файлом ");
                return false;
            }
            if (!Files.isReadable(source)) {
                System.out.println("Первоначальный файл нельзя прочитать ");
                return false;
            }
            try {
                Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Файл успешно асинхронно копирован ");
                return true;
            } catch (IOException e) {
                System.err.println("Ошибка при копировании " + e.getMessage());
                return false;
            }
        });
    }
}
public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        String Source = "C:\\Users\\d5ysu\\Documents\\ex1.txt";
        String Target ="C:\\Users\\d5ysu\\Documents\\ex2.txt";
        String Source2 = "C:\\Users\\d5ysu\\Documents\\ex3.txt";
        String Target2 ="C:\\Users\\d5ysu\\Documents\\ex4.txt";
        System.out.println("Синхронное копирование: ");
        long startSync = System.nanoTime();
        boolean pros = CopyFile.copyFile(Paths.get(Source),Paths.get(Target));
        if(pros){
            System.out.println("Копирование успешно завершино ");
        }else {
            System.out.println("Копирование завершено с ошибками ");
        }
        long endSync = System.nanoTime();
        long timeSync = endSync - startSync;
        System.out.println("Синхронное копирование: " + pros);
        System.out.println("Время: " + timeSync);

        System.out.println("Асинхронное копирование: ");
        long startAsync = System.nanoTime();
        CompletableFuture<Boolean> copyFileAsync = AsynCopyFile.copyFileAsync(Paths.get(Source2), Paths.get(Target2));
        System.out.println("Копирование запущено ");
        Boolean result = copyFileAsync.get();
        if(result){
            System.out.println("Копирование успешно завершино ");
        }else {
            System.out.println("Копирование завершено с ошибками ");
        }
        long endAsync = System.nanoTime();
        long timeAsync = endAsync - startAsync;

        System.out.println("Асинхронное копирование: " + result);
        System.out.println("Время: " + timeAsync);
    }
}