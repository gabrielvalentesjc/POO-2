import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LeitorCSV {

    public List<RegistroPluviometrico> lerArquivo(String caminhoArquivo) {
        List<RegistroPluviometrico> registros = new ArrayList<>();
        Path path = Paths.get(caminhoArquivo);

        try {
            Files.lines(path)
                    .skip(1)
                    .forEach(linha -> {
                        String[] colunas = linha.split(";");
                        if (colunas.length == 4) {
                            int id = Integer.parseInt(colunas[0].trim());
                            double valor = Double.parseDouble(colunas[1].trim());
                            LocalDate data = LocalDate.parse(colunas[2].trim());
                            int posto = Integer.parseInt(colunas[3].trim());

                            registros.add(new RegistroPluviometrico(id, valor, data, posto));
                        }
                    });
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo CSV: " + e.getMessage());
        }

        return registros;
    }
}