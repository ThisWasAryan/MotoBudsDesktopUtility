package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ Http2Connection g;
    public final /* synthetic */ int h;
    public final /* synthetic */ List i;

    public /* synthetic */ b(Http2Connection http2Connection, int i, List list) {
        this.g = http2Connection;
        this.h = i;
        this.i = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                Http2Connection http2Connection = this.g;
                int i = this.h;
                ((PushObserver.Companion.PushObserverCancel) http2Connection.p).getClass();
                try {
                    http2Connection.B.i(i, ErrorCode.CANCEL);
                    synchronized (http2Connection) {
                        http2Connection.D.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return Unit.a;
            default:
                Http2Connection http2Connection2 = this.g;
                int i2 = this.h;
                ((PushObserver.Companion.PushObserverCancel) http2Connection2.p).getClass();
                try {
                    http2Connection2.B.i(i2, ErrorCode.CANCEL);
                    synchronized (http2Connection2) {
                        http2Connection2.D.remove(Integer.valueOf(i2));
                    }
                } catch (IOException unused2) {
                }
                return Unit.a;
        }
    }

    public /* synthetic */ b(Http2Connection http2Connection, int i, List list, boolean z) {
        this.g = http2Connection;
        this.h = i;
        this.i = list;
    }
}
