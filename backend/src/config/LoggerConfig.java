package backend.src.config;

import java.util.logging.*;

public class LoggerConfig {
    private static boolean initialized = false;

    public static void setup() {
        if (initialized)
            return;
        initialized = true;

        Logger root = Logger.getLogger("");

        // remove default handlers
        for (Handler h : root.getHandlers()) {
            root.removeHandler(h);
        }

        // custom console handler
        ConsoleHandler console = new ConsoleHandler();
        console.setLevel(Level.ALL);
        console.setFormatter(new Formatter() {
            @Override
            public String format(LogRecord r) {

                return String.format(
                        "%1$tF %1$tT [%2$s] (%3$s) %4$s%n",
                        r.getMillis(),
                        r.getLevel(),
                        r.getLoggerName(),
                        r.getMessage());
            }
        });

        root.addHandler(console);
        root.setLevel(Level.ALL);
    }
}
