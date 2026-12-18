package defpackage;

import io.ktor.utils.io.ByteChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x3 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ ByteChannel g;

    public /* synthetic */ x3(ByteChannel byteChannel, int i) {
        this.f = i;
        this.g = byteChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        ByteChannel byteChannel = this.g;
        Throwable th = (Throwable) obj;
        switch (i) {
            case 0:
                if (th != null && !byteChannel.f()) {
                    byteChannel.b(th);
                }
                break;
            default:
                if (th != null && !byteChannel.i()) {
                    byteChannel.b(th);
                }
                break;
        }
        return unit;
    }
}
