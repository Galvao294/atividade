package br.edu.imepac.observer;

import br.edu.imepac.model.Estoque;

public interface Observer {
    public void update(Estoque estoque);
}
