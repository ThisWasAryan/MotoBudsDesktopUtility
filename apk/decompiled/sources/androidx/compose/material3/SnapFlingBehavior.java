package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$scope$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.unit.Density;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/SnapFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnapFlingBehavior implements FlingBehavior {
    public final LazyListState a;
    public final DecayAnimationSpec b;
    public final SpringSpec c;
    public final Density d;
    public final float e;
    public final SnapFlingBehavior$motionScaleDuration$1 f = new MotionDurationScale() { // from class: androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1
        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext.Element F(CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.a(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext G(CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.c(this, coroutineContext);
        }

        @Override // androidx.compose.ui.MotionDurationScale
        public final float g0() {
            return this.f.g;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext l0(CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.b(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final Object t1(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }
    };
    public final float g = 1.0f;
    public final float h = 400.0f;

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.material3.SnapFlingBehavior$motionScaleDuration$1] */
    public SnapFlingBehavior(LazyListState lazyListState, DecayAnimationSpec decayAnimationSpec, SpringSpec springSpec, Density density) {
        this.a = lazyListState;
        this.b = decayAnimationSpec;
        this.c = springSpec;
        this.d = density;
        this.e = density.G0(this.h);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object b(SnapFlingBehavior snapFlingBehavior, ScrollScope scrollScope, float f, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$longSnap$1 snapFlingBehavior$longSnap$1;
        float size;
        LazyListState lazyListState = snapFlingBehavior.a;
        if (continuationImpl instanceof SnapFlingBehavior$longSnap$1) {
            snapFlingBehavior$longSnap$1 = (SnapFlingBehavior$longSnap$1) continuationImpl;
            int i = snapFlingBehavior$longSnap$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$longSnap$1.m = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$longSnap$1 = new SnapFlingBehavior$longSnap$1(snapFlingBehavior, continuationImpl);
            }
        } else {
            snapFlingBehavior$longSnap$1 = new SnapFlingBehavior$longSnap$1(snapFlingBehavior, continuationImpl);
        }
        SnapFlingBehavior$longSnap$1 snapFlingBehavior$longSnap$2 = snapFlingBehavior$longSnap$1;
        Object objH = snapFlingBehavior$longSnap$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$longSnap$2.m;
        if (i2 == 0) {
            ResultKt.b(objH);
            float fAbs = Math.abs(DecayAnimationSpecKt.a(snapFlingBehavior.b, f));
            if (lazyListState.j().e().isEmpty()) {
                size = 0.0f;
            } else {
                List listE = lazyListState.j().e();
                int size2 = listE.size();
                int iA = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    iA += ((LazyListItemInfo) listE.get(i3)).a();
                }
                size = iA / lazyListState.j().e().size();
            }
            float fSignum = fAbs - size;
            if (fSignum < 0.0f) {
                fSignum = 0.0f;
            }
            if (fSignum != 0.0f) {
                fSignum *= Math.signum(f);
            }
            snapFlingBehavior$longSnap$2.i = snapFlingBehavior;
            snapFlingBehavior$longSnap$2.j = scrollScope;
            snapFlingBehavior$longSnap$2.m = 1;
            objH = snapFlingBehavior.h(scrollScope, fSignum, f, snapFlingBehavior$longSnap$2);
            if (objH != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objH);
                return objH;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        scrollScope = snapFlingBehavior$longSnap$2.j;
        snapFlingBehavior = snapFlingBehavior$longSnap$2.i;
        ResultKt.b(objH);
        SnapFlingBehavior snapFlingBehavior2 = snapFlingBehavior;
        AnimationResult animationResult = (AnimationResult) objH;
        float fFloatValue = animationResult.a.floatValue();
        AnimationState animationStateB = AnimationStateKt.b(animationResult.b, 0.0f, 0.0f, 30);
        SpringSpec springSpec = snapFlingBehavior2.c;
        snapFlingBehavior$longSnap$2.i = null;
        snapFlingBehavior$longSnap$2.j = null;
        snapFlingBehavior$longSnap$2.m = 2;
        Object objD = snapFlingBehavior2.d(scrollScope, fFloatValue, fFloatValue, animationStateB, springSpec, snapFlingBehavior$longSnap$2);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    public static float e(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    public static float f(float f, LazyListState lazyListState) {
        LazyListLayoutInfo lazyListLayoutInfoJ = lazyListState.j();
        List listE = lazyListLayoutInfoJ.e();
        int size = listE.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) listE.get(i);
            float offset = lazyListItemInfo.getOffset() - ((((((int) (lazyListLayoutInfoJ.d() == Orientation.f ? lazyListLayoutInfoJ.f() & 4294967295L : lazyListLayoutInfoJ.f() >> 32)) - lazyListLayoutInfoJ.j()) - lazyListLayoutInfoJ.i()) / 2.0f) - (lazyListItemInfo.a() / 2.0f));
            if (offset <= 0.0f && offset > f2) {
                f2 = offset;
            }
            if (offset >= 0.0f && offset < f3) {
                f3 = offset;
            }
        }
        ClosedFloatingPointRange closedFloatingPointRangeG = RangesKt.g(f2, f3);
        float fFloatValue = ((Number) closedFloatingPointRangeG.b()).floatValue();
        float fFloatValue2 = ((Number) closedFloatingPointRangeG.c()).floatValue();
        float fSignum = Math.signum(f);
        if (fSignum == 0.0f) {
            if (Math.abs(fFloatValue2) <= Math.abs(fFloatValue)) {
                fFloatValue = fFloatValue2;
            }
        } else if (fSignum == 1.0f) {
            fFloatValue = fFloatValue2;
        } else if (fSignum != -1.0f) {
            fFloatValue = 0.0f;
        }
        if (fFloatValue == Float.POSITIVE_INFINITY || fFloatValue == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public final Object a(ScrollingLogic$doFlingAnimation$2$scope$1 scrollingLogic$doFlingAnimation$2$scope$1, float f, Continuation continuation) throws Throwable {
        SnapFlingBehavior$performFling$1 snapFlingBehavior$performFling$1;
        if (continuation instanceof SnapFlingBehavior$performFling$1) {
            snapFlingBehavior$performFling$1 = (SnapFlingBehavior$performFling$1) continuation;
            int i = snapFlingBehavior$performFling$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$performFling$1.k = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, (ContinuationImpl) continuation);
            }
        } else {
            snapFlingBehavior$performFling$1 = new SnapFlingBehavior$performFling$1(this, (ContinuationImpl) continuation);
        }
        Object objG = snapFlingBehavior$performFling$1.i;
        Object obj = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$performFling$1.k;
        if (i2 == 0) {
            ResultKt.b(objG);
            snapFlingBehavior$performFling$1.k = 1;
            objG = g(scrollingLogic$doFlingAnimation$2$scope$1, f, snapFlingBehavior$performFling$1);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objG);
        }
        AnimationResult animationResult = (AnimationResult) objG;
        return new Float(animationResult.a.floatValue() != 0.0f ? ((Number) animationResult.b.c()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(final ScrollScope scrollScope, final float f, AnimationState animationState, DecayAnimationSpec decayAnimationSpec, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$animateDecay$1 snapFlingBehavior$animateDecay$1;
        Ref.FloatRef floatRef;
        if (continuationImpl instanceof SnapFlingBehavior$animateDecay$1) {
            snapFlingBehavior$animateDecay$1 = (SnapFlingBehavior$animateDecay$1) continuationImpl;
            int i = snapFlingBehavior$animateDecay$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$animateDecay$1.n = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$animateDecay$1 = new SnapFlingBehavior$animateDecay$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$animateDecay$1 = new SnapFlingBehavior$animateDecay$1(this, continuationImpl);
        }
        Object obj = snapFlingBehavior$animateDecay$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$animateDecay$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z = ((Number) animationState.c()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>(f, scrollScope, this, floatRef2) { // from class: androidx.compose.material3.SnapFlingBehavior$animateDecay$2
                public final /* synthetic */ float g;
                public final /* synthetic */ Ref.FloatRef h;
                public final /* synthetic */ ScrollScope i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.h = floatRef2;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.e;
                    float fAbs = Math.abs(((Number) parcelableSnapshotMutableState.getF()).floatValue());
                    float f2 = this.g;
                    float fAbs2 = Math.abs(f2);
                    ScrollScope scrollScope2 = this.i;
                    Ref.FloatRef floatRef3 = this.h;
                    if (fAbs >= fAbs2) {
                        float fE = SnapFlingBehavior.e(((Number) parcelableSnapshotMutableState.getF()).floatValue(), f2) - floatRef3.f;
                        if (Math.abs(fE - scrollScope2.a(fE)) > 0.5f) {
                            animationScope.a();
                        }
                        animationScope.a();
                    } else {
                        float fFloatValue = ((Number) parcelableSnapshotMutableState.getF()).floatValue() - floatRef3.f;
                        if (Math.abs(fFloatValue - scrollScope2.a(fFloatValue)) > 0.5f) {
                            animationScope.a();
                        }
                        floatRef3.f = ((Number) parcelableSnapshotMutableState.getF()).floatValue();
                    }
                    return Unit.a;
                }
            };
            snapFlingBehavior$animateDecay$1.j = animationState;
            snapFlingBehavior$animateDecay$1.k = floatRef2;
            snapFlingBehavior$animateDecay$1.i = f;
            snapFlingBehavior$animateDecay$1.n = 1;
            if (SuspendAnimationKt.e(animationState, decayAnimationSpec, !z, function1, snapFlingBehavior$animateDecay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = snapFlingBehavior$animateDecay$1.i;
            floatRef = snapFlingBehavior$animateDecay$1.k;
            animationState = snapFlingBehavior$animateDecay$1.j;
            ResultKt.b(obj);
        }
        return new AnimationResult(new Float(f - floatRef.f), animationState);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(final ScrollScope scrollScope, float f, final float f2, AnimationState animationState, SpringSpec springSpec, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$animateSnap$1 snapFlingBehavior$animateSnap$1;
        float fFloatValue;
        Ref.FloatRef floatRef;
        AnimationState animationState2;
        if (continuationImpl instanceof SnapFlingBehavior$animateSnap$1) {
            snapFlingBehavior$animateSnap$1 = (SnapFlingBehavior$animateSnap$1) continuationImpl;
            int i = snapFlingBehavior$animateSnap$1.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$animateSnap$1.p = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$animateSnap$1 = new SnapFlingBehavior$animateSnap$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$animateSnap$1 = new SnapFlingBehavior$animateSnap$1(this, continuationImpl);
        }
        SnapFlingBehavior$animateSnap$1 snapFlingBehavior$animateSnap$2 = snapFlingBehavior$animateSnap$1;
        Object obj = snapFlingBehavior$animateSnap$2.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$animateSnap$2.p;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            fFloatValue = ((Number) animationState.c()).floatValue();
            Float f3 = new Float(f);
            boolean z = ((Number) animationState.c()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>(f2, scrollScope, this, floatRef2) { // from class: androidx.compose.material3.SnapFlingBehavior$animateSnap$2
                public final /* synthetic */ float g;
                public final /* synthetic */ Ref.FloatRef h;
                public final /* synthetic */ ScrollScope i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.h = floatRef2;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    float fE = SnapFlingBehavior.e(((Number) animationScope.e.getF()).floatValue(), this.g);
                    Ref.FloatRef floatRef3 = this.h;
                    float f4 = fE - floatRef3.f;
                    float fA = this.i.a(f4);
                    if (Math.abs(f4 - fA) > 0.5f || fE != ((Number) animationScope.e.getF()).floatValue()) {
                        animationScope.a();
                    }
                    floatRef3.f += fA;
                    return Unit.a;
                }
            };
            snapFlingBehavior$animateSnap$2.i = this;
            snapFlingBehavior$animateSnap$2.j = animationState;
            snapFlingBehavior$animateSnap$2.k = floatRef2;
            snapFlingBehavior$animateSnap$2.l = f;
            snapFlingBehavior$animateSnap$2.m = fFloatValue;
            snapFlingBehavior$animateSnap$2.p = 1;
            if (SuspendAnimationKt.f(animationState, f3, springSpec, !z, function1, snapFlingBehavior$animateSnap$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
            animationState2 = animationState;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f4 = snapFlingBehavior$animateSnap$2.m;
            f = snapFlingBehavior$animateSnap$2.l;
            floatRef = snapFlingBehavior$animateSnap$2.k;
            animationState2 = snapFlingBehavior$animateSnap$2.j;
            SnapFlingBehavior snapFlingBehavior = snapFlingBehavior$animateSnap$2.i;
            ResultKt.b(obj);
            fFloatValue = f4;
            this = snapFlingBehavior;
        }
        float fFloatValue2 = ((Number) animationState2.c()).floatValue();
        this.getClass();
        return new AnimationResult(new Float(f - floatRef.f), AnimationStateKt.b(animationState2, 0.0f, e(fFloatValue2, fFloatValue), 29));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SnapFlingBehavior) {
            SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) obj;
            if (snapFlingBehavior.c.equals(this.c) && snapFlingBehavior.b == this.b && snapFlingBehavior.a == this.a && Intrinsics.a(snapFlingBehavior.d, this.d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ScrollScope scrollScope, float f, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$fling$1 snapFlingBehavior$fling$1;
        if (continuationImpl instanceof SnapFlingBehavior$fling$1) {
            snapFlingBehavior$fling$1 = (SnapFlingBehavior$fling$1) continuationImpl;
            int i = snapFlingBehavior$fling$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$fling$1.k = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
        }
        Object objF = snapFlingBehavior$fling$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$fling$1.k;
        if (i2 == 0) {
            ResultKt.b(objF);
            SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new SnapFlingBehavior$fling$result$1(f, this, scrollScope, null);
            snapFlingBehavior$fling$1.k = 1;
            objF = BuildersKt.f(this.f, snapFlingBehavior$fling$result$1, snapFlingBehavior$fling$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objF);
        }
        return (AnimationResult) objF;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(ScrollScope scrollScope, float f, float f2, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$runApproach$1 snapFlingBehavior$runApproach$1;
        SnapFlingBehavior snapFlingBehavior;
        if (continuationImpl instanceof SnapFlingBehavior$runApproach$1) {
            snapFlingBehavior$runApproach$1 = (SnapFlingBehavior$runApproach$1) continuationImpl;
            int i = snapFlingBehavior$runApproach$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$runApproach$1.l = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$runApproach$1 = new SnapFlingBehavior$runApproach$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$runApproach$1 = new SnapFlingBehavior$runApproach$1(this, continuationImpl);
        }
        SnapFlingBehavior$runApproach$1 snapFlingBehavior$runApproach$2 = snapFlingBehavior$runApproach$1;
        Object objC = snapFlingBehavior$runApproach$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$runApproach$2.l;
        if (i2 == 0) {
            ResultKt.b(objC);
            AnimationState animationStateA = AnimationStateKt.a(0.0f, f2, 28);
            snapFlingBehavior$runApproach$2.i = this;
            snapFlingBehavior$runApproach$2.l = 1;
            objC = c(scrollScope, f, animationStateA, this.b, snapFlingBehavior$runApproach$2);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            snapFlingBehavior = this;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            snapFlingBehavior = snapFlingBehavior$runApproach$2.i;
            ResultKt.b(objC);
        }
        AnimationState animationState = ((AnimationResult) objC).b;
        return new AnimationResult(new Float(f(((Number) animationState.c()).floatValue(), snapFlingBehavior.a)), animationState);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31);
    }
}
