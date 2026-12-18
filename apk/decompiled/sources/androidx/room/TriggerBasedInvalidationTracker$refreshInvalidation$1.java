package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {372}, m = "refreshInvalidation$room_runtime")
final class TriggerBasedInvalidationTracker$refreshInvalidation$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ TriggerBasedInvalidationTracker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$refreshInvalidation$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = triggerBasedInvalidationTracker;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            r3.i = r4
            int r4 = r3.k
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.k = r4
            androidx.room.TriggerBasedInvalidationTracker r4 = r3.j
            r4.getClass()
            int r1 = r3.k
            r2 = r1 & r0
            if (r2 == 0) goto L18
            int r1 = r1 - r0
            r3.k = r1
            goto L1e
        L18:
            androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1 r0 = new androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1
            r0.<init>(r4, r3)
            r3 = r0
        L1e:
            java.lang.Object r0 = r3.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r3.k
            r1 = 0
            if (r3 == 0) goto L39
            r4 = 1
            if (r3 != r4) goto L31
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L30
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L30
            throw r1     // Catch: java.lang.Throwable -> L30
        L30:
            throw r1
        L31:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L39:
            kotlin.ResultKt.b(r0)
            r4.g(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$refreshInvalidation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
