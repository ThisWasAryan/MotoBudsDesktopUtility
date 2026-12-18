package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ActualAndroid_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import defpackage.j;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/animation/core/Transition;", "S", "", "DeferredAnimation", "Segment", "SegmentImpl", "TransitionAnimationState", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class Transition<S> {
    public final TransitionState a;
    public final String b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableLongState e;
    public final ParcelableSnapshotMutableLongState f;
    public final ParcelableSnapshotMutableState g;
    public final SnapshotStateList h;
    public final SnapshotStateList i;
    public final ParcelableSnapshotMutableState j;
    public final State k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "DeferredAnimationData", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @InternalAnimationApi
    @SourceDebugExtension
    public final class DeferredAnimation<T, V extends AnimationVector> {
        public final TwoWayConverter a;
        public final ParcelableSnapshotMutableState b = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public final class DeferredAnimationData<T, V extends AnimationVector> implements State<T> {
            public final TransitionAnimationState f;
            public Function1 g;
            public Function1 h;

            public DeferredAnimationData(TransitionAnimationState transitionAnimationState, Function1 function1, Function1 function2) {
                this.f = transitionAnimationState;
                this.g = function1;
                this.h = function2;
            }

            public final void c(Segment segment) {
                Object objI = this.h.i(segment.getB());
                boolean zC = Transition.this.c();
                TransitionAnimationState transitionAnimationState = this.f;
                if (zC) {
                    transitionAnimationState.i(this.h.i(segment.getA()), objI, (FiniteAnimationSpec) this.g.i(segment));
                } else {
                    transitionAnimationState.j(objI, (FiniteAnimationSpec) this.g.i(segment));
                }
            }

            @Override // androidx.compose.runtime.State
            /* JADX INFO: renamed from: getValue */
            public final Object getF() {
                c(Transition.this.b());
                return this.f.m.getF();
            }
        }

        public DeferredAnimation(TwoWayConverter twoWayConverter, String str) {
            this.a = twoWayConverter;
        }

        public final DeferredAnimationData a(Function1 function1, Function1 function2) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.b;
            DeferredAnimationData deferredAnimationData = (DeferredAnimationData) parcelableSnapshotMutableState.getF();
            Transition transition = Transition.this;
            if (deferredAnimationData == null) {
                Object objI = function2.i(transition.a.a());
                Object objI2 = function2.i(transition.a.a());
                TwoWayConverter twoWayConverter = this.a;
                AnimationVector animationVector = (AnimationVector) twoWayConverter.getA().i(objI2);
                animationVector.d();
                TransitionAnimationState transitionAnimationState = new TransitionAnimationState(objI, animationVector, twoWayConverter);
                deferredAnimationData = new DeferredAnimationData(transitionAnimationState, function1, function2);
                parcelableSnapshotMutableState.setValue(deferredAnimationData);
                transition.h.add(transitionAnimationState);
            }
            deferredAnimationData.h = function2;
            deferredAnimationData.g = function1;
            deferredAnimationData.c(transition.b());
            return deferredAnimationData;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/Transition$Segment;", "S", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public interface Segment<S> {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: b */
        Object getA();

        default boolean c(Object obj, Object obj2) {
            return obj.equals(getA()) && obj2.equals(getB());
        }

        /* JADX INFO: renamed from: d */
        Object getB();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/Transition$SegmentImpl;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class SegmentImpl<S> implements Segment<S> {
        public final Object a;
        public final Object b;

        public SegmentImpl(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getA() {
            return this.a;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Object getB() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) obj;
            return Intrinsics.a(this.a, segment.getA()) && Intrinsics.a(this.b, segment.getB());
        }

        public final int hashCode() {
            Object obj = this.a;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            Object obj2 = this.b;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @Stable
    @SourceDebugExtension
    public final class TransitionAnimationState<T, V extends AnimationVector> implements State<T> {
        public final TwoWayConverter f;
        public final ParcelableSnapshotMutableState g;
        public final ParcelableSnapshotMutableState h;
        public final ParcelableSnapshotMutableState i;
        public final ParcelableSnapshotMutableState j;
        public final ParcelableSnapshotMutableLongState k;
        public final ParcelableSnapshotMutableState l;
        public final ParcelableSnapshotMutableState m;
        public AnimationVector n;
        public final SpringSpec o;

        public TransitionAnimationState(Object obj, AnimationVector animationVector, TwoWayConverter twoWayConverter) {
            this.f = twoWayConverter;
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateE = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
            this.g = parcelableSnapshotMutableStateE;
            Object objI = null;
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateE2 = SnapshotStateKt.e(AnimationSpecKt.c(7, null), StructuralEqualityPolicy.a);
            this.h = parcelableSnapshotMutableStateE2;
            this.i = SnapshotStateKt.e(new TargetBasedAnimation((FiniteAnimationSpec) parcelableSnapshotMutableStateE2.getF(), twoWayConverter, obj, parcelableSnapshotMutableStateE.getF(), animationVector), StructuralEqualityPolicy.a);
            this.j = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
            Lazy lazy = ActualAndroid_androidKt.a;
            this.k = new ParcelableSnapshotMutableLongState(0L);
            this.l = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
            this.m = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
            this.n = animationVector;
            Float f = (Float) VisibilityThresholdsKt.b.get(twoWayConverter);
            if (f != null) {
                float fFloatValue = f.floatValue();
                AnimationVector animationVector2 = (AnimationVector) twoWayConverter.getA().i(obj);
                int iB = animationVector2.b();
                for (int i = 0; i < iB; i++) {
                    animationVector2.e(i, fFloatValue);
                }
                objI = this.f.getB().i(animationVector2);
            }
            this.o = AnimationSpecKt.c(3, objI);
        }

        public static void g(TransitionAnimationState transitionAnimationState, Object obj, boolean z, int i) {
            if ((i & 1) != 0) {
                obj = transitionAnimationState.m.getF();
            }
            Object obj2 = obj;
            int i2 = i & 2;
            if (i2 != 0) {
                z = false;
            }
            AnimationSpec animationSpec = (!z || (((FiniteAnimationSpec) transitionAnimationState.h.getF()) instanceof SpringSpec)) ? (FiniteAnimationSpec) transitionAnimationState.h.getF() : transitionAnimationState.o;
            transitionAnimationState.i.setValue(new TargetBasedAnimation(animationSpec, transitionAnimationState.f, obj2, transitionAnimationState.g.getF(), transitionAnimationState.n));
            Transition transition = Transition.this;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.g;
            parcelableSnapshotMutableState.setValue(Boolean.TRUE);
            if (transition.c()) {
                SnapshotStateList snapshotStateList = transition.h;
                int size = snapshotStateList.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    TransitionAnimationState transitionAnimationState2 = (TransitionAnimationState) snapshotStateList.get(i3);
                    jMax = Math.max(jMax, transitionAnimationState2.c().h);
                    transitionAnimationState2.m.setValue(transitionAnimationState2.c().f(0L));
                    transitionAnimationState2.n = transitionAnimationState2.c().d(0L);
                }
                parcelableSnapshotMutableState.setValue(Boolean.FALSE);
            }
        }

        public final TargetBasedAnimation c() {
            return (TargetBasedAnimation) this.i.getF();
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: getValue */
        public final Object getF() {
            return this.m.getF();
        }

        public final void i(Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec) {
            this.g.setValue(obj2);
            this.h.setValue(finiteAnimationSpec);
            if (Intrinsics.a(c().c, obj) && Intrinsics.a(c().d, obj2)) {
                return;
            }
            g(this, obj, false, 2);
        }

        public final void j(Object obj, FiniteAnimationSpec finiteAnimationSpec) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.g;
            boolean zA = Intrinsics.a(parcelableSnapshotMutableState.getF(), obj);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.l;
            if (!zA || ((Boolean) parcelableSnapshotMutableState2.getF()).booleanValue()) {
                parcelableSnapshotMutableState.setValue(obj);
                this.h.setValue(finiteAnimationSpec);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.j;
                g(this, null, !((Boolean) parcelableSnapshotMutableState3.getF()).booleanValue(), 1);
                Boolean bool = Boolean.FALSE;
                parcelableSnapshotMutableState3.setValue(bool);
                this.k.n(Transition.this.e.a());
                parcelableSnapshotMutableState2.setValue(bool);
            }
        }

        public final String toString() {
            return "current value: " + this.m.getF() + ", target: " + this.g.getF() + ", spec: " + ((FiniteAnimationSpec) this.h.getF());
        }
    }

    public Transition(MutableTransitionState mutableTransitionState, String str, int i) {
        this.a = mutableTransitionState;
        this.b = str;
        this.c = SnapshotStateKt.e(mutableTransitionState.b.getF(), StructuralEqualityPolicy.a);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = mutableTransitionState.b;
        this.d = SnapshotStateKt.e(new SegmentImpl(parcelableSnapshotMutableState.getF(), parcelableSnapshotMutableState.getF()), StructuralEqualityPolicy.a);
        Lazy lazy = ActualAndroid_androidKt.a;
        this.e = new ParcelableSnapshotMutableLongState(0L);
        this.f = new ParcelableSnapshotMutableLongState(Long.MIN_VALUE);
        this.g = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
        this.h = new SnapshotStateList();
        this.i = new SnapshotStateList();
        this.j = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
        this.k = SnapshotStateKt.d(new Function0<Long>() { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Transition transition = this.g;
                SnapshotStateList snapshotStateList = transition.h;
                int size = snapshotStateList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    jMax = Math.max(jMax, ((Transition.TransitionAnimationState) snapshotStateList.get(i2)).c().h);
                }
                SnapshotStateList snapshotStateList2 = transition.i;
                int size2 = snapshotStateList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    jMax = Math.max(jMax, ((Number) ((Transition) snapshotStateList2.get(i3)).k.getF()).longValue());
                }
                return Long.valueOf(jMax);
            }
        });
    }

    public final void a(final Object obj, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(-1493585151);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else if (!c()) {
            g(obj, composerImplO, i2 & 126);
            if (!Intrinsics.a(obj, this.a.a()) || this.f.a() != Long.MIN_VALUE || ((Boolean) this.g.getF()).booleanValue()) {
                composerImplO.e(-561029496);
                boolean zI = composerImplO.I(this);
                Object objF = composerImplO.f();
                if (zI || objF == Composer.Companion.a) {
                    objF = new Transition$animateTo$1$1(this, null);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, this, (Function2) objF);
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$animateTo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    this.g.a(obj, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }

    public final Segment b() {
        return (Segment) this.d.getF();
    }

    public final boolean c() {
        return ((Boolean) this.j.getF()).booleanValue();
    }

    public final void d(float f, long j) {
        long j2;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.f;
        if (parcelableSnapshotMutableLongState.a() == Long.MIN_VALUE) {
            parcelableSnapshotMutableLongState.n(j);
            this.a.a.setValue(Boolean.TRUE);
        }
        this.g.setValue(Boolean.FALSE);
        long jA = j - parcelableSnapshotMutableLongState.a();
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = this.e;
        parcelableSnapshotMutableLongState2.n(jA);
        SnapshotStateList snapshotStateList = this.h;
        int size = snapshotStateList.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList.get(i);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transitionAnimationState.j;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transitionAnimationState.j;
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState3 = transitionAnimationState.k;
            if (!((Boolean) parcelableSnapshotMutableState.getF()).booleanValue()) {
                long jA2 = parcelableSnapshotMutableLongState2.a();
                if (f > 0.0f) {
                    float fA = (jA2 - parcelableSnapshotMutableLongState3.a()) / f;
                    if (Float.isNaN(fA)) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f + ",playTimeNanos: " + jA2 + ", offsetTimeNanos: " + parcelableSnapshotMutableLongState3.a()).toString());
                    }
                    j2 = (long) fA;
                } else {
                    j2 = transitionAnimationState.c().h;
                }
                transitionAnimationState.m.setValue(transitionAnimationState.c().f(j2));
                transitionAnimationState.n = transitionAnimationState.c().d(j2);
                if (transitionAnimationState.c().e(j2)) {
                    parcelableSnapshotMutableState2.setValue(Boolean.TRUE);
                    parcelableSnapshotMutableLongState3.n(0L);
                }
            }
            if (!((Boolean) parcelableSnapshotMutableState2.getF()).booleanValue()) {
                z = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.i;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition transition = (Transition) snapshotStateList2.get(i2);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = transition.c;
            TransitionState transitionState = transition.a;
            if (!Intrinsics.a(parcelableSnapshotMutableState3.getF(), transitionState.a())) {
                transition.d(f, parcelableSnapshotMutableLongState2.a());
            }
            if (!Intrinsics.a(transition.c.getF(), transitionState.a())) {
                z = false;
            }
        }
        if (z) {
            e();
        }
    }

    public final void e() {
        this.f.n(Long.MIN_VALUE);
        TransitionState transitionState = this.a;
        if (transitionState instanceof MutableTransitionState) {
            ((MutableTransitionState) transitionState).b.setValue(this.c.getF());
        }
        this.e.n(0L);
        transitionState.a.setValue(Boolean.FALSE);
    }

    public final void f(Object obj, Object obj2) {
        this.f.n(Long.MIN_VALUE);
        TransitionState transitionState = this.a;
        transitionState.a.setValue(Boolean.FALSE);
        boolean zC = c();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.c;
        if (!zC || !Intrinsics.a(transitionState.a(), obj) || !Intrinsics.a(parcelableSnapshotMutableState.getF(), obj2)) {
            if (!Intrinsics.a(transitionState.a(), obj) && (transitionState instanceof MutableTransitionState)) {
                ((MutableTransitionState) transitionState).b.setValue(obj);
            }
            parcelableSnapshotMutableState.setValue(obj2);
            this.j.setValue(Boolean.TRUE);
            this.d.setValue(new SegmentImpl(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.i;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) snapshotStateList.get(i);
            transition.getClass();
            if (transition.c()) {
                transition.f(transition.a.a(), transition.c.getF());
            }
        }
        SnapshotStateList snapshotStateList2 = this.h;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList2.get(i2);
            transitionAnimationState.m.setValue(transitionAnimationState.c().f(0L));
            transitionAnimationState.n = transitionAnimationState.c().d(0L);
        }
    }

    public final void g(final Object obj, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-583974681);
        int i2 = (i & 14) == 0 ? (composerImplO.I(obj) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else if (!c()) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.c;
            if (!Intrinsics.a(parcelableSnapshotMutableState.getF(), obj)) {
                this.d.setValue(new SegmentImpl(parcelableSnapshotMutableState.getF(), obj));
                TransitionState transitionState = this.a;
                if (!Intrinsics.a(transitionState.a(), parcelableSnapshotMutableState.getF())) {
                    if (!(transitionState instanceof MutableTransitionState)) {
                        j.m("Can only update the current state with MutableTransitionState");
                        return;
                    }
                    ((MutableTransitionState) transitionState).b.setValue(parcelableSnapshotMutableState.getF());
                }
                parcelableSnapshotMutableState.setValue(obj);
                if (this.f.a() == Long.MIN_VALUE) {
                    this.g.setValue(Boolean.TRUE);
                }
                SnapshotStateList snapshotStateList = this.h;
                int size = snapshotStateList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((TransitionAnimationState) snapshotStateList.get(i3)).l.setValue(Boolean.TRUE);
                }
            }
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$updateTarget$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    this.g.g(obj, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.h;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((TransitionAnimationState) snapshotStateList.get(i)) + ", ";
        }
        return str;
    }
}
