package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition;", "", "TransitionAnimationState", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InfiniteTransition {
    public final MutableVector a = new MutableVector(new TransitionAnimationState[16]);
    public final ParcelableSnapshotMutableState b = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
    public long c = Long.MIN_VALUE;
    public final ParcelableSnapshotMutableState d = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class TransitionAnimationState<T, V extends AnimationVector> implements State<T> {
        public Number f;
        public Number g;
        public final TwoWayConverter h;
        public final ParcelableSnapshotMutableState i;
        public AnimationSpec j;
        public TargetBasedAnimation k;
        public boolean l;
        public boolean m;
        public long n;

        public TransitionAnimationState(Number number, Number number2, TwoWayConverter twoWayConverter, InfiniteRepeatableSpec infiniteRepeatableSpec) {
            this.f = number;
            this.g = number2;
            this.h = twoWayConverter;
            this.i = SnapshotStateKt.e(number, StructuralEqualityPolicy.a);
            this.j = infiniteRepeatableSpec;
            this.k = new TargetBasedAnimation(infiniteRepeatableSpec, twoWayConverter, this.f, this.g, null);
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: getValue */
        public final Object getF() {
            return this.i.getF();
        }
    }

    public final void a(final int i, Composer composer) {
        ComposerImpl composerImplO = composer.o(-318043801);
        composerImplO.e(-492369756);
        Object objF = composerImplO.f();
        if (objF == Composer.Companion.a) {
            objF = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
            composerImplO.C(objF);
        }
        composerImplO.T(false);
        MutableState mutableState = (MutableState) objF;
        if (((Boolean) this.d.getF()).booleanValue() || ((Boolean) this.b.getF()).booleanValue()) {
            EffectsKt.c(composerImplO, this, new InfiniteTransition$run$1(mutableState, this, null));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.animation.core.InfiniteTransition$run$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(9);
                    this.g.a(iA, (Composer) obj);
                    return Unit.a;
                }
            };
        }
    }
}
