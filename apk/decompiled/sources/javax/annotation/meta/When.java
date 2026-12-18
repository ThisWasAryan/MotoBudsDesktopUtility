package javax.annotation.meta;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class When {
    public static final /* synthetic */ When[] f = {new When("ALWAYS", 0), new When("UNKNOWN", 1), new When("MAYBE", 2), new When("NEVER", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    When EF5;

    public static When valueOf(String str) {
        return (When) Enum.valueOf(When.class, str);
    }

    public static When[] values() {
        return (When[]) f.clone();
    }
}
