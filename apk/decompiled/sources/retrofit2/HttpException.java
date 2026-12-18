package retrofit2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    public HttpException(Response response) {
        StringBuilder sb = new StringBuilder("HTTP ");
        okhttp3.Response response2 = response.a;
        sb.append(response2.i);
        sb.append(" ");
        sb.append(response2.h);
        super(sb.toString());
    }
}
