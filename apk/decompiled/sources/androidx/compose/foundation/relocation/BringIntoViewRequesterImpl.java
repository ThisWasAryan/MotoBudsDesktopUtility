package androidx.compose.foundation.relocation;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationApi
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterImpl;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class BringIntoViewRequesterImpl implements BringIntoViewRequester {
    public final MutableVector a = new MutableVector(new BringIntoViewRequesterNode[16]);

    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        if (r11 >= r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (r6 != r1) goto L32;
     */
    @Override // androidx.compose.foundation.relocation.BringIntoViewRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(final androidx.compose.ui.geometry.Rect r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.o
            r3 = 0
            kotlin.Unit r4 = kotlin.Unit.a
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L34
            int r11 = r0.l
            int r12 = r0.k
            java.lang.Object[] r2 = r0.j
            androidx.compose.ui.geometry.Rect r6 = r0.i
            kotlin.ResultKt.b(r13)
            r13 = r12
            r12 = r6
            goto L86
        L34:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r3
        L3a:
            kotlin.ResultKt.b(r13)
            androidx.compose.runtime.collection.MutableVector r11 = r11.a
            int r13 = r11.h
            if (r13 <= 0) goto L89
            java.lang.Object[] r11 = r11.f
            r2 = 0
            r10 = r2
            r2 = r11
            r11 = r10
        L49:
            r6 = r2[r11]
            androidx.compose.foundation.relocation.BringIntoViewRequesterNode r6 = (androidx.compose.foundation.relocation.BringIntoViewRequesterNode) r6
            r0.i = r12
            r0.j = r2
            r0.k = r13
            r0.l = r11
            r0.o = r5
            r6.getClass()
            androidx.compose.ui.modifier.ProvidableModifierLocal r7 = androidx.compose.foundation.relocation.BringIntoViewKt.a
            java.lang.Object r7 = r6.k(r7)
            androidx.compose.foundation.relocation.BringIntoViewParent r7 = (androidx.compose.foundation.relocation.BringIntoViewParent) r7
            if (r7 != 0) goto L66
            androidx.compose.foundation.relocation.BringIntoViewParent r7 = r6.s
        L66:
            androidx.compose.ui.layout.LayoutCoordinates r8 = r6.t
            if (r8 == 0) goto L71
            boolean r9 = r8.p()
            if (r9 == 0) goto L71
            goto L72
        L71:
            r8 = r3
        L72:
            if (r8 != 0) goto L76
        L74:
            r6 = r4
            goto L83
        L76:
            androidx.compose.foundation.relocation.BringIntoViewRequesterNode$bringIntoView$2 r9 = new androidx.compose.foundation.relocation.BringIntoViewRequesterNode$bringIntoView$2
            r9.<init>()
            java.lang.Object r6 = r7.T(r8, r9, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            if (r6 != r7) goto L74
        L83:
            if (r6 != r1) goto L86
            return r1
        L86:
            int r11 = r11 + r5
            if (r11 < r13) goto L49
        L89:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.a(androidx.compose.ui.geometry.Rect, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
