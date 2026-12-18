package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {68}, m = "elementAt", v = 1)
final class ChannelsKt__DeprecatedKt$elementAt$1<E> extends ContinuationImpl {
    public ReceiveChannel i;
    public ChannelIterator j;
    public int k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        int i = (this.m | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.m = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ReceiveChannel receiveChannel = null;
        if (i == 0) {
            ResultKt.b(obj);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i2 = this.k;
            ChannelIterator channelIterator = this.j;
            ReceiveChannel receiveChannel2 = this.i;
            try {
                ResultKt.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    Object next = channelIterator.next();
                    int i3 = i2 + 1;
                    if (i2 == 0) {
                        receiveChannel2.i(null);
                        return next;
                    }
                    this.i = receiveChannel2;
                    this.j = channelIterator;
                    this.k = i3;
                    this.m = 1;
                    obj = channelIterator.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = i3;
                }
                throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index 0.");
            } catch (Throwable th2) {
                th = th2;
                receiveChannel = receiveChannel2;
            }
        }
        try {
            throw th;
        } catch (Throwable th3) {
            ChannelsKt.a(receiveChannel, th);
            throw th3;
        }
    }
}
