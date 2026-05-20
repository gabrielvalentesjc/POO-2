import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

public class EstatisticasPluviometricas {

    private List<RegistroPluviometrico> filtrarPorAno(List<RegistroPluviometrico> dados, int ano) {
        return dados.stream()
                .filter(r -> r.getData().getYear() == ano)
                .collect(Collectors.toList());
    }

    public Map<Month, Double> totalPrecipitacaoPorMes(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .collect(Collectors.groupingBy(
                        r -> r.getData().getMonth(),
                        Collectors.summingDouble(RegistroPluviometrico::getValor)
                ));
    }

    public Optional<RegistroPluviometrico> diaMaiorPrecipitacao(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .max(Comparator.comparingDouble(RegistroPluviometrico::getValor));
    }

    public Optional<RegistroPluviometrico> diaMenorPrecipitacao(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .min(Comparator.comparingDouble(RegistroPluviometrico::getValor));
    }

    public Month mesMaiorPrecipitacao(List<RegistroPluviometrico> dados, int ano) {
        Map<Month, Double> totaisPorMes = totalPrecipitacaoPorMes(dados, ano);
        return totaisPorMes.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public Month mesMenorPrecipitacao(List<RegistroPluviometrico> dados, int ano) {
        Map<Month, Double> totaisPorMes = totalPrecipitacaoPorMes(dados, ano);
        return totaisPorMes.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public double mediaPrecipitacaoAno(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .mapToDouble(RegistroPluviometrico::getValor)
                .average()
                .orElse(0.0);
    }

    public Map<Month, Double> mediaPrecipitacaoPorMes(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .collect(Collectors.groupingBy(
                        r -> r.getData().getMonth(),
                        Collectors.averagingDouble(RegistroPluviometrico::getValor)
                ));
    }

    public List<RegistroPluviometrico> top10DiasMaiorPrecipitacao(List<RegistroPluviometrico> dados, int ano) {
        return filtrarPorAno(dados, ano).stream()
                .sorted(Comparator.comparingDouble(RegistroPluviometrico::getValor).reversed())
                .limit(10)
                .collect(Collectors.toList());
    }
}