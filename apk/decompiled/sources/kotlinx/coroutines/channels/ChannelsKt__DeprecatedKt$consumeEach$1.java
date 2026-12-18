package kotlinx.coroutines.channels;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER}, m = "consumeEach", v = 1)
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$consumeEach$1<E> extends ContinuationImpl {
    public Function1 i;
    public ReceiveChannel j;
    public ChannelIterator k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        int i = (this.m | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.m = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ChannelIterator channelIterator = this.k;
        ReceiveChannel receiveChannel = this.j;
        Function1 function1 = this.i;
        try {
            ResultKt.b(obj);
            while (((Boolean) obj).booleanValue()) {
                function1.i(channelIterator.next());
                this.i = function1;
                this.j = receiveChannel;
                this.k = channelIterator;
                this.m = 1;
                obj = channelIterator.a(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            receiveChannel.i(null);
            return Unit.a;
        } catch (Throwable th) {
            receiveChannel.i(null);
            throw th;
        }
    }
}
