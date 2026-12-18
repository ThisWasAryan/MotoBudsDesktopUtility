package com.google.errorprone.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Modifier {
    public static final /* synthetic */ Modifier[] f = {new Modifier("PUBLIC", 0), new Modifier("PROTECTED", 1), new Modifier("PRIVATE", 2), new Modifier("ABSTRACT", 3), new Modifier("DEFAULT", 4), new Modifier("STATIC", 5), new Modifier("FINAL", 6), new Modifier("TRANSIENT", 7), new Modifier("VOLATILE", 8), new Modifier("SYNCHRONIZED", 9), new Modifier("NATIVE", 10), new Modifier("STRICTFP", 11)};

    /* JADX INFO: Fake field, exist only in values array */
    Modifier EF5;

    public static Modifier valueOf(String str) {
        return (Modifier) Enum.valueOf(Modifier.class, str);
    }

    public static Modifier[] values() {
        return (Modifier[]) f.clone();
    }
}
