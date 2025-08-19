import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private Endereco endereco;
    private List<Pet> pets = new ArrayList<>();

    public Cliente(String nome, Endereco endereco, Pet[] pets) {
        this.nome = nome;
        this.endereco = endereco;
        this.pets = List.of(pets);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(Pet[] pets) {
        this.pets = List.of(pets);
    }

    public void addPet(Pet pet) {
        pets.add(pet);
    }

    public void removePet(Pet pet) {
        pets.remove(pet);
    }

    @Override
    public String toString() {
        return "\nNome: " + nome +
               "\nEndereço: " + endereco +
               "\nPets: " + pets;
    }
}