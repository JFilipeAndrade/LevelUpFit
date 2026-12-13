package br.com.levelupfit.repositorio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/** Salva os dados em uma pasta dados ao lado do projeto. */
public final class PersistenciaDados {

    // Caminho relativo à pasta do projeto (diretório de execução).
    private static final Path ARQUIVO = Path.of("dados", "levelupfit.dat");

    private PersistenciaDados() { }

    public static Object[] carregar() {
        if (!Files.exists(ARQUIVO)) {
            return null;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                Files.newInputStream(ARQUIVO))) {
            Object objeto = entrada.readObject();
            if (objeto instanceof Object[] dados && dados.length == 3) {
                return dados;
            }
            throw new IOException("Formato do arquivo de dados inválido.");
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.err.println("Não foi possível carregar os dados do LevelUpFit: " + e.getMessage());
            return null;
        }
    }

    public static void salvar(Object usuarios, Object exercicios, Object treinos) {
        try {
            Path pasta = ARQUIVO.getParent();
            if (pasta != null) {
                Files.createDirectories(pasta);
            }

            Path temporario = ARQUIVO.resolveSibling(ARQUIVO.getFileName() + ".tmp");
            try (ObjectOutputStream saida = new ObjectOutputStream(
                    Files.newOutputStream(temporario))) {
                saida.writeObject(new Object[]{usuarios, exercicios, treinos});
            }

            try {
                Files.move(temporario, ARQUIVO,
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                        java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException naoAtomico) {
                Files.move(temporario, ARQUIVO,
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Não foi possível salvar os dados em " + ARQUIVO.toAbsolutePath()
                            + ". Verifique a permissão de escrita. Detalhe: " + e.getMessage(), e);
        }
    }
}
