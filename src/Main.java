import java.util.List;

public class Main {
    public static void main(String[] args) {
        String caminhoArquivo = "PluviometriaFuncemeNormalizada_2026-05-19T21_02_25.csv";
        int anoAnalise = 2025;

        LeitorCSV leitor = new LeitorCSV();
        List<RegistroPluviometrico> registros = leitor.lerArquivo(caminhoArquivo);

        if (registros.isEmpty()) {
            System.out.println("Nenhum dado encontrado ou arquivo não lido corretamente.");
            return;
        }

        EstatisticasPluviometricas estatisticas = new EstatisticasPluviometricas();

        System.out.println("\nEstatisticas do ano de " + anoAnalise);

        System.out.println("\nTotal de precipitação para cada mês:");
        estatisticas.totalPrecipitacaoPorMes(registros, anoAnalise)
                .forEach((mes, total) -> System.out.printf("%s: %.2f mm\n", mes, total));

        System.out.println("\nDia de maior e menor precipitação:");
        estatisticas.diaMaiorPrecipitacao(registros, anoAnalise)
                .ifPresent(r -> System.out.println("Maior: " + r));
        estatisticas.diaMenorPrecipitacao(registros, anoAnalise)
                .ifPresent(r -> System.out.println("Menor: " + r));

        // Mês Maior/Menor
        System.out.println("\nMês de maior e menor precipitação:");
        System.out.println("Mês de maior precipitação: " + estatisticas.mesMaiorPrecipitacao(registros, anoAnalise));
        System.out.println("Mês de menor precipitação: " + estatisticas.mesMenorPrecipitacao(registros, anoAnalise));

        // Médias
        System.out.println("\nMédia de precipitação do ano:");
        System.out.printf("%.2f mm/dia\n", estatisticas.mediaPrecipitacaoAno(registros, anoAnalise));

        System.out.println("\nMédia de precipitação para cada mês:");
        estatisticas.mediaPrecipitacaoPorMes(registros, anoAnalise)
                .forEach((mes, media) -> System.out.printf("%s: %.2f mm/dia\n", mes, media));

        // Top 10 dias
        System.out.println("\nOs 10 dias de maior precipitação:");
        List<RegistroPluviometrico> top10 = estatisticas.top10DiasMaiorPrecipitacao(registros, anoAnalise);
        for (int i = 0; i < top10.size(); i++) {
            System.out.println((i + 1) + "º -> " + top10.get(i));
        }
    }
}