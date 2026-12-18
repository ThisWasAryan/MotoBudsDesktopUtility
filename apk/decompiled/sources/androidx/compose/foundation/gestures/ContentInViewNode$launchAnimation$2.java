package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import defpackage.j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {190}, m = "invokeSuspend")
final class ContentInViewNode$launchAnimation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ContentInViewNode l;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {195}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ Object k;
        public final /* synthetic */ ContentInViewNode l;
        public final /* synthetic */ Job m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ContentInViewNode contentInViewNode, Job job, Continuation continuation) {
            super(2, continuation);
            this.l = contentInViewNode;
            this.m = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.l, this.m, continuation);
            anonymousClass1.k = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ContentInViewNode contentInViewNode = this.l;
            UpdatableAnimationState updatableAnimationState = contentInViewNode.D;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                final ScrollScope scrollScope = (ScrollScope) this.k;
                updatableAnimationState.e = ContentInViewNode.N1(contentInViewNode);
                final Job job = this.m;
                Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        float fFloatValue = ((Number) obj2).floatValue();
                        float f = contentInViewNode.u ? 1.0f : -1.0f;
                        float fA = scrollScope.a(f * fFloatValue) * f;
                        if (Math.abs(fA) < Math.abs(fFloatValue)) {
                            job.i(ExceptionsKt.a("Scroll animation cancelled because scroll was not consumed (" + fA + " < " + fFloatValue + ')', null));
                        }
                        return Unit.a;
                    }
                };
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        ContentInViewNode contentInViewNode2 = contentInViewNode;
                        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode2.w;
                        while (true) {
                            MutableVector mutableVector = bringIntoViewRequestPriorityQueue.a;
                            boolean zN = mutableVector.n();
                            unit = Unit.a;
                            if (!zN) {
                                break;
                            }
                            if (!mutableVector.m()) {
                                Rect rect = (Rect) ((ContentInViewNode.Request) mutableVector.f[mutableVector.h - 1]).a.invoke();
                                if (!(rect == null ? true : contentInViewNode2.P1(contentInViewNode2.B, rect))) {
                                    break;
                                }
                                ((ContentInViewNode.Request) mutableVector.p(mutableVector.h - 1)).b.resumeWith(unit);
                            } else {
                                j.z("MutableVector is empty.");
                                return null;
                            }
                        }
                        if (contentInViewNode2.A) {
                            Rect rectO1 = contentInViewNode2.O1();
                            if (rectO1 != null && contentInViewNode2.P1(contentInViewNode2.B, rectO1)) {
                                contentInViewNode2.A = false;
                            }
                        }
                        contentInViewNode2.D.e = ContentInViewNode.N1(contentInViewNode2);
                        return unit;
                    }
                };
                this.j = 1;
                if (updatableAnimationState.a(function1, function0, this) == coroutineSingletons) {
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
    public ContentInViewNode$launchAnimation$2(ContentInViewNode contentInViewNode, Continuation continuation) {
        super(2, continuation);
        this.l = contentInViewNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContentInViewNode$launchAnimation$2 contentInViewNode$launchAnimation$2 = new ContentInViewNode$launchAnimation$2(this.l, continuation);
        contentInViewNode$launchAnimation$2.k = obj;
        return contentInViewNode$launchAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContentInViewNode$launchAnimation$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ContentInViewNode contentInViewNode = this.l;
        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode.w;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        try {
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    Job jobG = JobKt.g(((CoroutineScope) this.k).getG());
                    contentInViewNode.C = true;
                    ScrollableState scrollableState = contentInViewNode.t;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(contentInViewNode, jobG, null);
                    this.j = 1;
                    if (scrollableState.d(MutatePriority.f, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                bringIntoViewRequestPriorityQueue.b();
                contentInViewNode.C = false;
                bringIntoViewRequestPriorityQueue.a(null);
                contentInViewNode.A = false;
                return Unit.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            contentInViewNode.C = false;
            bringIntoViewRequestPriorityQueue.a(null);
            contentInViewNode.A = false;
            throw th;
        }
    }
}
