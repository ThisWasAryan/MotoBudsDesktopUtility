package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {884}, m = "verticalDrag-jO51t88")
final class DragGestureDetectorKt$verticalDrag$1 extends ContinuationImpl {
    public Function1 i;
    public AwaitPointerEventScope j;
    public AwaitPointerEventScope k;
    public Ref.LongRef l;
    public /* synthetic */ Object m;
    public int n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        DragGestureDetectorKt$verticalDrag$1 dragGestureDetectorKt$verticalDrag$1 = this;
        dragGestureDetectorKt$verticalDrag$1.m = obj;
        int i = dragGestureDetectorKt$verticalDrag$1.n | Integer.MIN_VALUE;
        dragGestureDetectorKt$verticalDrag$1.n = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            dragGestureDetectorKt$verticalDrag$1.n = i - Integer.MIN_VALUE;
        } else {
            dragGestureDetectorKt$verticalDrag$1 = new DragGestureDetectorKt$verticalDrag$1(dragGestureDetectorKt$verticalDrag$1);
        }
        Object objG = dragGestureDetectorKt$verticalDrag$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dragGestureDetectorKt$verticalDrag$1.n;
        PointerInputChange pointerInputChange = null;
        if (i2 == 0) {
            ResultKt.b(objG);
            throw null;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref.LongRef longRef = dragGestureDetectorKt$verticalDrag$1.l;
        AwaitPointerEventScope awaitPointerEventScope = dragGestureDetectorKt$verticalDrag$1.k;
        AwaitPointerEventScope awaitPointerEventScope2 = dragGestureDetectorKt$verticalDrag$1.j;
        Function1 function1 = dragGestureDetectorKt$verticalDrag$1.i;
        ResultKt.b(objG);
        do {
            PointerEvent pointerEvent = (PointerEvent) objG;
            List list = pointerEvent.a;
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = list.get(i3);
                int i4 = i3;
                if (PointerId.a(((PointerInputChange) obj2).a, longRef.f)) {
                    break;
                }
                i3 = i4 + 1;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
            if (pointerInputChange2 == null) {
                pointerInputChange2 = null;
            } else {
                if (PointerEventKt.c(pointerInputChange2)) {
                    List list2 = pointerEvent.a;
                    int size2 = list2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size2) {
                            obj3 = null;
                            break;
                        }
                        obj3 = list2.get(i5);
                        if (((PointerInputChange) obj3).d) {
                            break;
                        }
                        i5++;
                    }
                    PointerInputChange pointerInputChange3 = (PointerInputChange) obj3;
                    if (pointerInputChange3 != null) {
                        longRef.f = pointerInputChange3.a;
                    }
                } else if (Offset.e(PointerEventKt.f(pointerInputChange2, true)) != 0.0f) {
                }
                dragGestureDetectorKt$verticalDrag$1.i = function1;
                dragGestureDetectorKt$verticalDrag$1.j = awaitPointerEventScope2;
                dragGestureDetectorKt$verticalDrag$1.k = awaitPointerEventScope;
                dragGestureDetectorKt$verticalDrag$1.l = longRef;
                dragGestureDetectorKt$verticalDrag$1.n = 1;
                objG = awaitPointerEventScope.G(PointerEventPass.g, dragGestureDetectorKt$verticalDrag$1);
            }
            if (pointerInputChange2 != null && !pointerInputChange2.b()) {
                if (PointerEventKt.c(pointerInputChange2)) {
                    pointerInputChange = pointerInputChange2;
                } else {
                    function1.i(pointerInputChange2);
                    long j = pointerInputChange2.a;
                    Ref.LongRef longRef2 = new Ref.LongRef();
                    longRef2.f = j;
                    longRef = longRef2;
                    awaitPointerEventScope = awaitPointerEventScope2;
                    dragGestureDetectorKt$verticalDrag$1.i = function1;
                    dragGestureDetectorKt$verticalDrag$1.j = awaitPointerEventScope2;
                    dragGestureDetectorKt$verticalDrag$1.k = awaitPointerEventScope;
                    dragGestureDetectorKt$verticalDrag$1.l = longRef;
                    dragGestureDetectorKt$verticalDrag$1.n = 1;
                    objG = awaitPointerEventScope.G(PointerEventPass.g, dragGestureDetectorKt$verticalDrag$1);
                }
            }
            return Boolean.valueOf(pointerInputChange != null);
        } while (objG != coroutineSingletons);
        return coroutineSingletons;
    }
}
