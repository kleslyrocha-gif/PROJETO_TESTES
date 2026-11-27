public class ResultadoAluno {

    // DESAFIO 01 - Calcular média
    public double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    // DESAFIO 02 - Classificar desempenho
    public String classificarDesempenho(double media) {

        if (media < 5) {
            return "Insuficiente";
        } else if (media < 7) {
            return "Regular";
        } else if (media < 9) {
            return "Bom";
        } else {
            return "Excelente";
        }
    }

    // DESAFIO 03 - Verificar aprovação
    public boolean verificarAprovacao(
            double media,
            double frequencia,
            boolean atividadesEntregues) {

        return media >= 7 &&
               frequencia >= 75 &&
               atividadesEntregues;
    }
}
