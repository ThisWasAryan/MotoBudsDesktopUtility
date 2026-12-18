package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/ForwardingTimeout;", "Lokio/Timeout;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public class ForwardingTimeout extends Timeout {
    public Timeout e;

    public ForwardingTimeout(Timeout timeout) {
        timeout.getClass();
        this.e = timeout;
    }

    @Override // okio.Timeout
    public final Timeout a() {
        return this.e.a();
    }

    @Override // okio.Timeout
    public final Timeout b() {
        return this.e.b();
    }

    @Override // okio.Timeout
    public final long c() {
        return this.e.c();
    }

    @Override // okio.Timeout
    public final Timeout d(long j) {
        return this.e.d(j);
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: e */
    public final boolean getA() {
        return this.e.getA();
    }

    @Override // okio.Timeout
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // okio.Timeout
    public final Timeout g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: h */
    public final long getC() {
        return this.e.getC();
    }
}
