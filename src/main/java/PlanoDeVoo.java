
public class PlanoDeVoo {

    public static String formula = "consumoHorario * tempoVoo + reserva";

    public static double calcularCombustivel(double consumoHorario, double tempoVoo, double reserva) {
        String expressao;
        expressao = formula.replace("consumoHorario", Double.toString(consumoHorario));
        expressao = expressao.replace("tempoVoo", Double.toString(tempoVoo));
        expressao = expressao.replace("reserva", Double.toString(reserva));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
