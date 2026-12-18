package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SelectionGesturesKt {
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[LOOP:0: B:19:0x0049->B:23:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.AwaitPointerEventScope r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = r0.i
            kotlin.ResultKt.b(r8)
            goto L40
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            r7 = 0
            return r7
        L30:
            kotlin.ResultKt.b(r8)
        L33:
            r0.i = r7
            r0.k = r3
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.g
            java.lang.Object r8 = r7.G(r8, r0)
            if (r8 != r1) goto L40
            return r1
        L40:
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
            java.util.List r2 = r8.a
            int r4 = r2.size()
            r5 = 0
        L49:
            if (r5 >= r4) goto L5b
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = androidx.compose.ui.input.pointer.PointerEventKt.a(r6)
            if (r6 != 0) goto L58
            goto L33
        L58:
            int r5 = r5 + 1
            goto L49
        L5b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.a(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(AwaitPointerEventScope awaitPointerEventScope, final MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, PointerEvent pointerEvent, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$1;
        final SelectionAdjustment selectionAdjustment;
        List list;
        int size;
        PointerInputChange pointerInputChange;
        if (baseContinuationImpl instanceof SelectionGesturesKt$mouseSelection$1) {
            selectionGesturesKt$mouseSelection$1 = (SelectionGesturesKt$mouseSelection$1) baseContinuationImpl;
            int i = selectionGesturesKt$mouseSelection$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelection$1.l = i - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
            }
        } else {
            selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
        }
        Object objF = selectionGesturesKt$mouseSelection$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = selectionGesturesKt$mouseSelection$1.l;
        int i3 = 0;
        if (i2 == 0) {
            ResultKt.b(objF);
            PointerInputChange pointerInputChange2 = clicksCounter.c;
            PointerInputChange pointerInputChange3 = (PointerInputChange) pointerEvent.a.get(0);
            if (pointerInputChange2 == null || pointerInputChange3.b - pointerInputChange2.b >= clicksCounter.a.a() || Offset.c(Offset.f(pointerInputChange3.c, pointerInputChange2.c)) >= 100.0d) {
                clicksCounter.b = 1;
            } else {
                clicksCounter.b++;
            }
            clicksCounter.c = pointerInputChange3;
            PointerInputChange pointerInputChange4 = (PointerInputChange) pointerEvent.a.get(0);
            int i4 = clicksCounter.b;
            if (i4 != 1) {
                selectionAdjustment = i4 != 2 ? SelectionAdjustment.Companion.d : SelectionAdjustment.Companion.c;
            } else {
                selectionAdjustment = SelectionAdjustment.Companion.a;
            }
            if (mouseSelectionObserver.a(pointerInputChange4.c, selectionAdjustment)) {
                long j = pointerInputChange4.a;
                Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        PointerInputChange pointerInputChange5 = (PointerInputChange) obj;
                        if (mouseSelectionObserver.c(pointerInputChange5.c, selectionAdjustment)) {
                            pointerInputChange5.a();
                        }
                        return Unit.a;
                    }
                };
                selectionGesturesKt$mouseSelection$1.i = awaitPointerEventScope;
                selectionGesturesKt$mouseSelection$1.j = mouseSelectionObserver;
                selectionGesturesKt$mouseSelection$1.l = 2;
                objF = DragGestureDetectorKt.f(awaitPointerEventScope, j, function1, selectionGesturesKt$mouseSelection$1);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (((Boolean) objF).booleanValue()) {
                    list = awaitPointerEventScope.J().a;
                    size = list.size();
                    while (i3 < size) {
                        pointerInputChange = (PointerInputChange) list.get(i3);
                        if (PointerEventKt.b(pointerInputChange)) {
                            pointerInputChange.a();
                        }
                        i3++;
                    }
                }
                mouseSelectionObserver.b();
            }
        } else if (i2 == 1) {
            MouseSelectionObserver mouseSelectionObserver2 = selectionGesturesKt$mouseSelection$1.j;
            AwaitPointerEventScope awaitPointerEventScope2 = selectionGesturesKt$mouseSelection$1.i;
            ResultKt.b(objF);
            if (((Boolean) objF).booleanValue()) {
                List list2 = awaitPointerEventScope2.J().a;
                int size2 = list2.size();
                while (i3 < size2) {
                    PointerInputChange pointerInputChange5 = (PointerInputChange) list2.get(i3);
                    if (PointerEventKt.b(pointerInputChange5)) {
                        pointerInputChange5.a();
                    }
                    i3++;
                }
            }
            mouseSelectionObserver2.b();
        } else {
            if (i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mouseSelectionObserver = selectionGesturesKt$mouseSelection$1.j;
            awaitPointerEventScope = selectionGesturesKt$mouseSelection$1.i;
            ResultKt.b(objF);
            if (((Boolean) objF).booleanValue()) {
                list = awaitPointerEventScope.J().a;
                size = list.size();
                while (i3 < size) {
                    pointerInputChange = (PointerInputChange) list.get(i3);
                    if (PointerEventKt.b(pointerInputChange)) {
                        pointerInputChange.a();
                    }
                    i3++;
                }
            }
            mouseSelectionObserver.b();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r13 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(androidx.compose.ui.input.pointer.AwaitPointerEventScope r10, final androidx.compose.foundation.text.TextDragObserver r11, androidx.compose.ui.input.pointer.PointerEvent r12, kotlin.coroutines.jvm.internal.BaseContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.c(androidx.compose.ui.input.pointer.AwaitPointerEventScope, androidx.compose.foundation.text.TextDragObserver, androidx.compose.ui.input.pointer.PointerEvent, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final boolean d(PointerEvent pointerEvent) {
        List list = pointerEvent.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((PointerInputChange) list.get(i)).i != 2) {
                return false;
            }
        }
        return true;
    }

    public static final Modifier e(Modifier modifier, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(mouseSelectionObserver, textDragObserver, null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.a;
        return modifier.K(new SuspendPointerInputElement(mouseSelectionObserver, textDragObserver, null, selectionGesturesKt$selectionGestureInput$1, 4));
    }

    public static final Modifier f(Modifier modifier, Function1 function1) {
        return SuspendingPointerInputFilterKt.a(modifier, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1(null, function1));
    }
}
