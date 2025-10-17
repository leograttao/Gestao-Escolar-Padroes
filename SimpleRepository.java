import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SimpleRepository<T> {
    private List<T> items = new ArrayList<>();
    private String filename;
    private Function<String, T> fromStringConverter;
    private Function<T, String> toStringConverter;

    public SimpleRepository(String filename, Function<String, T> fromStringConverter, Function<T, String> toStringConverter) {
        this.filename = filename;
        this.fromStringConverter = fromStringConverter;
        this.toStringConverter = toStringConverter;
    }

    public void add(T item) {
        items.add(item);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (T item : items) {
                bw.write(toStringConverter.apply(item));
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("❌ Erro ao salvar " + filename + ": " + e.getMessage());
        }
    }

    public void loadFromFile() {
        items.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                T item = fromStringConverter.apply(linha);
                if (item != null) {
                    items.add(item);
                }
            }
        } catch (Exception e) {
            System.out.println("ℹ️  Arquivo " + filename + " não encontrado. Iniciando vazio.");
        }
    }
}