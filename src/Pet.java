import java.time.LocalDate;
import java.time.Period;

public class Pet {
    private String nome, raca;
    private LocalDate dataNasc;

    public Pet(String nome, String raca, LocalDate dataNasc) {
        this.nome = nome;
        this.raca = raca;
        this.dataNasc = dataNasc;
    }

    public Period getIdade() {
        return Period.between(dataNasc, LocalDate.now());
    }

    public String formIdade() {
        Period idade = getIdade();
        int anos = idade.getYears();
        int meses = idade.getMonths();
        int dias = idade.getDays();

        /*

        outputs a serem acrescentados
        ex.:
        2 anos e 1 mês
        1 ano e 5 meses
        1 ano e 1 mês
        2 meses e 1 dia
        1 dia
        1 ano
        1 mês
        2 meses

         */

        if (anos > 0) {
            return anos + " anos e " + meses + " meses"; // ex. output: 2 anos e 5 meses
        }

        else if (meses > 0) {
            if (meses == 1) {
                if (dias == 1) {
                    return meses + " mês e " + dias + " dia"; // ex. output: 1 mês e 1 dia
                }
            }
            else
                return meses + " meses e " + dias + " dias"; // ex. output: 2 meses e 5 dias
        }

        return dias + " dias"; // ex. output: 5 dias
    }

    @Override
    public String toString() {
        return "\nNome: " + nome + "\nRaça: " + raca + "\nIdade: " + formIdade();
    }
}