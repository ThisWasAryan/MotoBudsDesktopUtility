package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.q1;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt", f = "CIOReader.kt", l = {133}, m = "readFrom", v = 1)
final class CIOReaderKt$readFrom$1 extends ContinuationImpl {
    public Ref.IntRef i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        int i = this.k | Integer.MIN_VALUE;
        this.k = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.k = i - Integer.MIN_VALUE;
        } else {
            this = new CIOReaderKt$readFrom$1(this);
        }
        Object obj2 = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.k;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref.IntRef intRef = this.i;
            ResultKt.b(obj2);
            return new Integer(intRef.f);
        }
        ResultKt.b(obj2);
        Ref.IntRef intRef2 = new Ref.IntRef();
        q1 q1Var = new q1(intRef2, 11, null);
        this.i = intRef2;
        this.k = 1;
        ByteWriteChannelOperations_jvmKt.a(null, q1Var, this);
        throw null;
    }
}
