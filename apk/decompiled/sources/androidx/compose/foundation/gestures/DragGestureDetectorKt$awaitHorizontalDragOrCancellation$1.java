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
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {878}, m = "awaitHorizontalDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 extends ContinuationImpl {
    public AwaitPointerEventScope i;
    public Ref.LongRef j;
    public /* synthetic */ Object k;
    public int l;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        this.k = obj;
        int i = (this.l | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.l = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref.LongRef longRef = this.j;
        AwaitPointerEventScope awaitPointerEventScope = this.i;
        ResultKt.b(obj);
        do {
            PointerEvent pointerEvent = (PointerEvent) obj;
            List list = pointerEvent.a;
            int size = list.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = list.get(i3);
                if (PointerId.a(((PointerInputChange) obj2).a, longRef.f)) {
                    break;
                }
                i3++;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) obj2;
            if (pointerInputChange == null) {
                pointerInputChange = null;
            } else if (PointerEventKt.c(pointerInputChange)) {
                List list2 = pointerEvent.a;
                int size2 = list2.size();
                while (true) {
                    if (i2 >= size2) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list2.get(i2);
                    if (((PointerInputChange) obj3).d) {
                        break;
                    }
                    i2++;
                }
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj3;
                if (pointerInputChange2 != null) {
                    longRef.f = pointerInputChange2.a;
                    this.i = awaitPointerEventScope;
                    this.j = longRef;
                    this.l = 1;
                    obj = awaitPointerEventScope.G(PointerEventPass.g, this);
                }
            } else {
                if (Offset.d(PointerEventKt.f(pointerInputChange, true)) != 0.0f) {
                }
                this.i = awaitPointerEventScope;
                this.j = longRef;
                this.l = 1;
                obj = awaitPointerEventScope.G(PointerEventPass.g, this);
            }
            if (pointerInputChange == null || pointerInputChange.b()) {
                return null;
            }
            return pointerInputChange;
        } while (obj != coroutineSingletons);
        return coroutineSingletons;
    }
}
