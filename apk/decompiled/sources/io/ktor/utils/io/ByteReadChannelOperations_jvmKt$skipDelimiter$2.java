package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {118}, m = "skipDelimiter", v = 1)
final class ByteReadChannelOperations_jvmKt$skipDelimiter$2 extends ContinuationImpl {
    public ByteReadChannel i;
    public ByteString j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public int n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws EOFException {
        this.m = obj;
        int i = (this.n | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.n = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i2 = this.l;
        int i3 = this.k;
        ByteString byteString = this.j;
        ByteReadChannel byteReadChannel = this.i;
        ResultKt.b(obj);
        while (((Number) obj).byteValue() == byteString.a(i3)) {
            i3++;
            if (i3 >= i2) {
                return Unit.a;
            }
            this.i = byteReadChannel;
            this.j = byteString;
            this.k = i3;
            this.l = i2;
            this.n = 1;
            obj = ByteReadChannelOperationsKt.n(byteReadChannel, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        j.m("Delimiter is not found");
        return null;
    }
}
