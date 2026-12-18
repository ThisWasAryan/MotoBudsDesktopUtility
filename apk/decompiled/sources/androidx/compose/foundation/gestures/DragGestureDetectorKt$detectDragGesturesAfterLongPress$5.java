package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import defpackage.j;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", l = {234, 235, 240}, m = "invokeSuspend")
@SourceDebugExtension
final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ Function2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Continuation continuation, Function0 function0, Function0 function1, Function1 function2, Function2 function3) {
        super(2, continuation);
        this.j = function2;
        this.k = function0;
        this.l = function1;
        this.m = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(continuation, this.k, this.l, this.j, this.m);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.i = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007a, B:35:0x0082, B:37:0x008f, B:39:0x009b, B:40:0x009e, B:41:0x00a1, B:42:0x00a7, B:15:0x0027, B:27:0x0055, B:29:0x0059, B:18:0x002f, B:24:0x0046, B:21:0x003b), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007a, B:35:0x0082, B:37:0x008f, B:39:0x009b, B:40:0x009e, B:41:0x00a1, B:42:0x00a7, B:15:0x0027, B:27:0x0055, B:29:0x0059, B:18:0x002f, B:24:0x0046, B:21:0x003b), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007a, B:35:0x0082, B:37:0x008f, B:39:0x009b, B:40:0x009e, B:41:0x00a1, B:42:0x00a7, B:15:0x0027, B:27:0x0055, B:29:0x0059, B:18:0x002f, B:24:0x0046, B:21:0x003b), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007a, B:35:0x0082, B:37:0x008f, B:39:0x009b, B:40:0x009e, B:41:0x00a1, B:42:0x00a7, B:15:0x0027, B:27:0x0055, B:29:0x0059, B:18:0x002f, B:24:0x0046, B:21:0x003b), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007a, B:35:0x0082, B:37:0x008f, B:39:0x009b, B:40:0x009e, B:41:0x00a1, B:42:0x00a7, B:15:0x0027, B:27:0x0055, B:29:0x0059, B:18:0x002f, B:24:0x0046, B:21:0x003b), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x009e A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        PointerInputChange pointerInputChange;
        AwaitPointerEventScope awaitPointerEventScope2;
        List list;
        int size;
        int i;
        PointerInputChange pointerInputChange2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.h;
        Function0 function0 = this.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                awaitPointerEventScope = (AwaitPointerEventScope) this.i;
                this.i = awaitPointerEventScope;
                this.h = 1;
                obj = TapGestureDetectorKt.b(awaitPointerEventScope, (2 & 1) != 0, (2 & 2) != 0 ? PointerEventPass.g : PointerEventPass.f, this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.i;
                ResultKt.b(obj);
            } else {
                if (i2 == 2) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.i;
                    ResultKt.b(obj);
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        this.j.i(new Offset(pointerInputChange.c));
                        long j = pointerInputChange.a;
                        final Function2 function2 = this.m;
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                                function2.invoke(pointerInputChange3, new Offset(PointerEventKt.f(pointerInputChange3, false)));
                                pointerInputChange3.a();
                                return Unit.a;
                            }
                        };
                        this.i = awaitPointerEventScope;
                        this.h = 3;
                        obj = DragGestureDetectorKt.f(awaitPointerEventScope, j, function1, this);
                        if (obj != coroutineSingletons) {
                            awaitPointerEventScope2 = awaitPointerEventScope;
                        }
                        return coroutineSingletons;
                    }
                    return Unit.a;
                }
                if (i2 != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                awaitPointerEventScope2 = (AwaitPointerEventScope) this.i;
                ResultKt.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                list = awaitPointerEventScope2.J().a;
                size = list.size();
                for (i = 0; i < size; i++) {
                    pointerInputChange2 = (PointerInputChange) list.get(i);
                    if (PointerEventKt.b(pointerInputChange2)) {
                        pointerInputChange2.a();
                    }
                }
                this.k.invoke();
            } else {
                function0.invoke();
            }
            return Unit.a;
            long j2 = ((PointerInputChange) obj).a;
            this.i = awaitPointerEventScope;
            this.h = 2;
            obj = DragGestureDetectorKt.b(awaitPointerEventScope, j2, this);
            if (obj != coroutineSingletons) {
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    this.j.i(new Offset(pointerInputChange.c));
                    long j3 = pointerInputChange.a;
                    final Function2 function3 = this.m;
                    Function1<PointerInputChange, Unit> function4 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                            function3.invoke(pointerInputChange3, new Offset(PointerEventKt.f(pointerInputChange3, false)));
                            pointerInputChange3.a();
                            return Unit.a;
                        }
                    };
                    this.i = awaitPointerEventScope;
                    this.h = 3;
                    obj = DragGestureDetectorKt.f(awaitPointerEventScope, j3, function4, this);
                    if (obj != coroutineSingletons) {
                        awaitPointerEventScope2 = awaitPointerEventScope;
                        if (((Boolean) obj).booleanValue()) {
                            list = awaitPointerEventScope2.J().a;
                            size = list.size();
                            while (i < size) {
                                pointerInputChange2 = (PointerInputChange) list.get(i);
                                if (PointerEventKt.b(pointerInputChange2)) {
                                    pointerInputChange2.a();
                                }
                            }
                            this.k.invoke();
                        } else {
                            function0.invoke();
                        }
                    }
                }
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (CancellationException e) {
            function0.invoke();
            throw e;
        }
    }
}
