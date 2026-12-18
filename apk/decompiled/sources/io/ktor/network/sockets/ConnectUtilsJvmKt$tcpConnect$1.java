package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.network.sockets.ConnectUtilsJvmKt", f = "ConnectUtilsJvm.kt", l = {DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER}, m = "tcpConnect", v = 1)
final class ConnectUtilsJvmKt$tcpConnect$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public int j;

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            r2.i = r3
            int r0 = r2.j
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r2.j = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            if (r0 == 0) goto L1d
            r1 = 1
            if (r0 != r1) goto L17
            kotlin.ResultKt.b(r3)     // Catch: java.lang.Throwable -> L16
            return r2
        L16:
            throw r2
        L17:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r3)
            return r2
        L1d:
            kotlin.ResultKt.b(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.ConnectUtilsJvmKt$tcpConnect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
