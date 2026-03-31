package shell.inputReaders;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.jline.reader.Completer;
import org.jline.keymap.KeyMap;
import org.jline.reader.Binding;
import org.jline.reader.Buffer;
import org.jline.reader.Candidate;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.ParsedLine;
import org.jline.reader.Reference;
import org.jline.reader.impl.DefaultParser;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.keymap.*;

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
            if (candidates.isEmpty()) {
                System.out.print("\u0007");
            }
            if(candidates.get(0).value().equals("echo")) System.out.println("returning echo"+candidates.size());
        };

        DefaultParser parser = new DefaultParser();
        parser.setEscapeChars(null);

        Terminal terminal = TerminalBuilder.builder().system(true).jna(true).dumb(true).build();
        reader = LineReaderBuilder.builder()
                .terminal(terminal)
                .completer(completer)
                .parser(parser)
                .build();

        // custom widget
        TabState tabState = new TabState();
        reader.getWidgets().put("custom-tab-handler", () -> {
            Buffer buffer = reader.getBuffer();

            String currentInput = buffer.toString();

            // Reset tab count if input changed
            if (!currentInput.equals(tabState.lastBuffer)) {
                tabState.count = 0;
            }
            tabState.count++;
            tabState.lastBuffer = currentInput;

            ParsedLine parsedLine = reader.getParser().parse(currentInput, buffer.cursor());
            List<Candidate> candidates = new ArrayList<>();

            // Call your completer manually
            completer.complete(reader, parsedLine, candidates);
            candidates.sort(Comparator.comparing(Candidate::value));

            if (candidates.isEmpty()) {
                System.out.println("\u0007"); // empty wala beep
                return true;
            }

            if (candidates.size() == 1) {
                String completion = candidates.get(0).value();
                if(completion.equals("echo")) System.out.print("recieved e");
                
                buffer.clear();
                buffer.write(completion);
                buffer.write(" ");

                tabState.count = 0;
                return true;
            }

            //Case 2: Multiple matches
            if (tabState.count == 1) {
                // First TAB → multiple wala beep
                System.out.print("\u0007");
            } else {
                // Second TAB → show options
                System.out.println();

                for (Candidate c : candidates) {
                    System.out.print(c.value() + "    ");
                }
                System.out.println();

                reader.callWidget(LineReader.REDRAW_LINE);
                reader.callWidget(LineReader.REDISPLAY);

                tabState.count = 0;
            }

            return true;
        });

        KeyMap<Binding> keyMap = reader.getKeyMaps().get(LineReader.MAIN);

        // Remove default complete binding
        keyMap.unbind("\t");

        // Bind TAB to your widget
        keyMap.bind(new Reference("custom-tab-handler"), "\t");
    }

    public String readLine(String prompt) {
        return reader.readLine(prompt);
    }
}

class TabState {
    int count;
    String lastBuffer;
    public TabState(){
        count = 0;
        lastBuffer = "";
    }
}