package pt.com.game.model;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Army {
    private final List<Character> members;

    public Army() {
        this.members = new ArrayList<>();
    }

    // Adiciona uma personagem ao exército
    public void addCharacter(Character p) {
        members.add(p);
    }

    // Remove as personagens que têm vida = 0
    // O ArrayList faz automaticamente o "deslocamento" dos elementos
    public void cleanDead() {
        members.removeIf(p -> !p.isAlive());
    }

    // Retorna o tamanho atual do exército
    public int getSize() {
        return members.size();
    }

    // Obtém a personagem numa posição específica (para os duelos 1vs1)
    public Character getCharacter(int index) {
        if (index >= 0 && index < members.size()) {
            return members.get(index);
        }
        return null;
    }

    // Verifica se o exército ainda tem alguém vivo
    public boolean haveSurvivors() {
        // Verifica se existe pelo menos um membro na lista que esteja vivo
        return members.stream().anyMatch(Character::isAlive);    }
}