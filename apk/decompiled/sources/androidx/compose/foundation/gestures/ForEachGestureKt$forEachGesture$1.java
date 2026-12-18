package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", l = {WindowInsetsSides.e, 51, 56}, m = "forEachGesture")
final class ForEachGestureKt$forEachGesture$1 extends ContinuationImpl {
    public PointerInputScope i;
    public Function2 j;
    public CoroutineContext k;
    public /* synthetic */ Object l;
    public int m;

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v9, types: [kotlin.coroutines.CoroutineContext] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            r11.l = r12
            int r0 = r11.m
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r11.m = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            kotlin.Unit r2 = kotlin.Unit.a
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L43
            if (r0 == r6) goto L39
            if (r0 == r5) goto L2a
            if (r0 != r4) goto L24
            kotlin.coroutines.CoroutineContext r0 = r11.k
            kotlin.jvm.functions.Function2 r7 = r11.j
            androidx.compose.ui.input.pointer.PointerInputScope r8 = r11.i
            kotlin.ResultKt.b(r12)
            goto L33
        L24:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r3
        L2a:
            kotlin.coroutines.CoroutineContext r0 = r11.k
            kotlin.jvm.functions.Function2 r7 = r11.j
            androidx.compose.ui.input.pointer.PointerInputScope r8 = r11.i
            kotlin.ResultKt.b(r12)     // Catch: java.util.concurrent.CancellationException -> L37
        L33:
            r12 = r0
            r0 = r7
            r7 = r8
            goto L4c
        L37:
            r12 = move-exception
            goto L84
        L39:
            kotlin.coroutines.CoroutineContext r0 = r11.k
            kotlin.jvm.functions.Function2 r7 = r11.j
            androidx.compose.ui.input.pointer.PointerInputScope r8 = r11.i
            kotlin.ResultKt.b(r12)     // Catch: java.util.concurrent.CancellationException -> L37
            goto L64
        L43:
            kotlin.ResultKt.b(r12)
            kotlin.coroutines.CoroutineContext r12 = r11.getJ()
            r0 = r3
            r7 = r0
        L4c:
            boolean r8 = kotlinx.coroutines.JobKt.i(r12)
            if (r8 == 0) goto La5
            r11.i = r7     // Catch: java.util.concurrent.CancellationException -> L7e
            r11.j = r0     // Catch: java.util.concurrent.CancellationException -> L7e
            r11.k = r12     // Catch: java.util.concurrent.CancellationException -> L7e
            r11.m = r6     // Catch: java.util.concurrent.CancellationException -> L7e
            java.lang.Object r8 = r0.invoke(r7, r11)     // Catch: java.util.concurrent.CancellationException -> L7e
            if (r8 != r1) goto L61
            goto La6
        L61:
            r8 = r7
            r7 = r0
            r0 = r12
        L64:
            r11.i = r8     // Catch: java.util.concurrent.CancellationException -> L37
            r11.j = r7     // Catch: java.util.concurrent.CancellationException -> L37
            r11.k = r0     // Catch: java.util.concurrent.CancellationException -> L37
            r11.m = r5     // Catch: java.util.concurrent.CancellationException -> L37
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2 r12 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2     // Catch: java.util.concurrent.CancellationException -> L37
            r12.<init>(r5, r3)     // Catch: java.util.concurrent.CancellationException -> L37
            java.lang.Object r12 = r8.f0(r12, r11)     // Catch: java.util.concurrent.CancellationException -> L37
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.f     // Catch: java.util.concurrent.CancellationException -> L37
            if (r12 != r9) goto L7a
            goto L7b
        L7a:
            r12 = r2
        L7b:
            if (r12 != r1) goto L33
            goto La6
        L7e:
            r8 = move-exception
            r10 = r0
            r0 = r12
            r12 = r8
            r8 = r7
            r7 = r10
        L84:
            boolean r9 = kotlinx.coroutines.JobKt.i(r0)
            if (r9 == 0) goto La4
            r11.i = r8
            r11.j = r7
            r11.k = r0
            r11.m = r4
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2 r12 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2
            r12.<init>(r5, r3)
            java.lang.Object r12 = r8.f0(r12, r11)
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            if (r12 != r9) goto La0
            goto La1
        La0:
            r12 = r2
        La1:
            if (r12 != r1) goto L33
            goto La6
        La4:
            throw r12
        La5:
            r1 = r2
        La6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ForEachGestureKt$forEachGesture$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
