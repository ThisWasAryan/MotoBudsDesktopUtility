package retrofit2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class Response<T> {
    public final okhttp3.Response a;
    public final Object b;

    public Response(okhttp3.Response response, Object obj) {
        this.a = response;
        this.b = obj;
    }

    public final String toString() {
        return this.a.toString();
    }
}
