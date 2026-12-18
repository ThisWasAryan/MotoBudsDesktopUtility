package defpackage;

import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w3 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ ByteReadChannel g;

    public /* synthetic */ w3(ByteReadChannel byteReadChannel, int i) {
        this.f = i;
        this.g = byteReadChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        ByteReadChannel byteReadChannel = this.g;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    byteReadChannel.b(th);
                }
                return Unit.a;
            case 1:
                AttributeKey attributeKey = LoggingKt.a;
                ((HttpResponse) obj).getClass();
                return byteReadChannel;
            default:
                return byteReadChannel;
        }
    }
}
