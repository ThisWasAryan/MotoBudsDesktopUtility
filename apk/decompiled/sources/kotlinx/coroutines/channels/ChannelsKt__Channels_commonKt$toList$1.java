package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {277}, m = "toList", v = 1)
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    public List i;
    public List j;
    public ReceiveChannel k;
    public ChannelIterator l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        int i = (this.n | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.n = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ReceiveChannel receiveChannel = null;
        if (i == 0) {
            ResultKt.b(obj);
            CollectionsKt.r();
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
            ChannelIterator channelIterator = this.l;
            ReceiveChannel receiveChannel2 = this.k;
            List list = this.j;
            List list2 = this.i;
            try {
                ResultKt.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    list.add(channelIterator.next());
                    this.i = list2;
                    this.j = list;
                    this.k = receiveChannel2;
                    this.l = channelIterator;
                    this.n = 1;
                    obj = channelIterator.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                receiveChannel2.i(null);
                return CollectionsKt.n(list2);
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
