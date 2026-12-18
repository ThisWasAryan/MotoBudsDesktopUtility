package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
final class DataStoreImpl$readDataOrHandleCorruption$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public Serializable j;
    public int k;
    public final /* synthetic */ Ref.ObjectRef l;
    public final /* synthetic */ DataStoreImpl m;
    public final /* synthetic */ Ref.IntRef n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$3(Ref.ObjectRef objectRef, DataStoreImpl dataStoreImpl, Ref.IntRef intRef, Continuation continuation) {
        super(1, continuation);
        this.l = objectRef;
        this.m = dataStoreImpl;
        this.n = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DataStoreImpl$readDataOrHandleCorruption$3(this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return ((DataStoreImpl$readDataOrHandleCorruption$3) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r9 == r0) goto L29;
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
            kotlin.jvm.internal.Ref$IntRef r2 = r8.n
            kotlin.jvm.internal.Ref$ObjectRef r3 = r8.l
            r4 = 3
            r5 = 2
            androidx.datastore.core.DataStoreImpl r6 = r8.m
            r7 = 1
            if (r1 == 0) goto L35
            if (r1 == r7) goto L2d
            if (r1 == r5) goto L25
            if (r1 != r4) goto L1e
            java.io.Serializable r8 = r8.j
            r2 = r8
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            kotlin.ResultKt.b(r9)
            goto L6c
        L1e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            r8 = 0
            return r8
        L25:
            java.io.Serializable r1 = r8.j
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
            kotlin.ResultKt.b(r9)     // Catch: androidx.datastore.core.CorruptionException -> L5f
            goto L56
        L2d:
            java.io.Serializable r1 = r8.j
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.b(r9)     // Catch: androidx.datastore.core.CorruptionException -> L5f
            goto L44
        L35:
            kotlin.ResultKt.b(r9)
            r8.j = r3     // Catch: androidx.datastore.core.CorruptionException -> L5f
            r8.k = r7     // Catch: androidx.datastore.core.CorruptionException -> L5f
            java.lang.Object r9 = r6.i(r8)     // Catch: androidx.datastore.core.CorruptionException -> L5f
            if (r9 != r0) goto L43
            goto L6b
        L43:
            r1 = r3
        L44:
            r1.f = r9     // Catch: androidx.datastore.core.CorruptionException -> L5f
            androidx.datastore.core.InterProcessCoordinator r9 = r6.g()     // Catch: androidx.datastore.core.CorruptionException -> L5f
            r8.j = r2     // Catch: androidx.datastore.core.CorruptionException -> L5f
            r8.k = r5     // Catch: androidx.datastore.core.CorruptionException -> L5f
            java.lang.Object r9 = r9.b(r8)     // Catch: androidx.datastore.core.CorruptionException -> L5f
            if (r9 != r0) goto L55
            goto L6b
        L55:
            r1 = r2
        L56:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: androidx.datastore.core.CorruptionException -> L5f
            int r9 = r9.intValue()     // Catch: androidx.datastore.core.CorruptionException -> L5f
            r1.f = r9     // Catch: androidx.datastore.core.CorruptionException -> L5f
            goto L74
        L5f:
            java.lang.Object r9 = r3.f
            r8.j = r2
            r8.k = r4
            java.lang.Object r9 = r6.j(r9, r7, r8)
            if (r9 != r0) goto L6c
        L6b:
            return r0
        L6c:
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r2.f = r8
        L74:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
