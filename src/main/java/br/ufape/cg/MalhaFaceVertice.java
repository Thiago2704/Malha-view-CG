package br.ufape.cg;
import java.io.*;
import java.util.*;

// Classe que representa uma malha composta por vértices e faces
public class MalhaFaceVertice {
    private List<Vertice> vertices = new ArrayList<>();
    private List<Face> faces = new ArrayList<>();

    public List<Vertice> getVertices() {
    return this.vertices;
    }

    public List<Face> getFaces() {
        return this.faces;
    }

    public void carregarOFF(String caminhoArquivo) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo));
        String linha;

        // Ler a primeira linha
        do {
            linha = br.readLine();
        } while (linha != null && (linha.isBlank() || linha.startsWith("#")));

        if (!linha.equals("OFF")) {
            throw new IOException("Formato inválido: esperado OFF");
        }

        // Ler linha com quantidades
        linha = br.readLine();
        while (linha != null && (linha.isBlank() || linha.startsWith("#"))) {
            linha = br.readLine();
        }
        String[] partes = linha.trim().split("\\s+");
        int nVertices = Integer.parseInt(partes[0]);
        int nFaces = Integer.parseInt(partes[1]);

        // Ler vértices
        for (int i = 0; i < nVertices; i++) {
            linha = br.readLine();
            while (linha != null && (linha.isBlank() || linha.startsWith("#"))) {
                linha = br.readLine();
            }
            String[] coords = linha.trim().split("\\s+");
            double x = Double.parseDouble(coords[0]);
            double y = Double.parseDouble(coords[1]);
            double z = Double.parseDouble(coords[2]);
            vertices.add(new Vertice(x, y, z));
        }

        // Ler faces
        for (int i = 0; i < nFaces; i++) {
            linha = br.readLine();
            while (linha != null && (linha.isBlank() || linha.startsWith("#"))) {
                linha = br.readLine();
            }
            String[] dados = linha.trim().split("\\s+");
            int qtdVertices = Integer.parseInt(dados[0]);
            List<Integer> indices = new ArrayList<>();
            for (int j = 1; j <= qtdVertices; j++) {
                indices.add(Integer.parseInt(dados[j]));
            }
            faces.add(new Face(indices));
        }

        br.close();
    }

    public void imprimirResumo() {
        System.out.println("Vértices: " + vertices.size());
        System.out.println("Faces: " + faces.size());

        for (int i = 0; i < Math.min(5, faces.size()); i++) {
            System.out.println("Face " + i + ": " + faces.get(i).indicesVertices);
        }
    }
}
