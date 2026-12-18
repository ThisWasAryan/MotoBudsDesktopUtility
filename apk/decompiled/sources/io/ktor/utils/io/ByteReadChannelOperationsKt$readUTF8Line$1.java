package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.EOFException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {474}, m = "readUTF8Line", v = 1)
final class ByteReadChannelOperationsKt$readUTF8Line$1 extends ContinuationImpl {
    public StringBuilder i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws EOFException {
        StringBuilder sb;
        this.j = obj;
        int i = (this.k | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.k = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            StringBuilder sb2 = new StringBuilder();
            this.i = sb2;
            this.k = 1;
            List list = LineEndingMode.b;
            Object objA = ByteReadChannelOperationsKt.A(sb2, 7, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objA;
            sb = sb2;
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = this.i;
            ResultKt.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }
}
