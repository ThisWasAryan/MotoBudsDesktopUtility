package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.ViewConfiguration;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DragGestureDetectorKt {
    public static final DragGestureDetectorKt$HorizontalPointerDirectionConfig$1 a = new DragGestureDetectorKt$HorizontalPointerDirectionConfig$1();
    public static final DragGestureDetectorKt$VerticalPointerDirectionConfig$1 b = new DragGestureDetectorKt$VerticalPointerDirectionConfig$1();
    public static final DragGestureDetectorKt$BidirectionalPointerDirectionConfig$1 c = new DragGestureDetectorKt$BidirectionalPointerDirectionConfig$1();
    public static final float d = 0.0069444445f;

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[LOOP:0: B:23:0x0071->B:27:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0089 A[EDGE_INSN: B:54:0x0089->B:29:0x0089 BREAK  A[LOOP:0: B:23:0x0071->B:27:0x0085], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0062 -> B:22:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.AwaitPointerEventScope r17, long r18, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.a(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(AwaitPointerEventScope awaitPointerEventScope, long j, BaseContinuationImpl baseContinuationImpl) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 dragGestureDetectorKt$awaitLongPressOrCancellation$1;
        Object obj;
        PointerInputChange pointerInputChange;
        Ref.ObjectRef objectRef;
        if (baseContinuationImpl instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) baseContinuationImpl;
            int i = dragGestureDetectorKt$awaitLongPressOrCancellation$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1.l = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(baseContinuationImpl);
            }
        } else {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(baseContinuationImpl);
        }
        Object obj2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.k;
        Object obj3 = CoroutineSingletons.f;
        int i2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.l;
        if (i2 == 0) {
            ResultKt.b(obj2);
            if (!g(awaitPointerEventScope.J(), j)) {
                List list = awaitPointerEventScope.J().a;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    if (PointerId.a(((PointerInputChange) obj).a, j)) {
                        break;
                    }
                    i3++;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef3.f = pointerInputChange;
                    long jB = awaitPointerEventScope.getViewConfiguration().b();
                    try {
                        Function2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(objectRef3, objectRef2, null);
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.i = pointerInputChange;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.j = objectRef2;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.l = 1;
                        if (awaitPointerEventScope.m0(jB, dragGestureDetectorKt$awaitLongPressOrCancellation$2, dragGestureDetectorKt$awaitLongPressOrCancellation$1) == obj3) {
                            return obj3;
                        }
                    } catch (PointerEventTimeoutCancellationException unused) {
                        objectRef = objectRef2;
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        objectRef = dragGestureDetectorKt$awaitLongPressOrCancellation$1.j;
        pointerInputChange = dragGestureDetectorKt$awaitLongPressOrCancellation$1.i;
        try {
            ResultKt.b(obj2);
            return null;
        } catch (PointerEventTimeoutCancellationException unused2) {
        }
        PointerInputChange pointerInputChange2 = (PointerInputChange) objectRef.f;
        return pointerInputChange2 == null ? pointerInputChange : pointerInputChange2;
    }

    public static final Object c(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function2, Function2 function3, ContinuationImpl continuationImpl) {
        Object objB = ForEachGestureKt.b(pointerInputScope, new DragGestureDetectorKt$detectDragGestures$5(null, function2, function0, function1, function3), continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object e(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation) {
        Object objB = ForEachGestureKt.b(pointerInputScope, new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(null, function0, function2, function1, function3), continuation);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(androidx.compose.ui.input.pointer.AwaitPointerEventScope r4, long r5, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            kotlin.jvm.functions.Function1 r4 = r0.j
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = r0.i
            kotlin.ResultKt.b(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.b(r8)
        L37:
            r0.i = r4
            r0.j = r7
            r0.l = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L44
            return r1
        L44:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.c(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.i(r8)
            long r5 = r8.a
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.f(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final boolean g(PointerEvent pointerEvent, long j) {
        Object obj;
        List list = pointerEvent.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (PointerId.a(((PointerInputChange) obj).a, j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null && pointerInputChange.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float h(ViewConfiguration viewConfiguration, int i) {
        return i == 2 ? viewConfiguration.e() * d : viewConfiguration.e();
    }
}
