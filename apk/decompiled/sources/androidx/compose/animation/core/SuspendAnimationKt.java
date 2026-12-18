package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.MotionDurationScale;
import defpackage.j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SuspendAnimationKt {
    public static final Object a(float f, float f2, float f3, AnimationSpec animationSpec, final Function2 function2, ContinuationImpl continuationImpl) {
        TwoWayConverter twoWayConverter = VectorConvertersKt.a;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        Function1 function1 = ((TwoWayConverterImpl) twoWayConverter).a;
        AnimationVector animationVectorC = (AnimationVector) function1.i(f6);
        if (animationVectorC == null) {
            animationVectorC = ((AnimationVector) function1.i(f4)).c();
        }
        AnimationVector animationVector = animationVectorC;
        Object objB = b(new AnimationState(twoWayConverter, f4, animationVector, 56), new TargetBasedAnimation(animationSpec, twoWayConverter, f4, f5, animationVector), Long.MIN_VALUE, new Function1<AnimationScope<Object, AnimationVector>, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$3
            public final /* synthetic */ TwoWayConverter h = VectorConvertersKt.a;

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnimationScope animationScope = (AnimationScope) obj;
                function2.invoke(animationScope.e.getF(), ((TwoWayConverterImpl) VectorConvertersKt.a).b.i(animationScope.f));
                return Unit.a;
            }
        }, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        Unit unit = Unit.a;
        if (objB != coroutineSingletons) {
            objB = unit;
        }
        return objB == coroutineSingletons ? objB : unit;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x015a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object b(final AnimationState animationState, Animation animation, long j, final Function1 function1, ContinuationImpl continuationImpl) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        final Ref.ObjectRef objectRef;
        final AnimationState animationState2;
        AnimationState animationState3;
        Ref.ObjectRef objectRef2;
        Object objH;
        Function1 function2;
        AnimationScope animationScope;
        AnimationScope animationScope2;
        Object objH2;
        final Animation animation2 = animation;
        if (continuationImpl instanceof SuspendAnimationKt$animate$4) {
            suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuationImpl;
            int i = suspendAnimationKt$animate$4.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                suspendAnimationKt$animate$4.n = i - Integer.MIN_VALUE;
            } else {
                suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
            }
        } else {
            suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
        }
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$5 = suspendAnimationKt$animate$4;
        Object obj = suspendAnimationKt$animate$5.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = suspendAnimationKt$animate$5.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Object objF = animation2.f(0L);
            final AnimationVector animationVectorD = animation2.d(0L);
            objectRef = new Ref.ObjectRef();
            if (j == Long.MIN_VALUE) {
                try {
                    final float fI = i(suspendAnimationKt$animate$5.getJ());
                    animationState2 = animationState;
                    try {
                        final Function1<Long, Unit> function3 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                long jLongValue = ((Number) obj2).longValue();
                                Animation animation3 = animation2;
                                TwoWayConverter b = animation3.getB();
                                Object g = animation3.getG();
                                final AnimationState animationState4 = animationState2;
                                AnimationScope animationScope3 = new AnimationScope(objF, b, animationVectorD, jLongValue, g, jLongValue, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6.1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        animationState4.isRunning = false;
                                        return Unit.a;
                                    }
                                });
                                SuspendAnimationKt.h(animationScope3, jLongValue, fI, animation2, animationState2, function1);
                                objectRef.f = animationScope3;
                                return Unit.a;
                            }
                        };
                        objectRef2 = objectRef;
                        try {
                            suspendAnimationKt$animate$5.i = animationState2;
                            suspendAnimationKt$animate$5.j = animation2;
                            suspendAnimationKt$animate$5.k = function1;
                            suspendAnimationKt$animate$5.l = objectRef2;
                            suspendAnimationKt$animate$5.n = 1;
                            if (animation2.a()) {
                                objH = InfiniteAnimationPolicyKt.a(function3, suspendAnimationKt$animate$5);
                            } else {
                                objH = MonotonicFrameClockKt.a(suspendAnimationKt$animate$5.getJ()).H(new Function1<Long, Object>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj2) {
                                        return function3.i(Long.valueOf(((Number) obj2).longValue()));
                                    }
                                }, suspendAnimationKt$animate$5);
                            }
                            if (objH != coroutineSingletons) {
                                animationState3 = animationState2;
                                function2 = function1;
                                objectRef = objectRef2;
                            }
                            return coroutineSingletons;
                        } catch (CancellationException e) {
                            e = e;
                            animationState3 = animationState2;
                            objectRef = objectRef2;
                            animationScope = (AnimationScope) objectRef.f;
                            if (animationScope != null) {
                                animationScope.i.setValue(Boolean.FALSE);
                            }
                            animationScope2 = (AnimationScope) objectRef.f;
                            if (animationScope2 != null && animationScope2.g == animationState3.lastFrameTimeNanos) {
                                animationState3.isRunning = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        animationState3 = animationState2;
                        animationScope = (AnimationScope) objectRef.f;
                        if (animationScope != null) {
                            animationScope.i.setValue(Boolean.FALSE);
                        }
                        animationScope2 = (AnimationScope) objectRef.f;
                        if (animationScope2 != null) {
                            animationState3.isRunning = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    animationState2 = animationState;
                }
            } else {
                objectRef2 = objectRef;
                try {
                    AnimationScope animationScope3 = new AnimationScope(objF, animation2.getB(), animationVectorD, j, animation2.getG(), j, new Function0<Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$7
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            animationState.isRunning = false;
                            return Unit.a;
                        }
                    });
                    h(animationScope3, j, i(suspendAnimationKt$animate$5.getJ()), animation2, animationState, function1);
                    objectRef2.f = animationScope3;
                    animationState3 = animationState;
                    animation2 = animation;
                    function2 = function1;
                    objectRef = objectRef2;
                } catch (CancellationException e4) {
                    e = e4;
                    animationState3 = animationState;
                    objectRef = objectRef2;
                    animationScope = (AnimationScope) objectRef.f;
                    if (animationScope != null) {
                        animationScope.i.setValue(Boolean.FALSE);
                    }
                    animationScope2 = (AnimationScope) objectRef.f;
                    if (animationScope2 != null) {
                        animationState3.isRunning = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            objectRef = suspendAnimationKt$animate$5.l;
            function2 = suspendAnimationKt$animate$5.k;
            animation2 = suspendAnimationKt$animate$5.j;
            animationState3 = suspendAnimationKt$animate$5.i;
            try {
                ResultKt.b(obj);
            } catch (CancellationException e5) {
                e = e5;
                animationScope = (AnimationScope) objectRef.f;
                if (animationScope != null) {
                    animationScope.i.setValue(Boolean.FALSE);
                }
                animationScope2 = (AnimationScope) objectRef.f;
                if (animationScope2 != null) {
                    animationState3.isRunning = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = objectRef.f;
            obj2.getClass();
            if (!((Boolean) ((AnimationScope) obj2).i.getF()).booleanValue()) {
                return Unit.a;
            }
            final float fI2 = i(suspendAnimationKt$animate$5.getJ());
            final Ref.ObjectRef objectRef3 = objectRef;
            final Function1 function4 = function2;
            final Animation animation3 = animation2;
            final AnimationState animationState4 = animationState3;
            try {
                final Function1<Long, Unit> function5 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        long jLongValue = ((Number) obj3).longValue();
                        Object obj4 = objectRef3.f;
                        obj4.getClass();
                        SuspendAnimationKt.h((AnimationScope) obj4, jLongValue, fI2, animation3, animationState4, function4);
                        return Unit.a;
                    }
                };
                objectRef = objectRef3;
                animation2 = animation3;
                animationState3 = animationState4;
                function2 = function4;
                suspendAnimationKt$animate$5.i = animationState3;
                suspendAnimationKt$animate$5.j = animation2;
                suspendAnimationKt$animate$5.k = function2;
                suspendAnimationKt$animate$5.l = objectRef;
                suspendAnimationKt$animate$5.n = 2;
                if (animation2.a()) {
                    objH2 = InfiniteAnimationPolicyKt.a(function5, suspendAnimationKt$animate$5);
                } else {
                    objH2 = MonotonicFrameClockKt.a(suspendAnimationKt$animate$5.getJ()).H(new Function1<Long, Object>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj3) {
                            return function5.i(Long.valueOf(((Number) obj3).longValue()));
                        }
                    }, suspendAnimationKt$animate$5);
                }
            } catch (CancellationException e6) {
                e = e6;
                objectRef = objectRef3;
                animationState3 = animationState4;
                animationScope = (AnimationScope) objectRef.f;
                if (animationScope != null) {
                    animationScope.i.setValue(Boolean.FALSE);
                }
                animationScope2 = (AnimationScope) objectRef.f;
                if (animationScope2 != null) {
                    animationState3.isRunning = false;
                }
                throw e;
            }
        } while (objH2 != coroutineSingletons);
        return coroutineSingletons;
    }

    public static /* synthetic */ Object c(float f, float f2, AnimationSpec animationSpec, Function2 function2, ContinuationImpl continuationImpl, int i) {
        if ((i & 8) != 0) {
            animationSpec = AnimationSpecKt.c(7, null);
        }
        return a(f, f2, 0.0f, animationSpec, function2, continuationImpl);
    }

    public static final Object d(float f, float f2, FloatDecayAnimationSpec floatDecayAnimationSpec, final Function2 function2, Continuation continuation) {
        Object objB = b(AnimationStateKt.a(f, f2, 28), new DecayAnimation(new DecayAnimationSpecImpl(floatDecayAnimationSpec), VectorConvertersKt.a, Float.valueOf(f), new AnimationVector1D(f2)), Long.MIN_VALUE, new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnimationScope animationScope = (AnimationScope) obj;
                function2.invoke(animationScope.e.getF(), Float.valueOf(((AnimationVector1D) animationScope.f).a));
                return Unit.a;
            }
        }, (ContinuationImpl) continuation);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object e(AnimationState animationState, DecayAnimationSpec decayAnimationSpec, boolean z, Function1 function1, ContinuationImpl continuationImpl) {
        Object objB = b(animationState, new DecayAnimation(decayAnimationSpec, animationState.f, animationState.g.getF(), animationState.h), z ? animationState.lastFrameTimeNanos : Long.MIN_VALUE, function1, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object f(AnimationState animationState, Object obj, AnimationSpec animationSpec, boolean z, Function1 function1, ContinuationImpl continuationImpl) {
        Object objB = b(animationState, new TargetBasedAnimation(animationSpec, animationState.f, animationState.g.getF(), obj, animationState.h), z ? animationState.lastFrameTimeNanos : Long.MIN_VALUE, function1, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static /* synthetic */ Object g(AnimationState animationState, Object obj, AnimationSpec animationSpec, boolean z, Function1 function1, ContinuationImpl continuationImpl, int i) {
        if ((i & 2) != 0) {
            animationSpec = AnimationSpecKt.c(7, null);
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            function1 = SuspendAnimationKt$animateTo$2.g;
        }
        return f(animationState, obj, animationSpec2, z2, function1, continuationImpl);
    }

    public static final void h(AnimationScope animationScope, long j, float f, Animation animation, AnimationState animationState, Function1 function1) {
        long h = f == 0.0f ? animation.getH() : (long) ((j - animationScope.c) / f);
        animationScope.g = j;
        animationScope.e.setValue(animation.f(h));
        animationScope.f = animation.d(h);
        if (animation.e(h)) {
            animationScope.h = animationScope.g;
            animationScope.i.setValue(Boolean.FALSE);
        }
        j(animationScope, animationState);
        function1.i(animationScope);
    }

    public static final float i(CoroutineContext coroutineContext) {
        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.F(MotionDurationScale.Key.f);
        float fG0 = motionDurationScale != null ? motionDurationScale.g0() : 1.0f;
        if (fG0 >= 0.0f) {
            return fG0;
        }
        j.m("negative scale factor");
        return 0.0f;
    }

    public static final void j(AnimationScope animationScope, AnimationState animationState) {
        animationState.g.setValue(animationScope.e.getF());
        AnimationVector animationVector = animationState.h;
        AnimationVector animationVector2 = animationScope.f;
        int iB = animationVector.b();
        for (int i = 0; i < iB; i++) {
            animationVector.e(i, animationVector2.a(i));
        }
        animationState.finishedTimeNanos = animationScope.h;
        animationState.lastFrameTimeNanos = animationScope.g;
        animationState.isRunning = ((Boolean) animationScope.i.getF()).booleanValue();
    }
}
