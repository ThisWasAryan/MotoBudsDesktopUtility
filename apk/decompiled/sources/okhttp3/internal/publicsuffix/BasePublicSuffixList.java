package okhttp3.internal.publicsuffix;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import okio.Okio;
import okio.RealBufferedSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/publicsuffix/BasePublicSuffixList;", "Lokhttp3/internal/publicsuffix/PublicSuffixList;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class BasePublicSuffixList implements PublicSuffixList {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public ByteString c;
    public ByteString d;
    public IOException e;

    public final ByteString a() {
        ByteString byteString = this.c;
        if (byteString != null) {
            return byteString;
        }
        Intrinsics.f("bytes");
        throw null;
    }

    public abstract Source b();

    public final void c() {
        try {
            RealBufferedSource realBufferedSourceC = Okio.c(b());
            try {
                ByteString byteStringI = realBufferedSourceC.I(realBufferedSourceC.readInt());
                ByteString byteStringI2 = realBufferedSourceC.I(realBufferedSourceC.readInt());
                realBufferedSourceC.close();
                synchronized (this) {
                    byteStringI.getClass();
                    this.c = byteStringI;
                    byteStringI2.getClass();
                    this.d = byteStringI2;
                }
                this.b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(realBufferedSourceC, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
