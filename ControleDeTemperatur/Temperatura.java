public class Temperatura {
    private String cidade;
    private double temperaturaCelsius;

    public Temperatura(String cidade, double temperaturaCelsius) {
        this.cidade = cidade;
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public double getTemperaturaCelsius() {
        return temperaturaCelsius;
    }

    public void setTemperaturaCelsius(double temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public double converterParaFahrenheit() {
        return (temperaturaCelsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        Temperatura temperatura = new Temperatura("Rosário", 25.0);
        System.out.println("Cidade: " + temperatura.getCidade());
        System.out.println("Temperatura em Celsius: " + temperatura.getTemperaturaCelsius() + "°C");
        System.out.println("Temperatura em Fahrenheit: " + temperatura.converterParaFahrenheit() + "°F");
    }
}
