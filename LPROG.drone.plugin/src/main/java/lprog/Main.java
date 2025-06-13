package lprog;

import lprog.GrammarLexer;
import lprog.GrammarParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RecognitionException;

import javax.swing.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try {
            Path grammarPath = Paths.get("LPROG.drone.plugin/src/main/java/lprog");
            List<String> grammars = Files.list(grammarPath)
                    .filter(path -> path.toString().endsWith(".g4"))
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());

            if (grammars.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhuma gramática encontrada na pasta src/main/java/lprog.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String selectedGrammar = selectGrammar(grammars);
            if (selectedGrammar == null) return;

            Path resourcesPath = Paths.get("LPROG.drone.plugin/src/main/resources");
            List<String> files = Files.list(resourcesPath)
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());

            if (files.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nenhum ficheiro encontrado na pasta src/main/resources.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String selectedFile = selectFile(files, resourcesPath);
            if (selectedFile == null) return;

            String program = new String(Files.readAllBytes(Paths.get(selectedFile)));

            validateProgram(program, selectedGrammar);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static String selectGrammar(List<String> grammars) {
        String[] grammarNames = grammars.toArray(new String[0]);
        String selectedGrammar = (String) JOptionPane.showInputDialog(
                null,
                "Selecione a gramática desejada:",
                "Seleção de Gramática",
                JOptionPane.PLAIN_MESSAGE,
                null,
                grammarNames,
                grammarNames[0]
        );

        if (selectedGrammar == null) {
            JOptionPane.showMessageDialog(null, "Nenhuma gramática selecionada.", "Erro", JOptionPane.ERROR_MESSAGE);
        }

        return selectedGrammar;
    }

    private static String selectFile(List<String> files, Path resourcesPath) {
        String[] fileNames = files.toArray(new String[0]);
        String selectedFile = (String) JOptionPane.showInputDialog(
                null,
                "Selecione o ficheiro desejado:",
                "Seleção de Ficheiro",
                JOptionPane.PLAIN_MESSAGE,
                null,
                fileNames,
                fileNames[0]
        );

        if (selectedFile == null) {
            JOptionPane.showMessageDialog(null, "Nenhum ficheiro selecionado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return resourcesPath.resolve(selectedFile).toString();
    }

    private static void validateProgram(String program, String grammarType) {
        try {
            GrammarLexer lexer = new GrammarLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            GrammarParser parser = new GrammarParser(tokens);

            parser.removeErrorListeners();
            StringBuilder errors = new StringBuilder();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                    errors.append(String.format("Erro de sintaxe na linha %d:%d - %s%n", line, charPositionInLine, msg));
                }
            });

            parser.program(); // Inicia a análise do programa

            if (errors.length() > 0) {
                JOptionPane.showMessageDialog(null, "Erros encontrados:\n" + errors, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(null, "Programa válido.", "Validação Concluída", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao validar o programa: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}