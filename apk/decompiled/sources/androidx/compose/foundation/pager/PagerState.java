package androidx.compose.foundation.pager;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@ExperimentalFoundationApi
@SourceDebugExtension
public abstract class PagerState implements ScrollableState {
    public final MutableState A;
    public final ParcelableSnapshotMutableState B;
    public final ParcelableSnapshotMutableState C;
    public final ParcelableSnapshotMutableState a;
    public final ParcelableSnapshotMutableFloatState b;
    public final PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1 c;
    public final ParcelableSnapshotMutableState d;
    public final PagerScrollPosition e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public final ScrollableState k;
    public final boolean l;
    public int m;
    public LazyLayoutPrefetchState.PrefetchHandle n;
    public boolean o;
    public final ParcelableSnapshotMutableState p;
    public final Density q;
    public final MutableInteractionSource r;
    public final ParcelableSnapshotMutableIntState s;
    public final ParcelableSnapshotMutableIntState t;
    public final State u;
    public final State v;
    public final LazyLayoutPrefetchState w;
    public final AwaitFirstLayoutModifier x;
    public final ParcelableSnapshotMutableState y;
    public final long z;

    public PagerState(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            throw new IllegalArgumentException(("initialPageOffsetFraction " + f + " is not within the range -0.5 to 0.5").toString());
        }
        this.a = SnapshotStateKt.e(new Offset(Offset.b), StructuralEqualityPolicy.a);
        this.b = PrimitiveSnapshotStateKt.a(0.0f);
        this.c = new PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1(this);
        Boolean bool = Boolean.FALSE;
        this.d = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.e = new PagerScrollPosition(i, f, this);
        this.f = i;
        this.h = Integer.MAX_VALUE;
        this.k = ScrollableStateKt.a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.pager.PagerState$scrollableState$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:101:0x01e5  */
            /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
            /* JADX WARN: Code duplicated, block: B:104:0x01ed  */
            /* JADX WARN: Code duplicated, block: B:107:0x0207  */
            /* JADX WARN: Code duplicated, block: B:53:0x0127 A[PHI: r22
  0x0127: PHI (r22v4 int) = (r22v2 int), (r22v5 int) binds: [B:52:0x0125, B:47:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                float fL;
                Remeasurement remeasurement;
                int i2;
                boolean z;
                int i3;
                float fFloatValue = ((Number) obj).floatValue();
                PagerState pagerState = this.g;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = pagerState.p;
                PagerScrollPosition pagerScrollPosition = pagerState.e;
                float f2 = pagerScrollPosition.b.f();
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = pagerScrollPosition.c;
                float fD = parcelableSnapshotMutableFloatState.d() + f2;
                PagerState pagerState2 = pagerScrollPosition.a;
                float fB = MathKt.b(fD * pagerState2.l());
                float f3 = fB + fFloatValue + pagerState.i;
                float fB2 = RangesKt.b(f3, 0.0f, pagerState.h);
                boolean z2 = f3 == fB2;
                float f4 = fB2 - fB;
                pagerState.j = f4;
                if (Math.abs(f4) != 0.0f) {
                    pagerState.d.setValue(Boolean.valueOf(f4 > 0.0f));
                }
                int iB = MathKt.b(f4);
                PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) parcelableSnapshotMutableState.getF();
                int i4 = -iB;
                int i5 = pagerMeasureResult.g;
                MeasuredPage measuredPage = pagerMeasureResult.i;
                int i6 = pagerMeasureResult.c;
                int i7 = pagerMeasureResult.b;
                int i8 = pagerMeasureResult.f;
                List list = pagerMeasureResult.a;
                int i9 = i7 + i6;
                boolean z3 = z2;
                if (pagerMeasureResult.n || list.isEmpty() || measuredPage == null || (i2 = pagerMeasureResult.l - i4) < 0 || i2 >= i9) {
                    if (pagerState2.l() == 0) {
                        fL = 0.0f;
                    } else {
                        fL = iB / pagerState2.l();
                    }
                    parcelableSnapshotMutableFloatState.l(parcelableSnapshotMutableFloatState.d() + fL);
                    remeasurement = (Remeasurement) pagerState.y.getF();
                    if (remeasurement != null) {
                        remeasurement.i();
                    }
                } else {
                    float f5 = i9 != 0 ? i4 / i9 : 0.0f;
                    float f6 = pagerMeasureResult.k - f5;
                    if (pagerMeasureResult.j == null || f6 >= 0.5f || f6 <= -0.5f) {
                        if (pagerState2.l() == 0) {
                            fL = 0.0f;
                        } else {
                            fL = iB / pagerState2.l();
                        }
                        parcelableSnapshotMutableFloatState.l(parcelableSnapshotMutableFloatState.d() + fL);
                        remeasurement = (Remeasurement) pagerState.y.getF();
                        if (remeasurement != null) {
                            remeasurement.i();
                        }
                    } else {
                        MeasuredPage measuredPage2 = (MeasuredPage) CollectionsKt.w(list);
                        float f7 = f5;
                        MeasuredPage measuredPage3 = (MeasuredPage) CollectionsKt.E(list);
                        if (i4 >= 0 ? Math.min(i8 - measuredPage2.j, i5 - measuredPage3.j) <= i4 : Math.min((measuredPage2.j + i9) - i8, (measuredPage3.j + i9) - i5) <= (-i4)) {
                            if (pagerState2.l() == 0) {
                                fL = 0.0f;
                            } else {
                                fL = iB / pagerState2.l();
                            }
                            parcelableSnapshotMutableFloatState.l(parcelableSnapshotMutableFloatState.d() + fL);
                            remeasurement = (Remeasurement) pagerState.y.getF();
                            if (remeasurement != null) {
                                remeasurement.i();
                            }
                        } else {
                            pagerMeasureResult.k -= f7;
                            pagerMeasureResult.l -= i4;
                            int size = list.size();
                            int i10 = 0;
                            while (i10 < size) {
                                MeasuredPage measuredPage4 = (MeasuredPage) list.get(i10);
                                measuredPage4.j += i4;
                                int[] iArr = measuredPage4.i;
                                List list2 = list;
                                int length = iArr.length;
                                int i11 = size;
                                int i12 = 0;
                                while (i12 < length) {
                                    int i13 = length;
                                    boolean z4 = measuredPage4.h;
                                    if (z4) {
                                        i3 = i12;
                                        if (i12 % 2 == 1) {
                                            iArr[i3] = iArr[i3] + i4;
                                        }
                                        i12 = i3 + 1;
                                        length = i13;
                                    } else {
                                        i3 = i12;
                                    }
                                    if (!z4 && i3 % 2 == 0) {
                                        iArr[i3] = iArr[i3] + i4;
                                    }
                                    i12 = i3 + 1;
                                    length = i13;
                                }
                                i10++;
                                size = i11;
                                list = list2;
                            }
                            if (pagerMeasureResult.m || i4 <= 0) {
                                z = true;
                            } else {
                                z = true;
                                pagerMeasureResult.m = true;
                            }
                            pagerScrollPosition.c.l(pagerMeasureResult.k);
                            parcelableSnapshotMutableState.setValue(pagerMeasureResult);
                            pagerState.B.setValue(Boolean.valueOf(pagerMeasureResult.m));
                            if ((measuredPage != null ? measuredPage.a : 0) == 0 && pagerMeasureResult.l == 0) {
                                z = false;
                            }
                            pagerState.C.setValue(Boolean.valueOf(z));
                            if (measuredPage != null) {
                                pagerState.f = measuredPage.a;
                            }
                            pagerState.g = pagerMeasureResult.l;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    if (Math.abs(pagerState.j) > 0.5f && pagerState.l && pagerState.o(pagerState.j)) {
                                        pagerState.p(pagerState.j, pagerMeasureResult);
                                    }
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    int iJ = pagerState.j();
                                    PagerMeasureResult pagerMeasureResult2 = PagerStateKt.a;
                                    int iE = (((((i7 + i6) * iJ) + (-i8)) + pagerMeasureResult.d) - i6) - ((int) (pagerMeasureResult.e == Orientation.f ? pagerMeasureResult.e() & 4294967295L : pagerMeasureResult.e() >> 32));
                                    if (iE < 0) {
                                        iE = 0;
                                    }
                                    pagerState.h = iE;
                                    pagerState.A.setValue(Unit.a);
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
                }
                pagerState.i = f4 - iB;
                return Float.valueOf(!z3 ? f4 : fFloatValue);
            }
        });
        this.l = true;
        this.m = -1;
        this.p = SnapshotStateKt.e(PagerStateKt.a, SnapshotStateKt.g());
        this.q = PagerStateKt.b;
        this.r = InteractionSourceKt.a();
        this.s = SnapshotIntStateKt.a(-1);
        this.t = SnapshotIntStateKt.a(i);
        this.u = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<Integer>() { // from class: androidx.compose.foundation.pager.PagerState$settledPage$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagerState pagerState = this.g;
                return Integer.valueOf(pagerState.k.b() ? pagerState.t.f() : pagerState.g());
            }
        });
        this.v = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<Integer>() { // from class: androidx.compose.foundation.pager.PagerState$targetPage$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iB;
                PagerState pagerState = this.g;
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = pagerState.s;
                ScrollableState scrollableState = pagerState.k;
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = pagerState.b;
                if (!scrollableState.b()) {
                    iB = pagerState.g();
                } else if (parcelableSnapshotMutableIntState.f() != -1) {
                    iB = parcelableSnapshotMutableIntState.f();
                } else if (parcelableSnapshotMutableFloatState.d() == 0.0f) {
                    float fAbs = Math.abs(pagerState.h());
                    Density density = pagerState.q;
                    PagerMeasureResult pagerMeasureResult = PagerStateKt.a;
                    if (fAbs >= Math.abs(Math.min(density.G0(56.0f), pagerState.k() / 2.0f) / pagerState.k())) {
                        boolean zBooleanValue = ((Boolean) pagerState.d.getF()).booleanValue();
                        int i2 = pagerState.f;
                        iB = zBooleanValue ? i2 + 1 : i2;
                    } else {
                        iB = pagerState.g();
                    }
                } else {
                    iB = MathKt.b(parcelableSnapshotMutableFloatState.d() / pagerState.l()) + pagerState.g();
                }
                return Integer.valueOf(pagerState.f(iB));
            }
        });
        this.w = new LazyLayoutPrefetchState();
        new LazyLayoutBeyondBoundsInfo();
        this.x = new AwaitFirstLayoutModifier();
        this.y = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.z = ConstraintsKt.b(0, 0, 15);
        new LazyLayoutPinnedItemList();
        this.A = ObservableScopeInvalidator.a();
        this.B = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.C = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (r10.d(r8, r9, r0) == r1) goto L27;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object q(androidx.compose.foundation.pager.PagerState r7, androidx.compose.foundation.MutatePriority r8, kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.pager.PagerState$scroll$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = (androidx.compose.foundation.pager.PagerState$scroll$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = new androidx.compose.foundation.pager.PagerState$scroll$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            kotlin.Unit r3 = kotlin.Unit.a
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2f
            androidx.compose.foundation.pager.PagerState r7 = r0.i
            kotlin.ResultKt.b(r10)
            goto L7f
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r4
        L35:
            kotlin.coroutines.jvm.internal.SuspendLambda r7 = r0.k
            r9 = r7
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            androidx.compose.foundation.MutatePriority r8 = r0.j
            androidx.compose.foundation.pager.PagerState r7 = r0.i
            kotlin.ResultKt.b(r10)
            goto L5d
        L42:
            kotlin.ResultKt.b(r10)
            r0.i = r7
            r0.j = r8
            r10 = r9
            kotlin.coroutines.jvm.internal.SuspendLambda r10 = (kotlin.coroutines.jvm.internal.SuspendLambda) r10
            r0.k = r10
            r0.n = r6
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r10 = r7.x
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r1) goto L59
            goto L5a
        L59:
            r10 = r3
        L5a:
            if (r10 != r1) goto L5d
            goto L7e
        L5d:
            androidx.compose.foundation.gestures.ScrollableState r10 = r7.k
            boolean r10 = r10.b()
            if (r10 != 0) goto L6e
            int r10 = r7.g()
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r2 = r7.t
            r2.m(r10)
        L6e:
            androidx.compose.foundation.gestures.ScrollableState r10 = r7.k
            r0.i = r7
            r0.j = r4
            r0.k = r4
            r0.n = r5
            java.lang.Object r8 = r10.d(r8, r9, r0)
            if (r8 != r1) goto L7f
        L7e:
            return r1
        L7f:
            r8 = -1
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r7 = r7.s
            r7.m(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.q(androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean a() {
        return ((Boolean) this.B.getF()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean b() {
        return this.k.b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean c() {
        return ((Boolean) this.C.getF()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return q(this, mutatePriority, function2, continuation);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float e(float f) {
        return this.k.e(f);
    }

    public final int f(int i) {
        if (j() > 0) {
            return RangesKt.c(i, 0, j() - 1);
        }
        return 0;
    }

    public final int g() {
        return this.e.b.f();
    }

    public final float h() {
        return this.e.c.d();
    }

    public final PagerLayoutInfo i() {
        return (PagerLayoutInfo) this.p.getF();
    }

    public abstract int j();

    public final int k() {
        return ((PagerMeasureResult) this.p.getF()).b;
    }

    public final int l() {
        return m() + k();
    }

    public final int m() {
        return ((PagerMeasureResult) this.p.getF()).c;
    }

    public final long n() {
        return ((Offset) this.a.getF()).a;
    }

    public final boolean o(float f) {
        if (i().getE() == Orientation.f) {
            if (Math.signum(f) == Math.signum(-Offset.e(n()))) {
                return true;
            }
        } else if (Math.signum(f) == Math.signum(-Offset.d(n()))) {
            return true;
        }
        return ((int) Offset.d(n())) == 0 && ((int) Offset.e(n())) == 0;
    }

    public final void p(float f, PagerMeasureResult pagerMeasureResult) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        int i = pagerMeasureResult.h;
        List list = pagerMeasureResult.a;
        if (this.l && !list.isEmpty()) {
            boolean z = f > 0.0f;
            int a = z ? i + ((PageInfo) CollectionsKt.E(list)).getA() + 1 : (((PageInfo) CollectionsKt.w(list)).getA() - i) - 1;
            if (a == this.m || a < 0 || a >= j()) {
                return;
            }
            if (this.o != z && (prefetchHandle = this.n) != null) {
                prefetchHandle.cancel();
            }
            this.o = z;
            this.m = a;
            this.n = this.w.a(this.z, a);
        }
    }
}
