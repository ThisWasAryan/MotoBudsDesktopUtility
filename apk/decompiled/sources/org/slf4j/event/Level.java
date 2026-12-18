package org.slf4j.event;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public enum Level {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("ERROR", "ERROR"),
    h("WARN", "WARN"),
    i("INFO", "INFO"),
    j("DEBUG", "DEBUG"),
    k("TRACE", "TRACE");

    public final int f;
    public final String g;

    Level(String str, String str2) {
        this.f = i;
        this.g = str2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.g;
    }
}
