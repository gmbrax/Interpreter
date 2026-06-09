
public class Aeronave {

    private double consumoHorario;
    private double tempoVoo;
    private double reserva;

    public double getConsumoHorario() {
        return consumoHorario;
    }

    public void setConsumoHorario(double consumoHorario) {
        this.consumoHorario = consumoHorario;
    }

    public double getTempoVoo() {
        return tempoVoo;
    }

    public void setTempoVoo(double tempoVoo) {
        this.tempoVoo = tempoVoo;
    }

    public double getReserva() {
        return reserva;
    }

    public void setReserva(double reserva) {
        this.reserva = reserva;
    }

    public double calcularCombustivel() {
        return PlanoDeVoo.calcularCombustivel(this.consumoHorario, this.tempoVoo, this.reserva);
    }
}
