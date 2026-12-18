package com.motorola.motobuds;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$updateScannedDatabase$2", f = "MotoBudsConnectivityManager.kt", l = {556, 570}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MotoBudsConnectivityManager$updateScannedDatabase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Set j;
    public Iterator k;
    public int l;
    public final /* synthetic */ MotoBudsConnectivityManager m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$updateScannedDatabase$2(MotoBudsConnectivityManager motoBudsConnectivityManager, Continuation continuation) {
        super(2, continuation);
        this.m = motoBudsConnectivityManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$updateScannedDatabase$2(this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudsConnectivityManager$updateScannedDatabase$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6 A[EDGE_INSN: B:56:0x00a6->B:32:0x00a6 BREAK  A[LOOP:1: B:24:0x0077->B:58:?], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r15 == r0) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.MotoBudsConnectivityManager$updateScannedDatabase$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
