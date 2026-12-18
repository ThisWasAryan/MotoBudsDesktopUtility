package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import defpackage.j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1", f = "Transformable.kt", l = {155}, m = "invokeSuspend")
final class TransformableNode$pointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ TransformableNode k;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", f = "Transformable.kt", l = {174}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ PointerInputScope l;
        public final /* synthetic */ TransformableNode m;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", f = "Transformable.kt", l = {158, 161}, m = "invokeSuspend")
        final class C00151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public Ref.ObjectRef j;
            public Ref.ObjectRef k;
            public int l;
            public /* synthetic */ Object m;
            public final /* synthetic */ TransformableNode n;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", f = "Transformable.kt", l = {166}, m = "invokeSuspend")
            final class C00161 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
                public Ref.ObjectRef j;
                public int k;
                public /* synthetic */ Object l;
                public final /* synthetic */ Ref.ObjectRef m;
                public final /* synthetic */ TransformableNode n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00161(Ref.ObjectRef objectRef, TransformableNode transformableNode, Continuation continuation) {
                    super(2, continuation);
                    this.m = objectRef;
                    this.n = transformableNode;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C00161 c00161 = new C00161(this.m, this.n, continuation);
                    c00161.l = obj;
                    return c00161;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00161) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x002a  */
                /* JADX WARN: Code duplicated, block: B:13:0x002e  */
                /* JADX WARN: Code duplicated, block: B:14:0x0031  */
                /* JADX WARN: Code duplicated, block: B:16:0x0034  */
                /* JADX WARN: Code duplicated, block: B:18:0x0044 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:22:0x004c  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0042 -> B:19:0x0045). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        r6 = this;
                        kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                        int r1 = r6.k
                        r2 = 0
                        r3 = 1
                        if (r1 == 0) goto L1a
                        if (r1 != r3) goto L14
                        kotlin.jvm.internal.Ref$ObjectRef r1 = r6.j
                        java.lang.Object r4 = r6.l
                        androidx.compose.foundation.gestures.TransformScope r4 = (androidx.compose.foundation.gestures.TransformScope) r4
                        kotlin.ResultKt.b(r7)
                        goto L45
                    L14:
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        defpackage.j.m(r6)
                        return r2
                    L1a:
                        kotlin.ResultKt.b(r7)
                        java.lang.Object r7 = r6.l
                        androidx.compose.foundation.gestures.TransformScope r7 = (androidx.compose.foundation.gestures.TransformScope) r7
                        r4 = r7
                    L22:
                        kotlin.jvm.internal.Ref$ObjectRef r1 = r6.m
                        java.lang.Object r7 = r1.f
                        boolean r5 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStopped
                        if (r5 != 0) goto L4c
                        boolean r5 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformDelta
                        if (r5 == 0) goto L31
                        androidx.compose.foundation.gestures.TransformEvent$TransformDelta r7 = (androidx.compose.foundation.gestures.TransformEvent.TransformDelta) r7
                        goto L32
                    L31:
                        r7 = r2
                    L32:
                        if (r7 != 0) goto L48
                        androidx.compose.foundation.gestures.TransformableNode r7 = r6.n
                        kotlinx.coroutines.channels.BufferedChannel r7 = r7.v
                        r6.l = r4
                        r6.j = r1
                        r6.k = r3
                        java.lang.Object r7 = r7.n(r6)
                        if (r7 != r0) goto L45
                        return r0
                    L45:
                        r1.f = r7
                        goto L22
                    L48:
                        r4.a()
                        throw r2
                    L4c:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.AnonymousClass1.C00151.C00161.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00151(TransformableNode transformableNode, Continuation continuation) {
                super(2, continuation);
                this.n = transformableNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00151 c00151 = new C00151(this.n, continuation);
                c00151.m = obj;
                return c00151;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0037  */
            /* JADX WARN: Code duplicated, block: B:17:0x004c A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:18:0x004d  */
            /* JADX WARN: Code duplicated, block: B:21:0x0059  */
            /* JADX WARN: Code duplicated, block: B:30:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                    int r1 = r8.l
                    androidx.compose.foundation.gestures.TransformableNode r2 = r8.n
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r1 == 0) goto L29
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L17
                    java.lang.Object r1 = r8.m
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                    kotlin.ResultKt.b(r9)     // Catch: java.util.concurrent.CancellationException -> L31
                    goto L31
                L17:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j.m(r8)
                    return r5
                L1d:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r8.k
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r8.j
                    java.lang.Object r7 = r8.m
                    kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
                    kotlin.ResultKt.b(r9)
                    goto L51
                L29:
                    kotlin.ResultKt.b(r9)
                    java.lang.Object r9 = r8.m
                    r1 = r9
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                L31:
                    boolean r9 = kotlinx.coroutines.CoroutineScopeKt.d(r1)
                    if (r9 == 0) goto L69
                    kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
                    r9.<init>()
                    kotlinx.coroutines.channels.BufferedChannel r6 = r2.v
                    r8.m = r1
                    r8.j = r9
                    r8.k = r9
                    r8.l = r4
                    java.lang.Object r6 = r6.n(r8)
                    if (r6 != r0) goto L4d
                    return r0
                L4d:
                    r7 = r1
                    r1 = r9
                    r9 = r6
                    r6 = r1
                L51:
                    r1.f = r9
                    java.lang.Object r9 = r6.f
                    boolean r9 = r9 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStarted
                    if (r9 != 0) goto L5b
                L59:
                    r1 = r7
                    goto L31
                L5b:
                    androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1 r9 = new androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1     // Catch: java.util.concurrent.CancellationException -> L59
                    r9.<init>(r6, r2, r5)     // Catch: java.util.concurrent.CancellationException -> L59
                    r8.m = r7     // Catch: java.util.concurrent.CancellationException -> L59
                    r8.j = r5     // Catch: java.util.concurrent.CancellationException -> L59
                    r8.k = r5     // Catch: java.util.concurrent.CancellationException -> L59
                    r8.l = r3     // Catch: java.util.concurrent.CancellationException -> L59
                    throw r5
                L69:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.AnonymousClass1.C00151.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", f = "Transformable.kt", l = {176}, m = "invokeSuspend")
        final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            public int h;
            public /* synthetic */ Object i;
            public final /* synthetic */ TransformableNode j;
            public final /* synthetic */ CoroutineScope k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TransformableNode transformableNode, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.j = transformableNode;
                this.k = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.j, this.k, continuation);
                anonymousClass2.i = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v9 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TransformableNode transformableNode = this.j;
                BufferedChannel bufferedChannel = transformableNode.v;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.h;
                TransformEvent.TransformStopped transformStopped = TransformEvent.TransformStopped.a;
                try {
                    try {
                        if (i == 0) {
                            ResultKt.b(obj);
                            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.i;
                            Function1 function1 = transformableNode.u;
                            this.h = 1;
                            Object objA = TransformableKt.a(awaitPointerEventScope, bufferedChannel, function1, this);
                            this = objA;
                            if (objA == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 1) {
                                j.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.b(obj);
                            this = this;
                        }
                    } catch (CancellationException e) {
                        if (!CoroutineScopeKt.d(this.k)) {
                            throw e;
                        }
                    }
                    bufferedChannel.t(transformStopped);
                    return Unit.a;
                } catch (Throwable th) {
                    bufferedChannel.t(transformStopped);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, TransformableNode transformableNode, Continuation continuation) {
            super(2, continuation);
            this.l = pointerInputScope;
            this.m = transformableNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.l, this.m, continuation);
            anonymousClass1.k = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.k;
                CoroutineStart coroutineStart = CoroutineStart.i;
                TransformableNode transformableNode = this.m;
                BuildersKt.c(coroutineScope, null, coroutineStart, new C00151(transformableNode, null), 1);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(transformableNode, coroutineScope, null);
                this.j = 1;
                if (ForEachGestureKt.b(this.l, anonymousClass2, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableNode$pointerInputNode$1(TransformableNode transformableNode, Continuation continuation) {
        super(2, continuation);
        this.k = transformableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableNode$pointerInputNode$1 transformableNode$pointerInputNode$1 = new TransformableNode$pointerInputNode$1(this.k, continuation);
        transformableNode$pointerInputNode$1.j = obj;
        return transformableNode$pointerInputNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TransformableNode$pointerInputNode$1 transformableNode$pointerInputNode$1 = (TransformableNode$pointerInputNode$1) create((PointerInputScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        transformableNode$pointerInputNode$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        return Unit.a;
    }
}
