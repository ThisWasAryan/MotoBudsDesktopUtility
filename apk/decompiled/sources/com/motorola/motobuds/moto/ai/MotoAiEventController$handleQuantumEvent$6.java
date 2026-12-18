package com.motorola.motobuds.moto.ai;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.MotoAiEventController$handleQuantumEvent$6", f = "MotoAiEventController.kt", l = {176, 193}, m = "invokeSuspend", v = 2)
final class MotoAiEventController$handleQuantumEvent$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Context j;
    public long k;
    public long l;
    public long m;
    public int n;
    public final /* synthetic */ Context o;
    public final /* synthetic */ Ref.ObjectRef p;
    public final /* synthetic */ Ref.ObjectRef q;
    public final /* synthetic */ String r;
    public final /* synthetic */ Ref.ObjectRef s;
    public final /* synthetic */ Ref.ObjectRef t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoAiEventController$handleQuantumEvent$6(Context context, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String str, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Continuation continuation) {
        super(2, continuation);
        this.o = context;
        this.p = objectRef;
        this.q = objectRef2;
        this.r = str;
        this.s = objectRef3;
        this.t = objectRef4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoAiEventController$handleQuantumEvent$6(this.o, this.p, this.q, this.r, this.s, this.t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoAiEventController$handleQuantumEvent$6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:9|19|38|20|23|(2:25|(1:28))(2:14|(1:16)(2:25|(1:28)))|27) */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[PHI: r1 r5 r7 r9
  0x006b: PHI (r1v2 android.content.Context) = (r1v3 android.content.Context), (r1v4 android.content.Context) binds: [B:15:0x003f, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r5v2 long) = (r5v3 long), (r5v5 long) binds: [B:15:0x003f, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r7v1 long) = (r7v2 long), (r7v3 long) binds: [B:15:0x003f, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r9v2 long) = (r9v3 long), (r9v4 long) binds: [B:15:0x003f, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(r7, r14) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.moto.ai.MotoAiEventController$handleQuantumEvent$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
