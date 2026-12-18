package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import defpackage.e3;
import defpackage.h9;
import defpackage.y5;
import defpackage.yb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyListState implements ScrollableState {
    public static final SaverKt$Saver$1 A = ListSaverKt.a(LazyListState$Companion$Saver$2.g, LazyListState$Companion$Saver$1.g);
    public boolean a;
    public LazyListMeasureResult b;
    public final LazyListScrollPosition c;
    public float g;
    public LazyLayoutPrefetchState.PrefetchHandle l;
    public boolean m;
    public Remeasurement n;
    public final ParcelableSnapshotMutableState u;
    public final ParcelableSnapshotMutableState v;
    public final MutableState w;
    public final LazyLayoutPrefetchState x;
    public ContextScope y;
    public AnimationState z;
    public final LazyListAnimateScrollScope d = new LazyListAnimateScrollScope(this);
    public final ParcelableSnapshotMutableState e = SnapshotStateKt.e(LazyListStateKt.a, SnapshotStateKt.g());
    public final MutableInteractionSource f = InteractionSourceKt.a();
    public Density h = DensityKt.a(1.0f, 1.0f);
    public final ScrollableState i = ScrollableStateKt.a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.LazyListState$scrollableState$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            float f = -((Number) obj).floatValue();
            LazyListState lazyListState = this.g;
            if ((f >= 0.0f || lazyListState.a()) && (f <= 0.0f || lazyListState.c())) {
                float fAbs = Math.abs(lazyListState.g);
                float f2 = lazyListState.g;
                if (fAbs > 0.5f) {
                    yb.h(f2, "entered drag with non-zero pending scroll: ");
                    return null;
                }
                float f3 = f2 + f;
                lazyListState.g = f3;
                if (Math.abs(f3) > 0.5f) {
                    LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) lazyListState.e.getF();
                    float f4 = lazyListState.g;
                    int iB = MathKt.b(f4);
                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState.b;
                    boolean zL = lazyListMeasureResult.l(iB, !lazyListState.a);
                    if (zL && lazyListMeasureResult2 != null) {
                        zL = lazyListMeasureResult2.l(iB, true);
                    }
                    if (zL) {
                        lazyListState.g(lazyListMeasureResult, lazyListState.a, true);
                        lazyListState.w.setValue(Unit.a);
                        lazyListState.k(f4 - lazyListState.g, lazyListMeasureResult);
                    } else {
                        Remeasurement remeasurement = lazyListState.n;
                        if (remeasurement != null) {
                            remeasurement.i();
                        }
                        lazyListState.k(f4 - lazyListState.g, lazyListState.j());
                    }
                }
                if (Math.abs(lazyListState.g) > 0.5f) {
                    f -= lazyListState.g;
                    lazyListState.g = 0.0f;
                }
            } else {
                f = 0.0f;
            }
            return Float.valueOf(-f);
        }
    });
    public final boolean j = true;
    public int k = -1;
    public final LazyListState$remeasurementModifier$1 o = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1
        @Override // androidx.compose.ui.layout.RemeasurementModifier
        public final void C0(LayoutNode layoutNode) {
            this.f.n = layoutNode;
        }
    };
    public final AwaitFirstLayoutModifier p = new AwaitFirstLayoutModifier();
    public final LazyListItemAnimator q = new LazyListItemAnimator();
    public final LazyLayoutBeyondBoundsInfo r = new LazyLayoutBeyondBoundsInfo();
    public long s = ConstraintsKt.b(0, 0, 15);
    public final LazyLayoutPinnedItemList t = new LazyLayoutPinnedItemList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1] */
    public LazyListState(int i, int i2) {
        this.c = new LazyListScrollPosition(i, i2);
        Boolean bool = Boolean.FALSE;
        this.u = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.v = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.w = ObservableScopeInvalidator.a();
        this.x = new LazyLayoutPrefetchState();
        TwoWayConverter twoWayConverter = VectorConvertersKt.a;
        Float fValueOf = Float.valueOf(0.0f);
        this.z = new AnimationState(twoWayConverter, fValueOf, (AnimationVector) twoWayConverter.getA().i(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object f(LazyListState lazyListState, int i, SuspendLambda suspendLambda) {
        Object objA = LazyAnimateScrollKt.a(lazyListState.d, i, lazyListState.h, suspendLambda);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public static Object l(LazyListState lazyListState, int i, SuspendLambda suspendLambda) {
        lazyListState.getClass();
        Object objD = lazyListState.d(MutatePriority.f, new LazyListState$scrollToItem$2(lazyListState, i, null), suspendLambda);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean a() {
        return ((Boolean) this.u.getF()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean b() {
        return this.i.b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean c() {
        return ((Boolean) this.v.getF()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r6.d(r7, r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r9)
            goto L66
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r5
        L31:
            kotlin.coroutines.jvm.internal.SuspendLambda r6 = r0.k
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.foundation.MutatePriority r7 = r0.j
            androidx.compose.foundation.lazy.LazyListState r6 = r0.i
            kotlin.ResultKt.b(r9)
            goto L55
        L3e:
            kotlin.ResultKt.b(r9)
            r0.i = r6
            r0.j = r7
            r9 = r8
            kotlin.coroutines.jvm.internal.SuspendLambda r9 = (kotlin.coroutines.jvm.internal.SuspendLambda) r9
            r0.k = r9
            r0.n = r4
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r9 = r6.p
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L55
            goto L65
        L55:
            androidx.compose.foundation.gestures.ScrollableState r6 = r6.i
            r0.i = r5
            r0.j = r5
            r0.k = r5
            r0.n = r3
            java.lang.Object r6 = r6.d(r7, r8, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListState.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float e(float f) {
        return this.i.e(f);
    }

    public final void g(LazyListMeasureResult lazyListMeasureResult, boolean z, boolean z2) {
        List list = lazyListMeasureResult.g;
        LazyListMeasuredItem lazyListMeasuredItem = lazyListMeasureResult.a;
        if (!z && this.a) {
            this.b = lazyListMeasureResult;
            return;
        }
        boolean z3 = true;
        if (z) {
            this.a = true;
        }
        LazyListScrollPosition lazyListScrollPosition = this.c;
        if (z2) {
            int i = lazyListMeasureResult.b;
            if (i < 0.0f) {
                lazyListScrollPosition.getClass();
                y5.k("scrollOffset should be non-negative (", i, 41);
                return;
            }
            lazyListScrollPosition.b.m(i);
        } else {
            lazyListScrollPosition.getClass();
            lazyListScrollPosition.d = lazyListMeasuredItem != null ? lazyListMeasuredItem.l : null;
            if (lazyListScrollPosition.c || lazyListMeasureResult.j > 0) {
                lazyListScrollPosition.c = true;
                int i2 = lazyListMeasureResult.b;
                if (i2 < 0.0f) {
                    h9.g(e3.i("scrollOffset should be non-negative (", i2, ')'));
                    return;
                }
                lazyListScrollPosition.a(lazyListMeasuredItem != null ? lazyListMeasuredItem.a : 0, i2);
            }
            if (this.k != -1 && !list.isEmpty()) {
                if (this.k != (this.m ? ((LazyListItemInfo) CollectionsKt.E(list)).getA() + 1 : ((LazyListItemInfo) CollectionsKt.w(list)).getA() - 1)) {
                    this.k = -1;
                    LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = this.l;
                    if (prefetchHandle != null) {
                        prefetchHandle.cancel();
                    }
                    this.l = null;
                }
            }
        }
        if ((lazyListMeasuredItem != null ? lazyListMeasuredItem.a : 0) == 0 && lazyListMeasureResult.b == 0) {
            z3 = false;
        }
        this.v.setValue(Boolean.valueOf(z3));
        this.u.setValue(Boolean.valueOf(lazyListMeasureResult.c));
        this.g -= lazyListMeasureResult.d;
        this.e.setValue(lazyListMeasureResult);
        if (z) {
            float f = lazyListMeasureResult.e;
            Density density = this.h;
            LazyListMeasureResult lazyListMeasureResult2 = LazyListStateKt.a;
            if (f <= density.G0(1.0f)) {
                return;
            }
            Snapshot snapshotA = Snapshot.Companion.a();
            try {
                Snapshot snapshotJ = snapshotA.j();
                try {
                    float fFloatValue = ((Number) this.z.g.getF()).floatValue();
                    AnimationState animationState = this.z;
                    if (animationState.isRunning) {
                        this.z = AnimationStateKt.b(animationState, fFloatValue - f, 0.0f, 30);
                        ContextScope contextScope = this.y;
                        if (contextScope != null) {
                            BuildersKt.c(contextScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3);
                        }
                    } else {
                        this.z = new AnimationState(VectorConvertersKt.a, Float.valueOf(-f), null, 60);
                        ContextScope contextScope2 = this.y;
                        if (contextScope2 != null) {
                            BuildersKt.c(contextScope2, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3);
                        }
                    }
                    Snapshot.p(snapshotJ);
                    snapshotA.c();
                } catch (Throwable th) {
                    Snapshot.p(snapshotJ);
                    throw th;
                }
            } catch (Throwable th2) {
                snapshotA.c();
                throw th2;
            }
        }
    }

    public final int h() {
        return this.c.a.f();
    }

    public final int i() {
        return this.c.b.f();
    }

    public final LazyListLayoutInfo j() {
        return (LazyListLayoutInfo) this.e.getF();
    }

    public final void k(float f, LazyListLayoutInfo lazyListLayoutInfo) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        if (this.j && !lazyListLayoutInfo.getG().isEmpty()) {
            boolean z = f < 0.0f;
            int index = z ? ((LazyListItemInfo) CollectionsKt.E(lazyListLayoutInfo.getG())).getA() + 1 : ((LazyListItemInfo) CollectionsKt.w(lazyListLayoutInfo.getG())).getA() - 1;
            if (index == this.k || index < 0 || index >= lazyListLayoutInfo.getJ()) {
                return;
            }
            if (this.m != z && (prefetchHandle = this.l) != null) {
                prefetchHandle.cancel();
            }
            this.m = z;
            this.k = index;
            this.l = this.x.a(this.s, index);
        }
    }
}
