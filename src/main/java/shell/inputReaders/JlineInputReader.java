package shell.inputReaders;

import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.jline.reader.Completer;
import org.jline.reader.Candidate;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.ParsedLine;
import org.jline.reader.impl.DefaultParser;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import shell.CommandRegistry;
import shell.PathResolver;

public class JlineInputReader implements InputReader {
    LineReader reader;

    public JlineInputReader(CommandRegistry commandRegistry) throws IOException {
        Set<String> commands = commandRegistry.getCommandRegister().keySet();
        Set<String> executables = PathResolver.getAllExecutables();

        Completer completer = (LineReader reader, ParsedLine line, List<Candidate> candidates) -> {
            String word = line.word();
            for (String cmd : commands) {
                if (cmd.startsWith(word)) {
                    candidates.add(new Candidate(cmd));
                }
            }
            for (String cmd : executables) {
                if (cmd.startsWith(word)) {
                    candidates.add(new Candidate(cmd));
                }
            }
            if(candidates.isEmpty()){
                System.out.print("\u0007");
            }
        };

        DefaultParser parser = new DefaultParser();
        parser.setEscapeChars(null);

        Terminal terminal = TerminalBuilder.builder().system(true).jna(true).dumb(true).build();
        reader = LineReaderBuilder.builder()
                .terminal(terminal)
                .completer(completer)
                .parser(parser)
                .build();

        reader.unsetOpt(LineReader.Option.AUTO_LIST);
        reader.unsetOpt(LineReader.Option.AUTO_LIST);
        reader.setVariable(LineReader.LIST_MAX, 0);
    }

    public String readLine(String prompt) {
        return reader.readLine(prompt);
    }
}
