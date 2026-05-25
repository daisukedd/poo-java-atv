public class Main {
    String nomeDaCidade;
    Double temperaturaeEmCelsius;

    public Main(String nomeDaCidade, Double temperaturaeEmCelsius) {
        this.nomeDaCidade = nomeDaCidade;
        this.temperaturaeEmCelsius = temperaturaeEmCelsius;
    }

    public Double converterParaF() {
        return (temperaturaeEmCelsius * 9 / 5) + 32;
    }

    // crinado um objeto da cidade e imprimindo a temperatura em F
    public static void main(String[] args) {
        Main cidade = new Main("São Paulo", 25.0);
        System.out.println("A temperatura em " + cidade.nomeDaCidade + " é " + cidade.converterParaF() + "°F");
    }

}
