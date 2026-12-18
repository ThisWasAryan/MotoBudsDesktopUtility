package retrofit2.converter.gson;

import java.nio.charset.Charset;
import kotlin.text.Regex;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    static {
        Regex regex = MediaType.c;
        MediaType.Companion.a("application/json; charset=UTF-8");
        Charset.forName("UTF-8");
    }
}
