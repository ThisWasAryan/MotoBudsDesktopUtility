package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.datastore.core.MultiProcessCoordinator$Companion", f = "MultiProcessCoordinator.android.kt", l = {182}, m = "getExclusiveFileLockWithRetryIfDeadlock")
final class MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 extends ContinuationImpl {
    public FileOutputStream i;
    public long j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Can't wrap try/catch for region: R(3:31|16|17) */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        r12.i = r2;
        r12.j = r4;
        r12.l = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (kotlinx.coroutines.DelayKt.b(r4, r12) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0074 -> B:26:0x0077). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.io.IOException {
        /*
            r12 = this;
            r12.k = r13
            int r13 = r12.l
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = r13 | r0
            r12.l = r13
            boolean r13 = r12 instanceof androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1
            if (r13 == 0) goto L17
            int r13 = r12.l
            r1 = r13 & r0
            if (r1 == 0) goto L17
            int r13 = r13 - r0
            r12.l = r13
            goto L1d
        L17:
            androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 r13 = new androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1
            r13.<init>(r12)
            r12 = r13
        L1d:
            java.lang.Object r13 = r12.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r0 = r12.l
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 != r3) goto L32
            long r4 = r12.j
            java.io.FileOutputStream r0 = r12.i
            kotlin.ResultKt.b(r13)
            r2 = r0
            goto L77
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            goto L90
        L38:
            kotlin.ResultKt.b(r13)
            r4 = 10
        L3d:
            r6 = 60000(0xea60, double:2.9644E-319)
            int r13 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r13 > 0) goto L7c
            java.nio.channels.FileChannel r6 = r2.getChannel()     // Catch: java.io.IOException -> L59
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r13 = r6.lock(r7, r9, r11)     // Catch: java.io.IOException -> L59
            r13.getClass()     // Catch: java.io.IOException -> L59
            r1 = r13
            goto L8f
        L59:
            r0 = move-exception
            r13 = r0
            java.lang.String r0 = r13.getMessage()
            if (r0 == 0) goto L7b
            java.lang.String r6 = "Resource deadlock would occur"
            r7 = 0
            boolean r0 = kotlin.text.StringsKt.m(r0, r6, r7)
            if (r0 != r3) goto L7b
            r12.i = r2
            r12.j = r4
            r12.l = r3
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.b(r4, r12)
            if (r13 != r1) goto L77
            goto L8f
        L77:
            r6 = 2
            long r4 = r4 * r6
            goto L3d
        L7b:
            throw r13
        L7c:
            java.nio.channels.FileChannel r6 = r2.getChannel()
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r1 = r6.lock(r7, r9, r11)
            r1.getClass()
        L8f:
            r2 = r1
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
