package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.MutableScatterMap;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import defpackage.yb;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyStaggeredGridState implements ScrollableState {
    public static final /* synthetic */ int w = 0;
    public final LazyStaggeredGridScrollPosition a;
    public final ParcelableSnapshotMutableState b = SnapshotStateKt.e(LazyStaggeredGridMeasureResultKt.a, SnapshotStateKt.g());
    public final LazyStaggeredGridLaneInfo c = new LazyStaggeredGridLaneInfo();
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public Remeasurement f;
    public final AwaitFirstLayoutModifier g;
    public final LazyLayoutBeyondBoundsInfo h;
    public final boolean i;
    public final LazyLayoutPrefetchState j;
    public final ScrollableState k;
    public float l;
    public boolean m;
    public LazyStaggeredGridSlots n;
    public LazyStaggeredGridSpanProvider o;
    public int p;
    public final LinkedHashMap q;
    public final Density r;
    public final MutableInteractionSource s;
    public final LazyLayoutPinnedItemList t;
    public final LazyStaggeredGridItemPlacementAnimator u;
    public final MutableState v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        ListSaverKt.a(LazyStaggeredGridState$Companion$Saver$2.g, LazyStaggeredGridState$Companion$Saver$1.g);
    }

    public LazyStaggeredGridState(int[] iArr, int[] iArr2) {
        this.a = new LazyStaggeredGridScrollPosition(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(2, this, LazyStaggeredGridState.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0));
        Boolean bool = Boolean.FALSE;
        this.d = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.e = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1
            @Override // androidx.compose.ui.layout.RemeasurementModifier
            public final void C0(LayoutNode layoutNode) {
                this.f.f = layoutNode;
            }
        };
        this.g = new AwaitFirstLayoutModifier();
        this.h = new LazyLayoutBeyondBoundsInfo();
        this.i = true;
        this.j = new LazyLayoutPrefetchState();
        this.k = ScrollableStateKt.a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:128:0x00b9 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:129:0x00b9 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:130:0x00d7 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:131:0x00d7 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:132:0x00d7 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
            /* JADX WARN: Code duplicated, block: B:51:0x00c3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                float f;
                boolean z;
                ItemInfo itemInfo;
                LazyLayoutAnimation[] lazyLayoutAnimationArr;
                char c;
                int i;
                float f2 = -((Number) obj).floatValue();
                LazyStaggeredGridState lazyStaggeredGridState = this.g;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyStaggeredGridState.b;
                if ((f2 >= 0.0f || lazyStaggeredGridState.a()) && (f2 <= 0.0f || lazyStaggeredGridState.c())) {
                    float fAbs = Math.abs(lazyStaggeredGridState.l);
                    float f3 = lazyStaggeredGridState.l;
                    if (fAbs > 0.5f) {
                        yb.h(f3, "entered drag with non-zero pending scroll: ");
                        return null;
                    }
                    float f4 = f3 + f2;
                    lazyStaggeredGridState.l = f4;
                    if (Math.abs(f4) > 0.5f) {
                        LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult = (LazyStaggeredGridMeasureResult) parcelableSnapshotMutableState.getF();
                        float f5 = lazyStaggeredGridState.l;
                        int iB = MathKt.b(f5);
                        int i2 = lazyStaggeredGridMeasureResult.j;
                        int i3 = lazyStaggeredGridMeasureResult.i;
                        int[] iArr3 = lazyStaggeredGridMeasureResult.b;
                        List list = lazyStaggeredGridMeasureResult.h;
                        if (lazyStaggeredGridMeasureResult.f || list.isEmpty() || lazyStaggeredGridMeasureResult.a.length == 0 || iArr3.length == 0) {
                            f = 0.5f;
                        } else {
                            int size = list.size();
                            f = 0.5f;
                            int i4 = 0;
                            while (true) {
                                if (i4 < size) {
                                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) list.get(i4);
                                    boolean z2 = lazyStaggeredGridMeasuredItem.q;
                                    int i5 = lazyStaggeredGridMeasuredItem.m;
                                    if (!z2) {
                                        if ((lazyStaggeredGridMeasuredItem.c() <= 0) == (lazyStaggeredGridMeasuredItem.c() + iB <= 0)) {
                                            if (lazyStaggeredGridMeasuredItem.c() > i3) {
                                                if (lazyStaggeredGridMeasuredItem.c() + i5 >= i2) {
                                                    if (iB < 0) {
                                                        if ((lazyStaggeredGridMeasuredItem.c() + i5) - i2 > (-iB)) {
                                                        }
                                                    } else if (i2 - lazyStaggeredGridMeasuredItem.c() > iB) {
                                                    }
                                                }
                                                i4++;
                                            } else if (iB < 0) {
                                                if ((lazyStaggeredGridMeasuredItem.c() + i5) - i3 > (-iB)) {
                                                    if (lazyStaggeredGridMeasuredItem.c() + i5 >= i2) {
                                                        if (iB < 0) {
                                                            if ((lazyStaggeredGridMeasuredItem.c() + i5) - i2 > (-iB)) {
                                                            }
                                                        } else if (i2 - lazyStaggeredGridMeasuredItem.c() > iB) {
                                                        }
                                                    }
                                                    i4++;
                                                }
                                            } else if (i3 - lazyStaggeredGridMeasuredItem.c() > iB) {
                                                if (lazyStaggeredGridMeasuredItem.c() + i5 >= i2) {
                                                    if (iB < 0) {
                                                        if ((lazyStaggeredGridMeasuredItem.c() + i5) - i2 > (-iB)) {
                                                        }
                                                    } else if (i2 - lazyStaggeredGridMeasuredItem.c() > iB) {
                                                    }
                                                }
                                                i4++;
                                            }
                                        }
                                    }
                                } else {
                                    int length = iArr3.length;
                                    for (int i6 = 0; i6 < length; i6++) {
                                        iArr3[i6] = iArr3[i6] - iB;
                                    }
                                    int size2 = list.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) list.get(i7);
                                        boolean z3 = lazyStaggeredGridMeasuredItem2.d;
                                        if (!lazyStaggeredGridMeasuredItem2.q) {
                                            long j = lazyStaggeredGridMeasuredItem2.r;
                                            char c2 = ' ';
                                            int i8 = IntOffset.c;
                                            lazyStaggeredGridMeasuredItem2.r = IntOffsetKt.a(z3 ? (int) (j >> 32) : ((int) (j >> 32)) + iB, z3 ? ((int) (j & 4294967295L)) + iB : (int) (j & 4294967295L));
                                            int size3 = lazyStaggeredGridMeasuredItem2.c.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator = lazyStaggeredGridMeasuredItem2.j;
                                                Object obj2 = lazyStaggeredGridMeasuredItem2.b;
                                                MutableScatterMap mutableScatterMap = lazyStaggeredGridItemPlacementAnimator.a;
                                                LazyLayoutAnimation lazyLayoutAnimation = (mutableScatterMap.c() || (itemInfo = (ItemInfo) mutableScatterMap.b(obj2)) == null || (lazyLayoutAnimationArr = itemInfo.d) == null) ? null : lazyLayoutAnimationArr[i9];
                                                float f6 = f5;
                                                if (lazyLayoutAnimation != null) {
                                                    long j2 = lazyLayoutAnimation.d;
                                                    if (z3) {
                                                        int i10 = IntOffset.c;
                                                        c = c2;
                                                        i = (int) (j2 >> c);
                                                    } else {
                                                        c = c2;
                                                        int i11 = IntOffset.c;
                                                        i = ((int) (j2 >> c)) + iB;
                                                    }
                                                    lazyLayoutAnimation.d = IntOffsetKt.a(i, z3 ? ((int) (j2 & 4294967295L)) + iB : (int) (j2 & 4294967295L));
                                                } else {
                                                    c = c2;
                                                }
                                                i9++;
                                                f5 = f6;
                                                c2 = c;
                                            }
                                        }
                                        i7++;
                                        f5 = f5;
                                    }
                                    float f7 = f5;
                                    lazyStaggeredGridMeasureResult.c = iB;
                                    if (lazyStaggeredGridMeasureResult.e || iB <= 0) {
                                        z = true;
                                    } else {
                                        z = true;
                                        lazyStaggeredGridMeasureResult.e = true;
                                    }
                                    float f8 = lazyStaggeredGridState.l;
                                    float f9 = lazyStaggeredGridMeasureResult.c;
                                    List list2 = lazyStaggeredGridMeasureResult.h;
                                    int[] iArr4 = lazyStaggeredGridMeasureResult.a;
                                    int[] iArr5 = lazyStaggeredGridMeasureResult.b;
                                    lazyStaggeredGridState.l = f8 - f9;
                                    lazyStaggeredGridState.b.setValue(lazyStaggeredGridMeasureResult);
                                    LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = lazyStaggeredGridState.a;
                                    lazyStaggeredGridScrollPosition.d.setValue(iArr5);
                                    lazyStaggeredGridScrollPosition.e.m(LazyStaggeredGridScrollPosition.c((int[]) lazyStaggeredGridScrollPosition.b.getF(), iArr5));
                                    lazyStaggeredGridState.e.setValue(Boolean.valueOf((iArr4[0] != 0 || iArr5[0] > 0) ? z : false));
                                    lazyStaggeredGridState.d.setValue(Boolean.valueOf(lazyStaggeredGridMeasureResult.e));
                                    lazyStaggeredGridState.v.setValue(Unit.a);
                                    lazyStaggeredGridState.f(f7 - lazyStaggeredGridState.l, lazyStaggeredGridMeasureResult);
                                }
                            }
                        }
                        Remeasurement remeasurement = lazyStaggeredGridState.f;
                        if (remeasurement != null) {
                            remeasurement.i();
                        }
                        lazyStaggeredGridState.f(f5 - lazyStaggeredGridState.l, (LazyStaggeredGridLayoutInfo) parcelableSnapshotMutableState.getF());
                    } else {
                        f = 0.5f;
                    }
                    if (Math.abs(lazyStaggeredGridState.l) > f) {
                        f2 -= lazyStaggeredGridState.l;
                        lazyStaggeredGridState.l = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                }
                return Float.valueOf(-f2);
            }
        });
        this.p = -1;
        this.q = new LinkedHashMap();
        this.r = DensityKt.a(1.0f, 1.0f);
        this.s = InteractionSourceKt.a();
        this.t = new LazyLayoutPinnedItemList();
        this.u = new LazyStaggeredGridItemPlacementAnimator();
        this.v = ObservableScopeInvalidator.a();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean a() {
        return ((Boolean) this.d.getF()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean b() {
        return this.k.b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean c() {
        return ((Boolean) this.e.getF()).booleanValue();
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
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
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
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r6 = r0.i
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
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r9 = r6.g
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L55
            goto L65
        L55:
            androidx.compose.foundation.gestures.ScrollableState r6 = r6.k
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float e(float f) {
        return this.k.e(f);
    }

    public final void f(float f, LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo) {
        LinkedHashMap linkedHashMap;
        if (!this.i || lazyStaggeredGridLayoutInfo.getH().isEmpty()) {
            return;
        }
        boolean z = f < 0.0f;
        int index = z ? ((LazyStaggeredGridItemInfo) CollectionsKt.E(lazyStaggeredGridLayoutInfo.getH())).getA() : ((LazyStaggeredGridItemInfo) CollectionsKt.w(lazyStaggeredGridLayoutInfo.getH())).getA();
        if (index == this.p) {
            return;
        }
        this.p = index;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (this.n != null) {
            throw null;
        }
        int i = 0;
        while (true) {
            linkedHashMap = this.q;
            if (i >= 0) {
                break;
            }
            LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = this.c;
            if (z) {
                index++;
                int length = lazyStaggeredGridLaneInfo.a + lazyStaggeredGridLaneInfo.b.length;
                while (true) {
                    if (index >= length) {
                        index = lazyStaggeredGridLaneInfo.a + lazyStaggeredGridLaneInfo.b.length;
                        break;
                    } else if (lazyStaggeredGridLaneInfo.a(index, i)) {
                        break;
                    } else {
                        index++;
                    }
                }
            } else {
                index = lazyStaggeredGridLaneInfo.d(index, i);
            }
            if (index < 0 || index >= lazyStaggeredGridLayoutInfo.getG() || linkedHashSet.contains(Integer.valueOf(index))) {
                break;
            }
            linkedHashSet.add(Integer.valueOf(index));
            if (!linkedHashMap.containsKey(Integer.valueOf(index))) {
                LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider = this.o;
                if (lazyStaggeredGridSpanProvider != null) {
                    lazyStaggeredGridSpanProvider.a(index);
                }
                if (this.n != null) {
                    throw null;
                }
                linkedHashMap.put(Integer.valueOf(index), this.j.a(this.m ? Constraints.Companion.e(0) : Constraints.Companion.d(0), index));
            }
            i++;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!linkedHashSet.contains(entry.getKey())) {
                ((LazyLayoutPrefetchState.PrefetchHandle) entry.getValue()).cancel();
                it.remove();
            }
        }
    }

    public final int[] g(LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, int[] iArr) {
        LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = this.a;
        Object obj = lazyStaggeredGridScrollPosition.g;
        Integer numA = ArraysKt.A(iArr, 0);
        int iA = LazyLayoutItemProviderKt.a(numA != null ? numA.intValue() : 0, lazyStaggeredGridItemProvider, obj);
        if (ArraysKt.f(iArr, iA)) {
            return iArr;
        }
        lazyStaggeredGridScrollPosition.h.c(iA);
        int[] iArr2 = (int[]) ((LazyStaggeredGridState$scrollPosition$1) lazyStaggeredGridScrollPosition.a).invoke(Integer.valueOf(iA), Integer.valueOf(iArr.length));
        lazyStaggeredGridScrollPosition.b.setValue(iArr2);
        lazyStaggeredGridScrollPosition.c.m(LazyStaggeredGridScrollPosition.b(iArr2));
        return iArr2;
    }
}
