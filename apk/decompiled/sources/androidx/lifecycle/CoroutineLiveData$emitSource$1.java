package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {219, 220}, m = "emitSource$lifecycle_livedata_release")
final class CoroutineLiveData$emitSource$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ CoroutineLiveData j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineLiveData$emitSource$1(CoroutineLiveData coroutineLiveData, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = coroutineLiveData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (r0 == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            r6.i = r7
            int r7 = r6.k
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.k = r7
            androidx.lifecycle.CoroutineLiveData r7 = r6.j
            r7.getClass()
            int r1 = r6.k
            r2 = r1 & r0
            if (r2 == 0) goto L18
            int r1 = r1 - r0
            r6.k = r1
            goto L1e
        L18:
            androidx.lifecycle.CoroutineLiveData$emitSource$1 r0 = new androidx.lifecycle.CoroutineLiveData$emitSource$1
            r0.<init>(r7, r6)
            r6 = r0
        L1e:
            java.lang.Object r0 = r6.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r6.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            kotlin.ResultKt.b(r0)
            goto L5d
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L37:
            kotlin.ResultKt.b(r0)
            goto L47
        L3b:
            kotlin.ResultKt.b(r0)
            r6.k = r5
            java.lang.Object r0 = r7.m(r6)
            if (r0 != r1) goto L47
            goto L5c
        L47:
            r6.k = r4
            kotlinx.coroutines.scheduling.DefaultScheduler r0 = kotlinx.coroutines.Dispatchers.a
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.internal.MainDispatcherLoader.a
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.T0()
            androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2 r2 = new androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2
            r2.<init>(r7, r3, r3)
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.f(r0, r2, r6)
            if (r0 != r1) goto L5d
        L5c:
            return r1
        L5d:
            androidx.lifecycle.EmittedSource r0 = (androidx.lifecycle.EmittedSource) r0
            r7.n = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData$emitSource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
