package application;

import entities.Pessoa;

import java.util.Comparator;

public class MyComparator implements Comparator<Pessoa> {

    @Override
    public int compare(Pessoa p1, Pessoa p2) {
        return p1.getNome().toUpperCase().compareTo(p2.getNome().toUpperCase()) ;
    }
}
