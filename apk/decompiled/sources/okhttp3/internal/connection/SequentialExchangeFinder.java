package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/SequentialExchangeFinder;", "Lokhttp3/internal/connection/ExchangeFinder;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class SequentialExchangeFinder implements ExchangeFinder {
    public final RealRoutePlanner a;

    public SequentialExchangeFinder(RealRoutePlanner realRoutePlanner) {
        this.a = realRoutePlanner;
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    public final RealConnection a() throws Throwable {
        RealRoutePlanner realRoutePlanner = this.a;
        IOException iOException = null;
        while (!realRoutePlanner.k.w) {
            try {
                RoutePlanner.Plan planD = realRoutePlanner.d();
                if (!planD.isReady()) {
                    RoutePlanner.ConnectResult f = planD.getF();
                    if (f.b == null && f.c == null) {
                        f = planD.f();
                    }
                    RoutePlanner.Plan plan = f.b;
                    Throwable th = f.c;
                    if (th != null) {
                        throw th;
                    }
                    if (plan != null) {
                        realRoutePlanner.p.addFirst(plan);
                    }
                }
                return planD.getF();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    ExceptionsKt.a(iOException, e);
                }
                if (!realRoutePlanner.a(null)) {
                    throw iOException;
                }
            }
        }
        y5.j("Canceled");
        return null;
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    public final RoutePlanner b() {
        return this.a;
    }
}
