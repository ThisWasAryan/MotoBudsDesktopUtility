package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1", f = "Draggable.kt", l = {431, 433, 435, 442, 444, 447}, m = "invokeSuspend")
final class AbstractDraggableNode$startListeningForEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Ref.ObjectRef j;
    public Ref.ObjectRef k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ AbstractDraggableNode n;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/AbstractDragScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1$1", f = "Draggable.kt", l = {437, 438}, m = "invokeSuspend")
    @SourceDebugExtension
    final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractDragScope, Continuation<? super Unit>, Object> {
        public Ref.ObjectRef j;
        public int k;
        public /* synthetic */ Object l;
        public final /* synthetic */ Ref.ObjectRef m;
        public final /* synthetic */ AbstractDraggableNode n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, AbstractDraggableNode abstractDraggableNode, Continuation continuation) {
            super(2, continuation);
            this.m = objectRef;
            this.n = abstractDraggableNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.m, this.n, continuation);
            anonymousClass1.l = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AbstractDragScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0059 A[PHI: r1
  0x0059: PHI (r1v2 androidx.compose.foundation.gestures.AbstractDragScope) = 
  (r1v4 androidx.compose.foundation.gestures.AbstractDragScope)
  (r1v4 androidx.compose.foundation.gestures.AbstractDragScope)
  (r1v8 androidx.compose.foundation.gestures.AbstractDragScope)
 binds: [B:19:0x0046, B:21:0x0056, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0069 -> B:27:0x006a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractDragScope abstractDragScope;
            AbstractDragScope abstractDragScope2;
            Ref.ObjectRef objectRef;
            boolean z;
            Unit unit;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.k;
            AbstractDraggableNode abstractDraggableNode = this.n;
            Ref.ObjectRef objectRef2 = this.m;
            if (i == 0) {
                ResultKt.b(obj);
                abstractDragScope = (AbstractDragScope) this.l;
                Object obj2 = objectRef2.f;
                z = obj2 instanceof DragEvent.DragStopped;
                unit = Unit.a;
                if (!z || (obj2 instanceof DragEvent.DragCancelled)) {
                    return unit;
                }
                if ((obj2 instanceof DragEvent.DragDelta ? (DragEvent.DragDelta) obj2 : null) != null) {
                    obj2.getClass();
                    this.l = abstractDragScope;
                    this.j = null;
                    this.k = 1;
                    abstractDraggableNode.T1(abstractDragScope, (DragEvent.DragDelta) obj2);
                    if (unit != coroutineSingletons) {
                        abstractDragScope2 = abstractDragScope;
                        BufferedChannel bufferedChannel = abstractDraggableNode.G;
                        this.l = abstractDragScope2;
                        this.j = objectRef2;
                        this.k = 2;
                        obj = bufferedChannel.n(this);
                        if (obj != coroutineSingletons) {
                            objectRef = objectRef2;
                        }
                    }
                } else {
                    abstractDragScope2 = abstractDragScope;
                    BufferedChannel bufferedChannel2 = abstractDraggableNode.G;
                    this.l = abstractDragScope2;
                    this.j = objectRef2;
                    this.k = 2;
                    obj = bufferedChannel2.n(this);
                    if (obj != coroutineSingletons) {
                        objectRef = objectRef2;
                    }
                }
                return coroutineSingletons;
            }
            if (i == 1) {
                abstractDragScope = (AbstractDragScope) this.l;
                ResultKt.b(obj);
                abstractDragScope2 = abstractDragScope;
                BufferedChannel bufferedChannel3 = abstractDraggableNode.G;
                this.l = abstractDragScope2;
                this.j = objectRef2;
                this.k = 2;
                obj = bufferedChannel3.n(this);
                if (obj != coroutineSingletons) {
                    objectRef = objectRef2;
                }
                return coroutineSingletons;
            }
            if (i != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            objectRef = this.j;
            abstractDragScope2 = (AbstractDragScope) this.l;
            ResultKt.b(obj);
            objectRef.f = obj;
            abstractDragScope = abstractDragScope2;
            Object obj3 = objectRef2.f;
            z = obj3 instanceof DragEvent.DragStopped;
            unit = Unit.a;
            if (z) {
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractDraggableNode$startListeningForEvents$1(AbstractDraggableNode abstractDraggableNode, Continuation continuation) {
        super(2, continuation);
        this.n = abstractDraggableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbstractDraggableNode$startListeningForEvents$1 abstractDraggableNode$startListeningForEvents$1 = new AbstractDraggableNode$startListeningForEvents$1(this.n, continuation);
        abstractDraggableNode$startListeningForEvents$1.m = obj;
        return abstractDraggableNode$startListeningForEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AbstractDraggableNode$startListeningForEvents$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030 A[PHI: r1 r4
  0x0030: PHI (r1v11 kotlin.jvm.internal.Ref$ObjectRef) = (r1v3 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x002d, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0030: PHI (r4v6 kotlinx.coroutines.CoroutineScope) = (r4v4 kotlinx.coroutines.CoroutineScope), (r4v9 kotlinx.coroutines.CoroutineScope) binds: [B:13:0x002d, B:32:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[PHI: r7
  0x0053: PHI (r7v13 kotlinx.coroutines.CoroutineScope) = 
  (r7v2 kotlinx.coroutines.CoroutineScope)
  (r7v5 kotlinx.coroutines.CoroutineScope)
  (r7v5 kotlinx.coroutines.CoroutineScope)
  (r7v5 kotlinx.coroutines.CoroutineScope)
  (r7v10 kotlinx.coroutines.CoroutineScope)
  (r7v15 kotlinx.coroutines.CoroutineScope)
 binds: [B:18:0x004c, B:41:0x00bd, B:43:0x00ca, B:37:0x00b6, B:48:0x00db, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: CancellationException -> 0x00b9, TryCatch #1 {CancellationException -> 0x00b9, blocks: (B:34:0x00a3, B:36:0x00a9, B:40:0x00bb, B:42:0x00bf), top: B:54:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf A[Catch: CancellationException -> 0x00b9, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00b9, blocks: (B:34:0x00a3, B:36:0x00a9, B:40:0x00bb, B:42:0x00bf), top: B:54:0x00a3 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b6 -> B:19:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00bd -> B:19:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ca -> B:19:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d8 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00db -> B:19:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode$startListeningForEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
