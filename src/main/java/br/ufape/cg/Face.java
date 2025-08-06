package br.ufape.cg;
import java.util.List;

public class Face {
    public List<Integer> indicesVertices; // índices dos vértices da face

    public Face(List<Integer> indicesVertices) {
        this.indicesVertices = indicesVertices;
    }
}
