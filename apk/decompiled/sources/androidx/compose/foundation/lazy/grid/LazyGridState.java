package androidx.compose.foundation.lazy.grid;

import androidx.collection.MutableScatterMap;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import defpackage.e3;
import defpackage.h9;
import defpackage.y5;
import defpackage.yb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyGridState implements ScrollableState {
    public static final SaverKt$Saver$1 x = ListSaverKt.a(LazyGridState$Companion$Saver$2.g, LazyGridState$Companion$Saver$1.g);
    public final LazyGridScrollPosition a;
    public float d;
    public boolean l;
    public Remeasurement m;
    public final ParcelableSnapshotMutableState u;
    public final ParcelableSnapshotMutableState v;
    public final LazyLayoutPrefetchState w;
    public final ParcelableSnapshotMutableState b = SnapshotStateKt.e(LazyGridStateKt.a, SnapshotStateKt.g());
    public final MutableInteractionSource c = InteractionSourceKt.a();
    public final ParcelableSnapshotMutableIntState e = SnapshotIntStateKt.a(0);
    public Density f = DensityKt.a(1.0f, 1.0f);
    public boolean g = true;
    public final ScrollableState h = ScrollableStateKt.a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1
        {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009b  */
        /* JADX WARN: Code duplicated, block: B:79:0x018b  */
        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            float f;
            Remeasurement remeasurement;
            LazyGridMeasuredLine lazyGridMeasuredLine;
            int i;
            ItemInfo itemInfo;
            LazyLayoutAnimation[] lazyLayoutAnimationArr;
            int i2;
            float f2 = -((Number) obj).floatValue();
            LazyGridState lazyGridState = this.g;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyGridState.b;
            if ((f2 >= 0.0f || lazyGridState.a()) && (f2 <= 0.0f || lazyGridState.c())) {
                float fAbs = Math.abs(lazyGridState.d);
                float f3 = 0.5f;
                float f4 = lazyGridState.d;
                if (fAbs > 0.5f) {
                    yb.h(f4, "entered drag with non-zero pending scroll: ");
                    return null;
                }
                float f5 = f4 + f2;
                lazyGridState.d = f5;
                if (Math.abs(f5) > 0.5f) {
                    LazyGridMeasureResult lazyGridMeasureResult = (LazyGridMeasureResult) parcelableSnapshotMutableState.getF();
                    float f6 = lazyGridState.d;
                    int iB = MathKt.b(f6);
                    int i3 = lazyGridMeasureResult.h;
                    int i4 = lazyGridMeasureResult.g;
                    Orientation orientation = lazyGridMeasureResult.j;
                    List list = lazyGridMeasureResult.f;
                    if (lazyGridMeasureResult.e || list.isEmpty() || (lazyGridMeasuredLine = lazyGridMeasureResult.a) == null) {
                        f = 0.5f;
                        remeasurement = lazyGridState.m;
                        if (remeasurement != null) {
                            remeasurement.i();
                        }
                        lazyGridState.i(f6 - lazyGridState.d, (LazyGridLayoutInfo) parcelableSnapshotMutableState.getF());
                    } else {
                        int i5 = lazyGridMeasuredLine.h;
                        int i6 = lazyGridMeasureResult.b - iB;
                        if (i6 < 0 || i6 >= i5) {
                            f = 0.5f;
                            remeasurement = lazyGridState.m;
                            if (remeasurement != null) {
                                remeasurement.i();
                            }
                            lazyGridState.i(f6 - lazyGridState.d, (LazyGridLayoutInfo) parcelableSnapshotMutableState.getF());
                        } else {
                            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.w(list);
                            LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) CollectionsKt.E(list);
                            if (lazyGridMeasuredItem.u || lazyGridMeasuredItem2.u || (iB >= 0 ? Math.min(i4 - LazyGridSnapLayoutInfoProviderKt.a(lazyGridMeasuredItem, orientation), i3 - LazyGridSnapLayoutInfoProviderKt.a(lazyGridMeasuredItem2, orientation)) <= iB : Math.min((LazyGridSnapLayoutInfoProviderKt.a(lazyGridMeasuredItem, orientation) + lazyGridMeasuredItem.n) - i4, (LazyGridSnapLayoutInfoProviderKt.a(lazyGridMeasuredItem2, orientation) + lazyGridMeasuredItem2.n) - i3) <= (-iB))) {
                                f = 0.5f;
                                remeasurement = lazyGridState.m;
                                if (remeasurement != null) {
                                    remeasurement.i();
                                }
                                lazyGridState.i(f6 - lazyGridState.d, (LazyGridLayoutInfo) parcelableSnapshotMutableState.getF());
                            } else {
                                lazyGridMeasureResult.b -= iB;
                                int size = list.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) list.get(i7);
                                    boolean z = lazyGridMeasuredItem3.c;
                                    if (lazyGridMeasuredItem3.u) {
                                        f3 = f3;
                                        f6 = f6;
                                    } else {
                                        long j = lazyGridMeasuredItem3.r;
                                        if (z) {
                                            int i8 = IntOffset.c;
                                            i = (int) (j >> 32);
                                        } else {
                                            int i9 = IntOffset.c;
                                            i = ((int) (j >> 32)) + iB;
                                        }
                                        lazyGridMeasuredItem3.r = IntOffsetKt.a(i, z ? ((int) (j & 4294967295L)) + iB : (int) (j & 4294967295L));
                                        int size2 = lazyGridMeasuredItem3.i.size();
                                        int i10 = 0;
                                        while (i10 < size2) {
                                            LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator = lazyGridMeasuredItem3.l;
                                            Object obj2 = lazyGridMeasuredItem3.b;
                                            MutableScatterMap mutableScatterMap = lazyGridItemPlacementAnimator.a;
                                            LazyLayoutAnimation lazyLayoutAnimation = (mutableScatterMap.c() || (itemInfo = (ItemInfo) mutableScatterMap.b(obj2)) == null || (lazyLayoutAnimationArr = itemInfo.c) == null) ? null : lazyLayoutAnimationArr[i10];
                                            if (lazyLayoutAnimation != null) {
                                                long j2 = lazyLayoutAnimation.d;
                                                if (z) {
                                                    int i11 = IntOffset.c;
                                                    i2 = (int) (j2 >> 32);
                                                } else {
                                                    int i12 = IntOffset.c;
                                                    i2 = ((int) (j2 >> 32)) + iB;
                                                }
                                                lazyLayoutAnimation.d = IntOffsetKt.a(i2, z ? ((int) (j2 & 4294967295L)) + iB : (int) (j2 & 4294967295L));
                                            } else {
                                                lazyGridMeasureResult = lazyGridMeasureResult;
                                            }
                                            i10++;
                                            i7 = i7;
                                            lazyGridMeasureResult = lazyGridMeasureResult;
                                        }
                                    }
                                    i7++;
                                    f3 = f3;
                                    f6 = f6;
                                    lazyGridMeasureResult = lazyGridMeasureResult;
                                }
                                f = f3;
                                float f7 = f6;
                                lazyGridMeasureResult.d = iB;
                                if (!lazyGridMeasureResult.c && iB > 0) {
                                    lazyGridMeasureResult.c = true;
                                }
                                lazyGridState.f(lazyGridMeasureResult, true);
                                lazyGridState.t.setValue(Unit.a);
                                lazyGridState.i(f7 - lazyGridState.d, lazyGridMeasureResult);
                            }
                        }
                    }
                } else {
                    f = 0.5f;
                }
                if (Math.abs(lazyGridState.d) > f) {
                    f2 -= lazyGridState.d;
                    lazyGridState.d = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            return Float.valueOf(-f2);
        }
    });
    public final boolean i = true;
    public int j = -1;
    public final MutableVector k = new MutableVector(new LazyLayoutPrefetchState.PrefetchHandle[16]);
    public final LazyGridState$remeasurementModifier$1 n = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1
        @Override // androidx.compose.ui.layout.RemeasurementModifier
        public final void C0(LayoutNode layoutNode) {
            this.f.m = layoutNode;
        }
    };
    public final AwaitFirstLayoutModifier o = new AwaitFirstLayoutModifier();
    public final ParcelableSnapshotMutableState p = SnapshotStateKt.e(LazyGridState$prefetchInfoRetriever$2.g, StructuralEqualityPolicy.a);
    public final LazyGridItemPlacementAnimator q = new LazyGridItemPlacementAnimator();
    public final LazyLayoutBeyondBoundsInfo r = new LazyLayoutBeyondBoundsInfo();
    public final LazyLayoutPinnedItemList s = new LazyLayoutPinnedItemList();
    public final MutableState t = ObservableScopeInvalidator.a();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1] */
    public LazyGridState(int i, int i2) {
        this.a = new LazyGridScrollPosition(i, i2);
        Boolean bool = Boolean.FALSE;
        this.u = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.v = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.w = new LazyLayoutPrefetchState();
    }

    public static Object j(LazyGridState lazyGridState, int i, SuspendLambda suspendLambda) {
        lazyGridState.getClass();
        Object objD = lazyGridState.d(MutatePriority.f, new LazyGridState$scrollToItem$2(lazyGridState, i, null), suspendLambda);
        return objD == CoroutineSingletons.f ? objD : Unit.a;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean a() {
        return ((Boolean) this.u.getF()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean b() {
        return this.h.b();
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
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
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
            androidx.compose.foundation.lazy.grid.LazyGridState r6 = r0.i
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
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r9 = r6.o
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L55
            goto L65
        L55:
            androidx.compose.foundation.gestures.ScrollableState r6 = r6.h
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float e(float f) {
        return this.h.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    public final void f(LazyGridMeasureResult lazyGridMeasureResult, boolean z) {
        Object obj;
        int i;
        int s;
        List list = lazyGridMeasureResult.f;
        float f = this.d;
        float f2 = lazyGridMeasureResult.d;
        LazyGridMeasuredLine lazyGridMeasuredLine = lazyGridMeasureResult.a;
        this.d = f - f2;
        this.b.setValue(lazyGridMeasureResult);
        LazyGridScrollPosition lazyGridScrollPosition = this.a;
        if (z) {
            int i2 = lazyGridMeasureResult.b;
            if (i2 < 0.0f) {
                lazyGridScrollPosition.getClass();
                y5.k("scrollOffset should be non-negative (", i2, 41);
                return;
            }
            lazyGridScrollPosition.b.m(i2);
        } else {
            lazyGridScrollPosition.getClass();
            if (lazyGridMeasuredLine != null) {
                LazyGridMeasuredItem[] lazyGridMeasuredItemArr = lazyGridMeasuredLine.b;
                LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr.length == 0 ? null : lazyGridMeasuredItemArr[0];
                if (lazyGridMeasuredItem != null) {
                    obj = lazyGridMeasuredItem.b;
                } else {
                    obj = null;
                }
            } else {
                obj = null;
            }
            lazyGridScrollPosition.d = obj;
            if (lazyGridScrollPosition.c || lazyGridMeasureResult.i > 0) {
                lazyGridScrollPosition.c = true;
                int i3 = lazyGridMeasureResult.b;
                if (i3 < 0.0f) {
                    h9.g(e3.i("scrollOffset should be non-negative (", i3, ')'));
                    return;
                }
                if (lazyGridMeasuredLine != null) {
                    LazyGridMeasuredItem[] lazyGridMeasuredItemArr2 = lazyGridMeasuredLine.b;
                    LazyGridMeasuredItem lazyGridMeasuredItem2 = lazyGridMeasuredItemArr2.length != 0 ? lazyGridMeasuredItemArr2[0] : null;
                    if (lazyGridMeasuredItem2 != null) {
                        i = lazyGridMeasuredItem2.a;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                lazyGridScrollPosition.a(i, i3);
            }
            if (this.j != -1 && !list.isEmpty()) {
                if (this.l) {
                    LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.E(list);
                    s = (this.g ? lazyGridItemInfo.getS() : lazyGridItemInfo.getT()) + 1;
                } else {
                    LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.w(list);
                    s = (this.g ? lazyGridItemInfo2.getS() : lazyGridItemInfo2.getT()) - 1;
                }
                if (this.j != s) {
                    this.j = -1;
                    MutableVector mutableVector = this.k;
                    int i4 = mutableVector.h;
                    if (i4 > 0) {
                        Object[] objArr = mutableVector.f;
                        int i5 = 0;
                        do {
                            ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i5]).cancel();
                            i5++;
                        } while (i5 < i4);
                    }
                    mutableVector.h();
                }
            }
        }
        this.v.setValue(Boolean.valueOf(((lazyGridMeasuredLine != null ? lazyGridMeasuredLine.a : 0) == 0 && lazyGridMeasureResult.b == 0) ? false : true));
        this.u.setValue(Boolean.valueOf(lazyGridMeasureResult.c));
    }

    public final int g() {
        return this.a.a.f();
    }

    public final LazyGridLayoutInfo h() {
        return (LazyGridLayoutInfo) this.b.getF();
    }

    public final void i(float f, LazyGridLayoutInfo lazyGridLayoutInfo) {
        int s;
        int a;
        int i;
        if (this.i && !lazyGridLayoutInfo.getF().isEmpty()) {
            boolean z = f < 0.0f;
            if (z) {
                LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.E(lazyGridLayoutInfo.getF());
                s = (this.g ? lazyGridItemInfo.getS() : lazyGridItemInfo.getT()) + 1;
                a = ((LazyGridItemInfo) CollectionsKt.E(lazyGridLayoutInfo.getF())).getA() + 1;
            } else {
                LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.w(lazyGridLayoutInfo.getF());
                s = (this.g ? lazyGridItemInfo2.getS() : lazyGridItemInfo2.getT()) - 1;
                a = ((LazyGridItemInfo) CollectionsKt.w(lazyGridLayoutInfo.getF())).getA() - 1;
            }
            if (s == this.j || a < 0 || a >= lazyGridLayoutInfo.getI()) {
                return;
            }
            boolean z2 = this.l;
            MutableVector mutableVector = this.k;
            if (z2 != z && (i = mutableVector.h) > 0) {
                Object[] objArr = mutableVector.f;
                int i2 = 0;
                do {
                    ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i2]).cancel();
                    i2++;
                } while (i2 < i);
            }
            this.l = z;
            this.j = s;
            mutableVector.h();
            List list = (List) ((Function1) this.p.getF()).i(Integer.valueOf(s));
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Pair pair = (Pair) list.get(i3);
                mutableVector.c(this.w.a(((Constraints) pair.g).a, ((Number) pair.f).intValue()));
            }
        }
    }
}
