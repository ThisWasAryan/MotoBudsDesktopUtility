package androidx.appsearch.exceptions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class AppSearchException extends Exception {
    public final int f;

    public AppSearchException(int i, String str, Throwable th) {
        super(str, th);
        this.f = i;
    }
}
