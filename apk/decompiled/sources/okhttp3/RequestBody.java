package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.engine.okhttp.StreamRequestBody;
import kotlin.Metadata;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/RequestBody;", "", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class RequestBody {
    public static final /* synthetic */ int a = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/RequestBody$Companion;", "", "Lokhttp3/RequestBody;", "EMPTY", "Lokhttp3/RequestBody;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        ByteString.i.getClass();
    }

    public long a() {
        return -1L;
    }

    public abstract MediaType b();

    public boolean c() {
        return false;
    }

    public boolean d() {
        return this instanceof StreamRequestBody;
    }

    public abstract void e(BufferedSink bufferedSink);
}
