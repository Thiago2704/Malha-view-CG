package br.ufape.cg;

import com.jogamp.newt.opengl.GLWindow;
import com.jogamp.opengl.GLCapabilities;
import com.jogamp.opengl.GLProfile;
import com.jogamp.opengl.util.FPSAnimator;
import com.jogamp.newt.event.WindowAdapter;
import com.jogamp.newt.event.WindowEvent;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // Carrega a malha 
        MalhaFaceVertice malha = new MalhaFaceVertice();
        try {
            java.net.URL resourceUrl = Main.class.getClassLoader().getResource("hand-hybrid.off");
            if (resourceUrl == null) {
                throw new IOException("Arquivo 'hand-hybrid.off' não encontrado.");
            }
            java.io.File file = new java.io.File(resourceUrl.toURI());
            malha.carregarOFF(file.getAbsolutePath());
            malha.imprimirResumo();
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        // --- Configuração da Janela com NEWT ---
        GLProfile profile = GLProfile.get(GLProfile.GL2);
        GLCapabilities capabilities = new GLCapabilities(profile);

        // Cria uma janela GLWindow 
        GLWindow glWindow = GLWindow.create(capabilities);

        // O seu renderizador continua o mesmo!
        glWindow.addGLEventListener(new VisualizadorMalha(malha)); 

        glWindow.setSize(800, 600);
        glWindow.setTitle("Visualizador de Malha (usando NEWT)");
        glWindow.setVisible(true);

        final FPSAnimator animator = new FPSAnimator(glWindow, 60, true);

        // Adiciona um listener para fechar a aplicação quando a janela for fechada
        glWindow.addWindowListener(new WindowAdapter() {
            @Override
            public void windowDestroyNotify(WindowEvent e) {
                animator.stop();
                System.exit(0);
            }
        });

        animator.start();
    }
}