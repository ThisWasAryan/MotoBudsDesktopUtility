package androidx.compose.foundation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.RepeatableSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", l = {367}, m = "invokeSuspend")
final class MarqueeModifierNode$runAnimation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MarqueeModifierNode k;

    /* JADX INFO: renamed from: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", f = "BasicMarquee.kt", l = {380, 382, 386, 386}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {
        public AnimationSpec j;
        public int k;
        public /* synthetic */ Object l;
        public final /* synthetic */ MarqueeModifierNode m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
            super(2, continuation);
            this.m = marqueeModifierNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.m, continuation);
            anonymousClass2.l = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Float) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b3 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Float f;
            AnimationSpec animationSpec;
            Float f2;
            MarqueeModifierNode marqueeModifierNode = this.m;
            Animatable animatable = marqueeModifierNode.y;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.k;
            Unit unit = Unit.a;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    f = (Float) this.l;
                    if (f != null) {
                        RepeatableSpec repeatableSpec = new RepeatableSpec(new TweenSpec((int) Math.ceil(f.floatValue() / (Math.abs(DelegatableNodeKt.e(marqueeModifierNode).y.G0(0.0f)) / 1000.0f)), 0, EasingKt.c), RepeatMode.f, 0L);
                        Float f3 = new Float(0.0f);
                        this.l = f;
                        this.j = repeatableSpec;
                        this.k = 1;
                        if (animatable.e(f3, this) != coroutineSingletons) {
                            animationSpec = repeatableSpec;
                        }
                        return coroutineSingletons;
                    }
                    return unit;
                }
                if (i == 1) {
                    AnimationSpec animationSpec2 = this.j;
                    Float f4 = (Float) this.l;
                    ResultKt.b(obj);
                    animationSpec = animationSpec2;
                    f = f4;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.b(obj);
                            return unit;
                        }
                        if (i != 4) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = (Throwable) this.l;
                        ResultKt.b(obj);
                        throw th;
                    }
                    ResultKt.b(obj);
                }
                f2 = new Float(0.0f);
                this.k = 3;
                if (animatable.e(f2, this) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                return unit;
                Animatable animatable2 = marqueeModifierNode.y;
                this.l = null;
                this.j = null;
                this.k = 2;
                if (Animatable.b(animatable2, f, animationSpec, null, null, this, 12) != coroutineSingletons) {
                    f2 = new Float(0.0f);
                    this.k = 3;
                    if (animatable.e(f2, this) != coroutineSingletons) {
                        return unit;
                    }
                }
            } catch (Throwable th2) {
                Float f5 = new Float(0.0f);
                this.l = th2;
                this.j = null;
                this.k = 4;
                if (animatable.e(f5, this) != coroutineSingletons) {
                    throw th2;
                }
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeModifierNode$runAnimation$2(MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
        super(2, continuation);
        this.k = marqueeModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MarqueeModifierNode$runAnimation$2(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MarqueeModifierNode$runAnimation$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final MarqueeModifierNode marqueeModifierNode = this.k;
            Flow flowK = SnapshotStateKt.k(new Function0<Float>() { // from class: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    MarqueeModifierNode marqueeModifierNode2 = marqueeModifierNode;
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = marqueeModifierNode2.s;
                    if (parcelableSnapshotMutableIntState.f() <= marqueeModifierNode2.t.f()) {
                        return null;
                    }
                    ((MarqueeAnimationMode) marqueeModifierNode2.x.getF()).getClass();
                    return Float.valueOf(parcelableSnapshotMutableIntState.f() + marqueeModifierNode2.O1());
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(marqueeModifierNode, null);
            this.j = 1;
            if (FlowKt.g(flowK, anonymousClass2, this) == coroutineSingletons) {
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
