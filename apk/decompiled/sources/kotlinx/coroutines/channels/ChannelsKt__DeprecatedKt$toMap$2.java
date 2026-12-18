package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {667}, m = "toMap", v = 1)
final class ChannelsKt__DeprecatedKt$toMap$2<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
    public Map i;
    public ReceiveChannel j;
    public ChannelIterator k;
    public /* synthetic */ Object l;
    public int m;

    /* JADX WARN: Multi-variable type inference failed */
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
            ChannelIterator channelIterator = this.k;
            ReceiveChannel receiveChannel2 = this.j;
            Map map = this.i;
            try {
                ResultKt.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    Pair pair = (Pair) channelIterator.next();
                    map.put(pair.f, pair.g);
                    this.i = map;
                    this.j = receiveChannel2;
                    this.k = channelIterator;
                    this.m = 1;
                    obj = channelIterator.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                receiveChannel2.i(null);
                return map;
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
