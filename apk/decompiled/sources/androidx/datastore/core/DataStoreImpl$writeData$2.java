package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/datastore/core/WriteScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2<WriteScope<Object>, Continuation<? super Unit>, Object> {
    public Ref.IntRef j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Ref.IntRef m;
    public final /* synthetic */ DataStoreImpl n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref.IntRef intRef, DataStoreImpl dataStoreImpl, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = intRef;
        this.n = dataStoreImpl;
        this.o = obj;
        this.p = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.m, this.n, this.o, this.p, continuation);
        dataStoreImpl$writeData$2.l = obj;
        return dataStoreImpl$writeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$writeData$2) create((WriteScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (r7.c(r3, r8) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.k
            r2 = 0
            java.lang.Object r3 = r8.o
            androidx.datastore.core.DataStoreImpl r4 = r8.n
            kotlin.jvm.internal.Ref$IntRef r5 = r8.m
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L27
            if (r1 == r7) goto L1d
            if (r1 != r6) goto L17
            kotlin.ResultKt.b(r9)
            goto L57
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r2
        L1d:
            kotlin.jvm.internal.Ref$IntRef r1 = r8.j
            java.lang.Object r7 = r8.l
            androidx.datastore.core.WriteScope r7 = (androidx.datastore.core.WriteScope) r7
            kotlin.ResultKt.b(r9)
            goto L42
        L27:
            kotlin.ResultKt.b(r9)
            java.lang.Object r9 = r8.l
            androidx.datastore.core.WriteScope r9 = (androidx.datastore.core.WriteScope) r9
            androidx.datastore.core.InterProcessCoordinator r1 = r4.g()
            r8.l = r9
            r8.j = r5
            r8.k = r7
            java.lang.Object r1 = r1.e(r8)
            if (r1 != r0) goto L3f
            goto L56
        L3f:
            r7 = r9
            r9 = r1
            r1 = r5
        L42:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r1.f = r9
            r8.l = r2
            r8.j = r2
            r8.k = r6
            java.lang.Object r9 = r7.c(r3, r8)
            if (r9 != r0) goto L57
        L56:
            return r0
        L57:
            boolean r8 = r8.p
            if (r8 == 0) goto L6f
            androidx.datastore.core.DataStoreInMemoryCache r8 = r4.h
            androidx.datastore.core.Data r9 = new androidx.datastore.core.Data
            if (r3 == 0) goto L66
            int r0 = r3.hashCode()
            goto L67
        L66:
            r0 = 0
        L67:
            int r1 = r5.f
            r9.<init>(r0, r1, r3)
            r8.b(r9)
        L6f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$writeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
