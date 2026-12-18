package com.android.volley;

import defpackage.wa;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Request<T> implements Comparable<Request<T>> {

    /* JADX INFO: renamed from: com.android.volley.Request$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Method {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface NetworkRequestCompleteListener {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Priority {
        public static final Priority f;
        public static final Priority g;
        public static final Priority h;
        public static final /* synthetic */ Priority[] i;

        static {
            Priority priority = new Priority("LOW", 0);
            f = priority;
            Priority priority2 = new Priority("NORMAL", 1);
            g = priority2;
            Priority priority3 = new Priority("HIGH", 2);
            Priority priority4 = new Priority("IMMEDIATE", 3);
            h = priority4;
            i = new Priority[]{priority, priority2, priority3, priority4};
        }

        public static Priority valueOf(String str) {
            return (Priority) Enum.valueOf(Priority.class, str);
        }

        public static Priority[] values() {
            return (Priority[]) i.clone();
        }
    }

    public Priority a() {
        return Priority.g;
    }

    public boolean b() {
        throw null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Priority priorityA = a();
        Priority priorityA2 = ((Request) obj).a();
        if (priorityA != priorityA2) {
            return priorityA2.ordinal() - priorityA.ordinal();
        }
        throw null;
    }

    public final String toString() {
        String str = "0x" + Integer.toHexString(0);
        StringBuilder sb = new StringBuilder();
        wa.o(sb, b() ? "[X] " : "[ ] ", "null ", str, " ");
        sb.append(a());
        sb.append(" null");
        return sb.toString();
    }
}
