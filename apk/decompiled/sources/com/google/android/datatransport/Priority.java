package com.google.android.datatransport;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Priority {
    public static final Priority f;
    public static final Priority g;
    public static final Priority h;
    public static final /* synthetic */ Priority[] i;

    static {
        Priority priority = new Priority("DEFAULT", 0);
        f = priority;
        Priority priority2 = new Priority("VERY_LOW", 1);
        g = priority2;
        Priority priority3 = new Priority("HIGHEST", 2);
        h = priority3;
        i = new Priority[]{priority, priority2, priority3};
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public static Priority[] values() {
        return (Priority[]) i.clone();
    }
}
