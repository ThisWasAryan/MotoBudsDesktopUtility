package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/MouseWheelScrollNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class MouseWheelScrollNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {
    public final ScrollingLogic u;
    public ScrollConfig v;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1", f = "Scrollable.kt", l = {669}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1", f = "Scrollable.kt", l = {671}, m = "invokeSuspend")
        @SourceDebugExtension
        final class C00111 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            public int h;
            public /* synthetic */ Object i;
            public final /* synthetic */ MouseWheelScrollNode j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00111(MouseWheelScrollNode mouseWheelScrollNode, Continuation continuation) {
                super(2, continuation);
                this.j = mouseWheelScrollNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00111 c00111 = new C00111(this.j, continuation);
                c00111.i = obj;
                return c00111;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C00111) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0061 A[LOOP:1: B:19:0x005d->B:21:0x0061, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x0076 A[EDGE_INSN: B:27:0x0076->B:22:0x0076 BREAK  A[LOOP:1: B:19:0x005d->B:21:0x0061], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:12:0x002b). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x005d
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                    int r1 = r12.h
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L18
                    if (r1 != r3) goto L12
                    java.lang.Object r1 = r12.i
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.ResultKt.b(r13)
                    goto L2b
                L12:
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j.m(r12)
                    return r2
                L18:
                    kotlin.ResultKt.b(r13)
                    java.lang.Object r13 = r12.i
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
                    r1 = r13
                L20:
                    r12.i = r1
                    r12.h = r3
                    java.lang.Object r13 = androidx.compose.foundation.gestures.ScrollableKt.a(r1, r12)
                    if (r13 != r0) goto L2b
                    return r0
                L2b:
                    androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
                    java.util.List r13 = r13.a
                    int r4 = r13.size()
                    r5 = 0
                    r6 = r5
                L35:
                    if (r6 >= r4) goto L47
                    java.lang.Object r7 = r13.get(r6)
                    androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                    boolean r7 = r7.b()
                    if (r7 == 0) goto L44
                    goto L20
                L44:
                    int r6 = r6 + 1
                    goto L35
                L47:
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r4 = r12.j
                    androidx.compose.foundation.gestures.ScrollConfig r6 = r4.v
                    r6.getClass()
                    r1.a()
                    long r6 = androidx.compose.ui.geometry.Offset.b
                    androidx.compose.ui.geometry.Offset r8 = new androidx.compose.ui.geometry.Offset
                    r8.<init>(r6)
                    int r6 = r13.size()
                    r7 = r5
                L5d:
                    long r8 = r8.a
                    if (r7 >= r6) goto L76
                    java.lang.Object r10 = r13.get(r7)
                    androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                    long r10 = r10.j
                    long r8 = androidx.compose.ui.geometry.Offset.g(r8, r10)
                    androidx.compose.ui.geometry.Offset r10 = new androidx.compose.ui.geometry.Offset
                    r10.<init>(r8)
                    int r7 = r7 + 1
                    r8 = r10
                    goto L5d
                L76:
                    r6 = 1115684864(0x42800000, float:64.0)
                    float r6 = r1.G0(r6)
                    float r6 = -r6
                    long r6 = androidx.compose.ui.geometry.Offset.h(r6, r8)
                    androidx.compose.foundation.gestures.ScrollingLogic r8 = r4.u
                    kotlinx.coroutines.CoroutineScope r4 = r4.B1()
                    androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1 r9 = new androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1
                    r9.<init>(r8, r6, r2)
                    r6 = 3
                    kotlinx.coroutines.BuildersKt.c(r4, r2, r2, r9, r6)
                    int r4 = r13.size()
                L94:
                    if (r5 >= r4) goto L20
                    java.lang.Object r6 = r13.get(r5)
                    androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
                    r6.a()
                    int r5 = r5 + 1
                    goto L94
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00111.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = MouseWheelScrollNode.this.new AnonymousClass1(continuation);
            anonymousClass1.k = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.k;
                C00111 c00111 = new C00111(MouseWheelScrollNode.this, null);
                this.j = 1;
                if (pointerInputScope.f0(c00111, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    public MouseWheelScrollNode(ScrollingLogic scrollingLogic) {
        this.u = scrollingLogic;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.a;
        N1(new SuspendingPointerInputModifierNodeImpl(anonymousClass1));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        this.v = AndroidConfig.a;
    }
}
