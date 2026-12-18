package androidx.compose.foundation.gestures;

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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {878}, m = "drag-VnAYq1g")
@SourceDebugExtension
final class DragGestureDetectorKt$drag$2 extends ContinuationImpl {
    public AwaitPointerEventScope i;
    public Function1 j;
    public Function1 k;
    public Function1 l;
    public AwaitPointerEventScope m;
    public Ref.LongRef n;
    public /* synthetic */ Object o;
    public int p;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        PointerInputChange pointerInputChange;
        Object obj2;
        Object obj3;
        Object objG = obj;
        this.o = objG;
        int i = (this.p | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.p = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(objG);
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref.LongRef longRef = this.n;
        AwaitPointerEventScope awaitPointerEventScope2 = this.m;
        Function1 function1 = this.l;
        Function1 function2 = this.k;
        Function1 function3 = this.j;
        AwaitPointerEventScope awaitPointerEventScope3 = this.i;
        ResultKt.b(objG);
        do {
            PointerEvent pointerEvent = (PointerEvent) objG;
            List list = pointerEvent.a;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    awaitPointerEventScope = awaitPointerEventScope2;
                    pointerInputChange = null;
                    obj2 = null;
                    break;
                }
                obj2 = list.get(i2);
                pointerInputChange = null;
                int i3 = i2;
                awaitPointerEventScope = awaitPointerEventScope2;
                if (PointerId.a(((PointerInputChange) obj2).a, longRef.f)) {
                    break;
                }
                i2 = i3 + 1;
                awaitPointerEventScope2 = awaitPointerEventScope;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
            if (pointerInputChange2 == null) {
                pointerInputChange2 = pointerInputChange;
            } else {
                if (PointerEventKt.c(pointerInputChange2)) {
                    List list2 = pointerEvent.a;
                    int size2 = list2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            obj3 = pointerInputChange;
                            break;
                        }
                        obj3 = list2.get(i4);
                        if (((PointerInputChange) obj3).d) {
                            break;
                        }
                        i4++;
                    }
                    PointerInputChange pointerInputChange3 = (PointerInputChange) obj3;
                    if (pointerInputChange3 != null) {
                        longRef.f = pointerInputChange3.a;
                        awaitPointerEventScope2 = awaitPointerEventScope;
                    }
                } else if (!((Boolean) function2.i(pointerInputChange2)).booleanValue()) {
                    awaitPointerEventScope2 = awaitPointerEventScope;
                }
                this.i = awaitPointerEventScope3;
                this.j = function3;
                this.k = function2;
                this.l = function1;
                this.m = awaitPointerEventScope2;
                this.n = longRef;
                this.p = 1;
                objG = awaitPointerEventScope2.G(PointerEventPass.g, this);
            }
            if (pointerInputChange2 == null || ((Boolean) function1.i(pointerInputChange2)).booleanValue()) {
                return pointerInputChange;
            }
            if (PointerEventKt.c(pointerInputChange2)) {
                return pointerInputChange2;
            }
            function3.i(pointerInputChange2);
            long j = pointerInputChange2.a;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.f = j;
            longRef = longRef2;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            this.i = awaitPointerEventScope3;
            this.j = function3;
            this.k = function2;
            this.l = function1;
            this.m = awaitPointerEventScope2;
            this.n = longRef;
            this.p = 1;
            objG = awaitPointerEventScope2.G(PointerEventPass.g, this);
        } while (objG != coroutineSingletons);
        return coroutineSingletons;
    }
}
