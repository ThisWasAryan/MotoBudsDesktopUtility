package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", l = {32, 38}, m = "invokeSuspend")
@SourceDebugExtension
final class PressDownGestureKt$detectPressDownGesture$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    public PointerInputChange h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ TapOnPosition k;
    public final /* synthetic */ Function0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PressDownGestureKt$detectPressDownGesture$2(TapOnPosition tapOnPosition, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.k = tapOnPosition;
        this.l = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PressDownGestureKt$detectPressDownGesture$2 pressDownGestureKt$detectPressDownGesture$2 = new PressDownGestureKt$detectPressDownGesture$2(this.k, this.l, continuation);
        pressDownGestureKt$detectPressDownGesture$2.j = obj;
        return pressDownGestureKt$detectPressDownGesture$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PressDownGestureKt$detectPressDownGesture$2) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r12 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r12 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:25:0x0082). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r11.i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            androidx.compose.ui.input.pointer.PointerInputChange r1 = r11.h
            java.lang.Object r3 = r11.j
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
            kotlin.ResultKt.b(r12)
            goto L82
        L16:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L1d:
            java.lang.Object r1 = r11.j
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.b(r12)
            goto L38
        L25:
            kotlin.ResultKt.b(r12)
            java.lang.Object r12 = r11.j
            r1 = r12
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            r11.j = r1
            r11.i = r3
            java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.c(r1, r11, r2)
            if (r12 != r0) goto L38
            goto L81
        L38:
            androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
            long r3 = r12.c
            androidx.compose.foundation.text2.input.internal.selection.TapOnPosition r3 = r11.k
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2$1 r3 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2.AnonymousClass2.AnonymousClass1) r3
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r4 = r3.a
            androidx.compose.ui.layout.LayoutCoordinates r5 = r4.p()
            if (r5 == 0) goto L51
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.foundation.text.selection.SelectionManagerKt.c(r5)
            long r5 = r5.f()
            goto L53
        L51:
            long r5 = androidx.compose.ui.geometry.Offset.d
        L53:
            androidx.compose.runtime.ParcelableSnapshotMutableState r7 = r4.k
            androidx.compose.ui.geometry.Offset r8 = new androidx.compose.ui.geometry.Offset
            r8.<init>(r5)
            r7.setValue(r8)
            boolean r3 = r3.b
            if (r3 == 0) goto L64
            androidx.compose.foundation.text.Handle r5 = androidx.compose.foundation.text.Handle.g
            goto L66
        L64:
            androidx.compose.foundation.text.Handle r5 = androidx.compose.foundation.text.Handle.h
        L66:
            long r6 = r4.o(r3)
            long r6 = androidx.compose.foundation.text.selection.SelectionHandlesKt.a(r6)
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.e(r4, r5, r6)
            r3 = r1
            r1 = r12
        L73:
            r11.j = r3
            r11.h = r1
            r11.i = r2
            androidx.compose.ui.input.pointer.PointerEventPass r12 = androidx.compose.ui.input.pointer.PointerEventPass.g
            java.lang.Object r12 = r3.G(r12, r11)
            if (r12 != r0) goto L82
        L81:
            return r0
        L82:
            androidx.compose.ui.input.pointer.PointerEvent r12 = (androidx.compose.ui.input.pointer.PointerEvent) r12
            java.util.List r12 = r12.a
            int r4 = r12.size()
            r5 = 0
        L8b:
            if (r5 >= r4) goto La5
            java.lang.Object r6 = r12.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            long r7 = r6.a
            long r9 = r1.a
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.a(r7, r9)
            if (r7 == 0) goto La2
            boolean r6 = r6.d
            if (r6 == 0) goto La2
            goto L73
        La2:
            int r5 = r5 + 1
            goto L8b
        La5:
            kotlin.jvm.functions.Function0 r11 = r11.l
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2$2 r11 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2.AnonymousClass2.C00352) r11
            r11.invoke()
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
