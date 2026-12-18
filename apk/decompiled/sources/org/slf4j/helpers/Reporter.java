package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class Reporter {
    public static final TargetChoice a;
    public static final Level b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public enum Level {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        public final int f;

        Level(int i) {
            this.f = i;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class TargetChoice {
        public static final TargetChoice f;
        public static final TargetChoice g;
        public static final /* synthetic */ TargetChoice[] h;

        static {
            TargetChoice targetChoice = new TargetChoice("Stderr", 0);
            f = targetChoice;
            TargetChoice targetChoice2 = new TargetChoice("Stdout", 1);
            g = targetChoice2;
            h = new TargetChoice[]{targetChoice, targetChoice2};
        }

        public static TargetChoice valueOf(String str) {
            return (TargetChoice) Enum.valueOf(TargetChoice.class, str);
        }

        public static TargetChoice[] values() {
            return (TargetChoice[]) h.clone();
        }
    }

    static {
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        TargetChoice targetChoice = TargetChoice.f;
        if (property != null && !property.isEmpty()) {
            for (int i = 0; i < 3; i++) {
                if (strArr[i].equalsIgnoreCase(property)) {
                    targetChoice = TargetChoice.g;
                    break;
                }
            }
        }
        a = targetChoice;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        Level level = Level.INFO;
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                level = Level.DEBUG;
            } else if (property2.equalsIgnoreCase("ERROR")) {
                level = Level.ERROR;
            } else if (property2.equalsIgnoreCase("WARN")) {
                level = Level.WARN;
            }
        }
        b = level;
    }

    public static void a(String str) {
        if (b.f <= 0) {
            d().println("SLF4J(D): ".concat(str));
        }
    }

    public static final void b(String str) {
        d().println("SLF4J(E): ".concat(str));
    }

    public static final void c(String str, Throwable th) {
        d().println("SLF4J(E): ".concat(str));
        d().println("SLF4J(E): Reported exception:");
        th.printStackTrace(d());
    }

    public static PrintStream d() {
        return a.ordinal() != 1 ? System.err : System.out;
    }

    public static void e(String str) {
        if (1 >= b.f) {
            d().println("SLF4J(I): ".concat(str));
        }
    }

    public static final void f(String str) {
        if (2 >= b.f) {
            d().println("SLF4J(W): ".concat(str));
        }
    }
}
