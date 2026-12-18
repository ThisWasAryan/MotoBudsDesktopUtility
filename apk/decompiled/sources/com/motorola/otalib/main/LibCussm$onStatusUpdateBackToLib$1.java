package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.LibCussm$onStatusUpdateBackToLib$1", f = "LibCussm.kt", l = {908, 914}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class LibCussm$onStatusUpdateBackToLib$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public InstallStatusInfo j;
    public Iterator k;
    public int l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ LibCussm o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibCussm$onStatusUpdateBackToLib$1(String str, String str2, LibCussm libCussm, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = str;
        this.n = str2;
        this.o = libCussm;
        this.p = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibCussm$onStatusUpdateBackToLib$1(this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibCussm$onStatusUpdateBackToLib$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        if (r10 == r0) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0088 -> B:32:0x008b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r9.l
            boolean r2 = r9.p
            r3 = 0
            r4 = 2
            r5 = 1
            com.motorola.otalib.main.LibCussm r6 = r9.o
            kotlin.Unit r7 = kotlin.Unit.a
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1c
            java.util.Iterator r1 = r9.k
            com.motorola.otalib.main.InstallStatusInfo r3 = r9.j
            kotlin.ResultKt.b(r10)
            goto L8b
        L1c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r3
        L22:
            kotlin.ResultKt.b(r10)
            return r7
        L26:
            kotlin.ResultKt.b(r10)
            com.motorola.otalib.main.InstallStatusInfo$Companion r10 = com.motorola.otalib.main.InstallStatusInfo.INSTANCE
            r10.getClass()
            java.lang.String r10 = r9.m
            com.motorola.otalib.main.InstallStatusInfo r10 = com.motorola.otalib.main.InstallStatusInfo.Companion.a(r10)
            if (r10 != 0) goto L37
            goto L93
        L37:
            java.lang.String r1 = r10.getAccSerialNumber()
            if (r1 == 0) goto L44
            boolean r8 = kotlin.text.StringsKt.B(r1)
            if (r8 != 0) goto L44
            r3 = r1
        L44:
            if (r3 == 0) goto L64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r9.n
            r1.append(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = com.motorola.otalib.main.PublicUtilityMethods.a(r1)
            r9.l = r5
            java.lang.Boolean r9 = com.motorola.otalib.main.LibCussm.e(r6, r1, r2, r10)
            if (r9 != r0) goto L93
            goto L8a
        L64:
            com.motorola.otalib.common.Environment.AndroidDB r1 = r6.c
            java.util.List r1 = r1.b()
            if (r1 != 0) goto L6d
            goto L93
        L6d:
            java.util.Iterator r1 = r1.iterator()
            r3 = r10
        L72:
            boolean r10 = r1.hasNext()
            if (r10 == 0) goto L93
            java.lang.Object r10 = r1.next()
            java.lang.String r10 = (java.lang.String) r10
            r9.j = r3
            r9.k = r1
            r9.l = r4
            java.lang.Boolean r10 = com.motorola.otalib.main.LibCussm.e(r6, r10, r2, r3)
            if (r10 != r0) goto L8b
        L8a:
            return r0
        L8b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L72
        L93:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.otalib.main.LibCussm$onStatusUpdateBackToLib$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
