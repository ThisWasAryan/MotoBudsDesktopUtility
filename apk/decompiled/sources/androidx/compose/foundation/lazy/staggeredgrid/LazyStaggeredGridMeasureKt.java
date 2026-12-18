package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyStaggeredGridMeasureKt {
    public static final int a(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static int b(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (-2147483647 <= i4 && i4 < i2) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static final int c(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:408:0x0845 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:409:0x0847 A[LOOP:32: B:397:0x080c->B:409:0x0847, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:571:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:573:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:574:0x0c50  */
    /* JADX WARN: Code duplicated, block: B:577:0x0c55 A[LOOP:47: B:570:0x0c46->B:577:0x0c55, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:580:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:582:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:584:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:585:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:588:0x0c70 A[LOOP:48: B:581:0x0c61->B:588:0x0c70, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:592:0x0c77  */
    /* JADX WARN: Code duplicated, block: B:593:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:715:0x0856 A[EDGE_INSN: B:715:0x0856->B:411:0x0856 BREAK  A[LOOP:32: B:397:0x080c->B:409:0x0847], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:0x0c5a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:0x0c53 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:750:0x0c73 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:0x0c6e A[SYNTHETIC] */
    public static final LazyStaggeredGridMeasureResult d(final LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int[] iArr, int[] iArr2, boolean z) {
        long j;
        ArrayDeque[] arrayDequeArr;
        boolean z2;
        LazyStaggeredGridState lazyStaggeredGridState;
        int iD;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr3;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2;
        int i8;
        boolean z3;
        int[] iArr4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long j2;
        int iF;
        int[] iArr5;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo;
        int i14;
        List list;
        int i15;
        ArrayList arrayList;
        int i16;
        final ArrayList arrayList2;
        int i17;
        int i18;
        boolean z4;
        boolean z5;
        int[] iArr6;
        int length;
        int i19;
        boolean z6;
        boolean z7;
        int i20;
        boolean z8;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i21;
        ArrayList arrayList5;
        ArrayList arrayList6;
        MutableScatterSet mutableScatterSet;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Object[] objArr;
        Object[] objArr2;
        long j3;
        MutableScatterSet mutableScatterSet2;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ContextScope contextScope;
        ArrayList arrayList12;
        ArrayList arrayList13;
        int i22;
        ArrayList arrayList14;
        ContextScope contextScope2;
        ArrayList arrayList15;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        ArrayList arrayList16;
        int i23;
        int i24;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo2;
        ArrayList arrayList17;
        int[] iArr7;
        List list2;
        boolean z9;
        int i25;
        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem;
        int i26;
        boolean z10;
        int i27;
        int i28;
        int i29;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo3;
        int i30;
        int[] iArrE;
        LazyLayoutMeasureScope lazyLayoutMeasureScope = lazyStaggeredGridMeasureContext.g;
        List list3 = lazyStaggeredGridMeasureContext.b;
        boolean z11 = lazyStaggeredGridMeasureContext.f;
        int i31 = lazyStaggeredGridMeasureContext.k;
        LazyStaggeredGridState lazyStaggeredGridState2 = lazyStaggeredGridMeasureContext.a;
        int i32 = lazyStaggeredGridMeasureContext.m;
        int i33 = lazyStaggeredGridMeasureContext.q;
        long j4 = lazyStaggeredGridMeasureContext.e;
        int i34 = lazyStaggeredGridMeasureContext.h;
        LazyStaggeredGridMeasureContext$measuredItemProvider$1 lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext.o;
        int i35 = lazyStaggeredGridMeasureContext.j;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo4 = lazyStaggeredGridMeasureContext.p;
        LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider = lazyStaggeredGridMeasureContext.c;
        LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
        int iB = lazyStaggeredGridItemProvider.b();
        EmptyList emptyList = EmptyList.f;
        if (iB <= 0 || i33 == 0) {
            MeasureResult measureResultV = lazyLayoutMeasureScope2.V(Constraints.k(j4), Constraints.j(j4), EmptyMap.f, LazyStaggeredGridMeasureKt$measure$1$1.g);
            boolean z12 = lazyStaggeredGridMeasureContext.f;
            Constraints.k(j4);
            Constraints.j(j4);
            return new LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, measureResultV, false, z12, false, iB, emptyList, -i35, i34 + i31, lazyStaggeredGridMeasureContext.m);
        }
        List list4 = list3;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        int length2 = iArrCopyOf.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i36 = length2;
                length2 = i36 - 1;
                j = j4;
                while (true) {
                    int i37 = iArrCopyOf[i36];
                    if (i37 < iB && lazyStaggeredGridLaneInfo4.a(i37, i36)) {
                        break;
                    }
                    iArrCopyOf[i36] = lazyStaggeredGridLaneInfo4.d(iArrCopyOf[i36], i36);
                }
                int i38 = iArrCopyOf[i36];
                if (i38 >= 0) {
                    lazyStaggeredGridItemProvider.f().a(i38);
                    lazyStaggeredGridLaneInfo4.h(iArrCopyOf[i36], i36);
                }
                if (length2 < 0) {
                    break;
                }
                j4 = j;
            }
        } else {
            j = j4;
        }
        f(iArrCopyOf2, -i);
        ArrayDeque[] arrayDequeArr2 = new ArrayDeque[i33];
        for (int i39 = 0; i39 < i33; i39++) {
            arrayDequeArr2[i39] = new ArrayDeque(16);
        }
        int i40 = -i35;
        f(iArrCopyOf2, i40);
        boolean z13 = false;
        loop3: while (true) {
            int length3 = iArrCopyOf.length;
            arrayDequeArr = arrayDequeArr2;
            int i41 = 0;
            while (true) {
                z2 = z13;
                if (i41 >= length3) {
                    lazyStaggeredGridState = lazyStaggeredGridState2;
                    iD = -1;
                    break loop3;
                }
                int i42 = iArrCopyOf[i41];
                int i43 = i41;
                int i44 = length3;
                if (iArrCopyOf2[i41] >= Math.max(-i32, 0) || i42 <= 0) {
                    i41 = i43 + 1;
                    z13 = z2;
                    lazyStaggeredGridState2 = lazyStaggeredGridState2;
                    length3 = i44;
                    iB = iB;
                    i33 = i33;
                    i32 = i32;
                }
            }
            iD = a(iArrCopyOf);
            int i45 = iArrCopyOf[iD];
            int length4 = iArrCopyOf2.length;
            lazyStaggeredGridState = lazyStaggeredGridState2;
            int i46 = 0;
            while (i46 < length4) {
                int i47 = i46;
                int i48 = length4;
                if (iArrCopyOf[i47] != iArrCopyOf[iD]) {
                    int i49 = iArrCopyOf2[i47];
                    int i50 = iArrCopyOf2[iD];
                    if (i49 < i50) {
                        iArrCopyOf2[i47] = i50;
                    }
                }
                i46 = i47 + 1;
                length4 = i48;
            }
            int iD2 = lazyStaggeredGridLaneInfo4.d(i45, iD);
            if (iD2 < 0) {
                break;
            }
            long jA = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, iD2, iD);
            int i51 = iB;
            int i52 = (int) (jA & 4294967295L);
            int i53 = i32;
            int i54 = i33;
            int i55 = (int) (jA >> 32);
            int i56 = i52 - i55;
            lazyStaggeredGridLaneInfo4.h(iD2, i56 != 1 ? -2 : i55);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b(jA, iD2);
            int iC = c(iArrCopyOf2, jA);
            int[] iArrE2 = i56 != 1 ? lazyStaggeredGridLaneInfo4.e(iD2) : null;
            boolean z14 = z2;
            while (i55 < i52) {
                iArrCopyOf[i55] = iD2;
                int i57 = i52;
                int i58 = lazyStaggeredGridMeasuredItemB.m + iC + (iArrE2 == null ? 0 : iArrE2[i55]);
                iArrCopyOf2[i55] = i58;
                if (i58 + i34 <= 0) {
                    z14 = true;
                }
                i55++;
                i52 = i57;
            }
            z13 = z14;
            arrayDequeArr2 = arrayDequeArr;
            lazyStaggeredGridState2 = lazyStaggeredGridState;
            iB = i51;
            i33 = i54;
            i32 = i53;
        }
        int i59 = iB;
        int i60 = i32;
        int i61 = i33;
        int i62 = iArrCopyOf2[0];
        if (i62 < i40) {
            i2 = i + i62;
            f(iArrCopyOf2, i40 - i62);
        } else {
            i2 = i;
        }
        f(iArrCopyOf2, i35);
        int i63 = -1;
        if (iD == -1) {
            iD = ArraysKt.D(iArrCopyOf, 0);
        }
        if (iD != -1 && e(iArrCopyOf, lazyStaggeredGridMeasureContext, iArrCopyOf2, iD) && z) {
            lazyStaggeredGridLaneInfo4.g();
            int length5 = iArrCopyOf.length;
            int[] iArr8 = new int[length5];
            int i64 = 0;
            while (i64 < length5) {
                iArr8[i64] = i63;
                i64++;
                i63 = -1;
            }
            int length6 = iArrCopyOf2.length;
            int[] iArr9 = new int[length6];
            for (int i65 = 0; i65 < length6; i65++) {
                iArr9[i65] = iArrCopyOf2[iD];
            }
            return d(lazyStaggeredGridMeasureContext, i2, iArr8, iArr9, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        int length7 = iArrCopyOf2.length;
        int[] iArr10 = new int[length7];
        for (int i66 = 0; i66 < length7; i66++) {
            iArr10[i66] = -iArrCopyOf2[i66];
        }
        int i67 = i40 + i60;
        int i68 = i34 + i31;
        int i69 = i68 < 0 ? 0 : i68;
        int iB2 = b(iArrCopyOf3);
        int i70 = 0;
        boolean z15 = z2;
        while (true) {
            i2 = i2;
            if (iB2 == -1) {
                i3 = i61;
                break;
            }
            int i71 = i61;
            if (i70 >= i71) {
                i3 = i71;
                break;
            }
            int i72 = i70;
            int i73 = iArrCopyOf3[iB2];
            int length8 = iArrCopyOf3.length;
            iArrCopyOf = iArrCopyOf;
            i35 = i35;
            int i74 = Integer.MAX_VALUE;
            int i75 = 0;
            iB2 = -1;
            while (i75 < length8) {
                int i76 = length8;
                int i77 = i73 + 1;
                int i78 = i75;
                int i79 = iArrCopyOf3[i78];
                if (i77 <= i79 && i79 < i74) {
                    i74 = i79;
                    iB2 = i78;
                }
                i75 = i78 + 1;
                length8 = i76;
            }
            int i80 = i72 + 1;
            if (i73 >= 0) {
                int[] iArr11 = iArrCopyOf2;
                long jA2 = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, i73, iB2);
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB2 = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b(jA2, i73);
                LazyStaggeredGridMeasureContext$measuredItemProvider$1 lazyStaggeredGridMeasureContext$measuredItemProvider$2 = lazyStaggeredGridMeasureContext$measuredItemProvider$1;
                int i81 = (int) (jA2 & 4294967295L);
                LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider2 = lazyStaggeredGridItemProvider;
                int i82 = (int) (jA2 >> 32);
                int i83 = i81 - i82;
                lazyStaggeredGridLaneInfo4.h(i73, i83 != 1 ? -2 : i82);
                int iC2 = c(iArr10, jA2);
                for (int i84 = i82; i84 < i81; i84++) {
                    iArr10[i84] = lazyStaggeredGridMeasuredItemB2.m + iC2;
                    iArrCopyOf3[i84] = i73;
                    arrayDequeArr[i84].addLast(lazyStaggeredGridMeasuredItemB2);
                }
                if (iC2 < i67 && iArr10[i82] <= i67) {
                    lazyStaggeredGridMeasuredItemB2.k = false;
                    z15 = true;
                }
                if (i83 != 1) {
                    iArrCopyOf2 = iArr11;
                    lazyStaggeredGridItemProvider = lazyStaggeredGridItemProvider2;
                    lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext$measuredItemProvider$2;
                    i70 = i71;
                    i61 = i70;
                } else {
                    iArrCopyOf2 = iArr11;
                    lazyStaggeredGridItemProvider = lazyStaggeredGridItemProvider2;
                    lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext$measuredItemProvider$2;
                    i61 = i71;
                    i70 = i80;
                }
            } else {
                i61 = i71;
                i70 = i80;
            }
        }
        loop13: while (true) {
            int i85 = 0;
            while (true) {
                if (i85 >= length7) {
                    i4 = i3;
                    for (int i86 = 0; i86 < i4; i86++) {
                        if (!arrayDequeArr[i86].isEmpty()) {
                            i5 = i59;
                            i6 = 1;
                            break loop13;
                        }
                    }
                    break;
                }
                int i87 = iArr10[i85];
                if (i87 < i69 || i87 <= 0) {
                    i4 = i3;
                    break;
                }
                i85++;
            }
            int iB3 = b(iArr10);
            i6 = 1;
            int iK = ArraysKt.K(iArrCopyOf3) + 1;
            i5 = i59;
            if (iK >= i5) {
                break;
            }
            i59 = i5;
            int i88 = length7;
            int i89 = i67;
            int i90 = i34;
            LazyLayoutMeasureScope lazyLayoutMeasureScope3 = lazyLayoutMeasureScope2;
            LazyStaggeredGridState lazyStaggeredGridState3 = lazyStaggeredGridState;
            i60 = i60;
            int i91 = i35;
            int i92 = i2;
            LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo5 = lazyStaggeredGridLaneInfo4;
            int[] iArr12 = iArr10;
            int i93 = i69;
            int[] iArr13 = iArrCopyOf;
            int[] iArr14 = iArrCopyOf3;
            int i94 = i4;
            LazyStaggeredGridMeasureContext$measuredItemProvider$1 lazyStaggeredGridMeasureContext$measuredItemProvider$3 = lazyStaggeredGridMeasureContext$measuredItemProvider$1;
            List list5 = list4;
            int[] iArr15 = iArrCopyOf2;
            long jA3 = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, iK, iB3);
            int i95 = (int) (jA3 & 4294967295L);
            int i96 = (int) (jA3 >> 32);
            int i97 = i95 - i96;
            if (i97 != 1) {
                lazyStaggeredGridLaneInfo3 = lazyStaggeredGridLaneInfo5;
                i30 = -2;
            } else {
                lazyStaggeredGridLaneInfo3 = lazyStaggeredGridLaneInfo5;
                i30 = i96;
            }
            lazyStaggeredGridLaneInfo3.h(iK, i30);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB3 = lazyStaggeredGridMeasureContext$measuredItemProvider$3.b(jA3, iK);
            int iC3 = c(iArr12, jA3);
            if (i97 != 1) {
                iArrE = lazyStaggeredGridLaneInfo3.e(iK);
                if (iArrE == null) {
                    iArrE = new int[i94];
                }
            } else {
                iArrE = null;
            }
            int i98 = i96;
            while (i98 < i95) {
                if (iArrE != null) {
                    iArrE[i98] = iC3 - iArr12[i98];
                }
                iArr14[i98] = iK;
                iArr12[i98] = lazyStaggeredGridMeasuredItemB3.m + iC3;
                arrayDequeArr[i98].addLast(lazyStaggeredGridMeasuredItemB3);
                i98++;
                i95 = i95;
            }
            ArrayDeque arrayDeque = lazyStaggeredGridLaneInfo3.c;
            final Integer numValueOf = Integer.valueOf(iK);
            int iL = CollectionsKt.l(arrayDeque, arrayDeque.getH(), new Function1<LazyStaggeredGridLaneInfo.SpannedItem, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$setGaps$$inlined$binarySearchBy$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    return Integer.valueOf(ComparisonsKt.a(Integer.valueOf(((LazyStaggeredGridLaneInfo.SpannedItem) obj).a), numValueOf));
                }
            });
            if (iL < 0) {
                if (iArrE != null) {
                    arrayDeque.add(-(iL + 1), new LazyStaggeredGridLaneInfo.SpannedItem(iArrE, iK));
                }
            } else if (iArrE == null) {
                arrayDeque.c(iL);
            } else {
                ((LazyStaggeredGridLaneInfo.SpannedItem) arrayDeque.get(iL)).b = iArrE;
            }
            if (iC3 < i89 && iArr12[i96] <= i89) {
                lazyStaggeredGridMeasuredItemB3.k = false;
            }
            iArrCopyOf3 = iArr14;
            lazyStaggeredGridLaneInfo4 = lazyStaggeredGridLaneInfo3;
            iArrCopyOf = iArr13;
            i2 = i92;
            iArrCopyOf2 = iArr15;
            iArr10 = iArr12;
            list4 = list5;
            i69 = i93;
            length7 = i88;
            lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext$measuredItemProvider$3;
            i3 = i94;
            i34 = i90;
            i35 = i91;
            lazyStaggeredGridState = lazyStaggeredGridState3;
            i67 = i89;
            lazyLayoutMeasureScope2 = lazyLayoutMeasureScope3;
        }
        int i99 = 0;
        while (i99 < i4) {
            ArrayDeque arrayDeque2 = arrayDequeArr[i99];
            while (arrayDeque2.h > i6 && !((LazyStaggeredGridMeasuredItem) arrayDeque2.first()).k) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDeque2.removeFirst();
                int[] iArrE3 = lazyStaggeredGridMeasuredItem2.f != i6 ? lazyStaggeredGridLaneInfo4.e(lazyStaggeredGridMeasuredItem2.a) : null;
                iArrCopyOf2[i99] = iArrCopyOf2[i99] - (lazyStaggeredGridMeasuredItem2.m + (iArrE3 == null ? 0 : iArrE3[i99]));
                i6 = 1;
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (LazyStaggeredGridMeasuredItem) arrayDeque2.h();
            iArrCopyOf[i99] = lazyStaggeredGridMeasuredItem3 != null ? lazyStaggeredGridMeasuredItem3.a : -1;
            i99++;
            i6 = 1;
        }
        int length9 = iArrCopyOf3.length;
        int i100 = 0;
        while (true) {
            if (i100 >= length9) {
                i7 = i60;
                break;
            }
            if (iArrCopyOf3[i100] == i5 - 1) {
                i7 = i60;
                f(iArr10, -i7);
                break;
            }
            i100++;
        }
        int i101 = 0;
        while (true) {
            if (i101 >= length7) {
                int i102 = i34 - iArr10[a(iArr10)];
                iArr3 = iArrCopyOf2;
                f(iArr3, -i102);
                f(iArr10, i102);
                boolean z16 = false;
                loop50: while (true) {
                    int length10 = iArr3.length;
                    int i103 = 0;
                    while (true) {
                        if (i103 >= length10) {
                            lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                            i8 = i102;
                            z3 = z16;
                            iArr4 = iArrCopyOf;
                            i9 = i35;
                            i10 = i2;
                            break loop50;
                        }
                        int i104 = iArr3[i103];
                        int i105 = i103;
                        i12 = i35;
                        if (i104 < i12) {
                            break;
                        }
                        i103 = i105 + 1;
                        i2 = i2;
                        i69 = i69;
                        i4 = i4;
                        i35 = i12;
                        iArrCopyOf = iArrCopyOf;
                        z16 = z16;
                    }
                    int iB4 = b(iArr3);
                    int iA = a(iArrCopyOf);
                    i8 = i102;
                    if (iB4 != iA) {
                        z3 = z16;
                        if (iArr3[iB4] == iArr3[iA]) {
                            iB4 = iA;
                        } else {
                            z3 = true;
                        }
                    } else {
                        z3 = z16;
                    }
                    int i106 = iArrCopyOf[iB4];
                    if (i106 == -1) {
                        i106 = i5;
                    }
                    int iD3 = lazyStaggeredGridLaneInfo4.d(i106, iB4);
                    if (iD3 < 0) {
                        lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                        iArr4 = iArrCopyOf;
                        if ((!z3 && !e(iArr4, lazyStaggeredGridMeasureContext2, iArr3, iB4)) || !z) {
                            i9 = i12;
                            i10 = i2;
                            break;
                        }
                        lazyStaggeredGridLaneInfo4.g();
                        int length11 = iArr4.length;
                        int[] iArr16 = new int[length11];
                        for (int i107 = 0; i107 < length11; i107++) {
                            iArr16[i107] = -1;
                        }
                        int length12 = iArr3.length;
                        int[] iArr17 = new int[length12];
                        for (int i108 = 0; i108 < length12; i108++) {
                            iArr17[i108] = iArr3[iB4];
                        }
                        return d(lazyStaggeredGridMeasureContext2, i2, iArr16, iArr17, false);
                    }
                    int[] iArr18 = iArrCopyOf;
                    int i109 = length7;
                    int i110 = i69;
                    int i111 = i2;
                    int[] iArr19 = iArrCopyOf3;
                    long jA4 = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, iD3, iB4);
                    int i112 = i7;
                    int i113 = i4;
                    int i114 = (int) (jA4 & 4294967295L);
                    int i115 = (int) (jA4 >> 32);
                    int i116 = i114 - i115;
                    lazyStaggeredGridLaneInfo4.h(iD3, i116 != 1 ? -2 : i115);
                    LazyStaggeredGridMeasureContext$measuredItemProvider$1 lazyStaggeredGridMeasureContext$measuredItemProvider$4 = lazyStaggeredGridMeasureContext$measuredItemProvider$1;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB4 = lazyStaggeredGridMeasureContext$measuredItemProvider$4.b(jA4, iD3);
                    int iC4 = c(iArr3, jA4);
                    int[] iArrE4 = i116 != 1 ? lazyStaggeredGridLaneInfo4.e(iD3) : null;
                    int i117 = i115;
                    while (i117 < i114) {
                        int i118 = iD3;
                        if (iArr3[i117] != iC4) {
                            z3 = true;
                        }
                        arrayDequeArr[i117].addFirst(lazyStaggeredGridMeasuredItemB4);
                        iArr18[i117] = i118;
                        iArr3[i117] = lazyStaggeredGridMeasuredItemB4.m + iC4 + (iArrE4 == null ? 0 : iArrE4[i117]);
                        i117++;
                        iD3 = i118;
                    }
                    iArrCopyOf3 = iArr19;
                    i102 = i8;
                    lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext$measuredItemProvider$4;
                    i2 = i111;
                    i69 = i110;
                    length7 = i109;
                    i4 = i113;
                    i7 = i112;
                    i35 = i12;
                    iArrCopyOf = iArr18;
                    z16 = z3;
                }
                if (!z3 || !z) {
                    i11 = i10 + i8;
                    int i119 = iArr3[b(iArr3)];
                    if (i119 < 0) {
                        i11 += i119;
                        f(iArr10, i119);
                        f(iArr3, -i119);
                    }
                    break;
                }
                lazyStaggeredGridLaneInfo4.g();
                return d(lazyStaggeredGridMeasureContext2, i10, iArr4, iArr3, false);
            }
            if (iArr10[i101] >= i34) {
                lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                i11 = i2;
                iArr4 = iArrCopyOf;
                iArr3 = iArrCopyOf2;
                iArrCopyOf3 = iArrCopyOf3;
                length7 = length7;
                i7 = i7;
                i4 = i4;
                lazyStaggeredGridMeasureContext$measuredItemProvider$1 = lazyStaggeredGridMeasureContext$measuredItemProvider$1;
                i9 = i35;
                i69 = i69;
                break;
            }
            i101++;
        }
        float f = (Integer.signum(MathKt.b(lazyStaggeredGridState.l)) != Integer.signum(i11) || Math.abs(MathKt.b(lazyStaggeredGridState.l)) < Math.abs(i11)) ? lazyStaggeredGridState.l : i11;
        int[] iArrCopyOf4 = Arrays.copyOf(iArr3, iArr3.length);
        int length13 = iArrCopyOf4.length;
        for (int i120 = 0; i120 < length13; i120++) {
            iArrCopyOf4[i120] = -iArrCopyOf4[i120];
        }
        int i121 = i9;
        if (i121 > i7) {
            i13 = i4;
            int i122 = 0;
            while (i122 < i13) {
                ArrayDeque arrayDeque3 = arrayDequeArr[i122];
                int[] iArr20 = iArr3;
                int i123 = arrayDeque3.h;
                int i124 = i122;
                int i125 = 0;
                while (true) {
                    if (i125 >= i123) {
                        i28 = i121;
                        break;
                    }
                    int i126 = i123;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem4 = (LazyStaggeredGridMeasuredItem) arrayDeque3.get(i125);
                    i28 = i121;
                    int[] iArrE5 = lazyStaggeredGridLaneInfo4.e(lazyStaggeredGridMeasuredItem4.a);
                    int i127 = lazyStaggeredGridMeasuredItem4.m + (iArrE5 == null ? 0 : iArrE5[i124]);
                    if (i125 == arrayDeque3.getH() - 1 || (i29 = iArr20[i124]) == 0 || i29 < i127) {
                        break;
                    }
                    iArr20[i124] = i29 - i127;
                    i125++;
                    iArr4[i124] = ((LazyStaggeredGridMeasuredItem) arrayDeque3.get(i125)).a;
                    i121 = i28;
                    i123 = i126;
                }
                i122 = i124 + 1;
                i121 = i28;
                iArr3 = iArr20;
            }
        } else {
            i13 = i4;
        }
        int[] iArr21 = iArr3;
        int i128 = i121;
        int i129 = i128 + i31;
        if (z11) {
            iF = Constraints.i(j);
            j2 = j;
        } else {
            int iK2 = ArraysKt.K(iArr10) + i129;
            j2 = j;
            iF = ConstraintsKt.f(j2, iK2);
        }
        int iE = z11 ? ConstraintsKt.e(j2, ArraysKt.K(iArr10) + i129) : Constraints.h(j2);
        int iMin = (Math.min(z11 ? iE : iF, i34) - i128) + i31;
        int i130 = iArrCopyOf4[0];
        int size = list4.size() - 1;
        if (size >= 0) {
            int i131 = size;
            arrayList = null;
            int i132 = i130;
            while (true) {
                int i133 = i131 - 1;
                int i134 = i132;
                list = list4;
                int iIntValue = ((Number) list.get(i131)).intValue();
                i15 = iE;
                int iF2 = lazyStaggeredGridLaneInfo4.f(iIntValue);
                i14 = iF;
                if (iF2 == -2 || iF2 == -1) {
                    int length14 = iArr4.length;
                    int i135 = 0;
                    while (true) {
                        if (i135 < length14) {
                            iArr5 = iArr4;
                            if (iArr5[i135] > iIntValue) {
                                i135++;
                                iArr4 = iArr5;
                            } else {
                                z10 = false;
                            }
                        } else {
                            iArr5 = iArr4;
                            z10 = true;
                        }
                    }
                } else if (iArr4[iF2] > iIntValue) {
                    iArr5 = iArr4;
                    z10 = true;
                } else {
                    iArr5 = iArr4;
                    z10 = false;
                }
                lazyStaggeredGridLaneInfo = lazyStaggeredGridLaneInfo4;
                if (z10) {
                    long jA5 = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, iIntValue, 0);
                    ArrayList arrayList18 = arrayList == null ? new ArrayList() : arrayList;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB5 = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b(jA5, iIntValue);
                    i27 = i134 - lazyStaggeredGridMeasuredItemB5.m;
                    lazyStaggeredGridMeasuredItemB5.d(i27, 0, iMin);
                    arrayList18.add(lazyStaggeredGridMeasuredItemB5);
                    arrayList = arrayList18;
                } else {
                    i27 = i134;
                }
                if (i133 < 0) {
                    break;
                }
                iE = i15;
                i131 = i133;
                iArr4 = iArr5;
                lazyStaggeredGridLaneInfo4 = lazyStaggeredGridLaneInfo;
                list4 = list;
                i132 = i27;
                iF = i14;
            }
        } else {
            iArr5 = iArr4;
            lazyStaggeredGridLaneInfo = lazyStaggeredGridLaneInfo4;
            i14 = iF;
            list = list4;
            i15 = iE;
            arrayList = null;
        }
        Object obj = arrayList == null ? emptyList : arrayList;
        int i136 = 0;
        for (int i137 = 0; i137 < i13; i137++) {
            i136 += arrayDequeArr[i137].h;
        }
        ArrayList arrayList19 = new ArrayList(i136);
        do {
            int i138 = 0;
            while (true) {
                if (i138 >= i13) {
                    int i139 = iArrCopyOf4[0];
                    int size2 = list.size();
                    ArrayList arrayList20 = null;
                    int i140 = 0;
                    while (i140 < size2) {
                        int i141 = size2;
                        int iIntValue2 = ((Number) list.get(i140)).intValue();
                        if (iIntValue2 >= i5) {
                            i23 = i5;
                            i24 = i140;
                            arrayList17 = arrayList20;
                            lazyStaggeredGridLaneInfo2 = lazyStaggeredGridLaneInfo;
                            z9 = false;
                            iArr7 = iArrCopyOf3;
                            list2 = list;
                        } else {
                            i23 = i5;
                            i24 = i140;
                            lazyStaggeredGridLaneInfo2 = lazyStaggeredGridLaneInfo;
                            int iF3 = lazyStaggeredGridLaneInfo2.f(iIntValue2);
                            arrayList17 = arrayList20;
                            if (iF3 == -2 || iF3 == -1) {
                                iArr7 = iArrCopyOf3;
                                int length15 = iArr7.length;
                                list2 = list;
                                int i142 = 0;
                                while (true) {
                                    if (i142 < length15) {
                                        int i143 = length15;
                                        if (iArr7[i142] < iIntValue2) {
                                            i142++;
                                            length15 = i143;
                                        } else {
                                            z9 = false;
                                        }
                                    } else {
                                        z9 = true;
                                    }
                                }
                            } else if (iArrCopyOf3[iF3] < iIntValue2) {
                                iArr7 = iArrCopyOf3;
                                list2 = list;
                                z9 = true;
                            } else {
                                iArr7 = iArrCopyOf3;
                                list2 = list;
                                z9 = false;
                            }
                        }
                        if (z9) {
                            long jA6 = LazyStaggeredGridMeasureContext.a(lazyStaggeredGridItemProvider, iIntValue2, 0);
                            ArrayList arrayList21 = arrayList17 == null ? new ArrayList() : arrayList17;
                            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB6 = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b(jA6, iIntValue2);
                            lazyStaggeredGridMeasuredItemB6.d(i139, 0, iMin);
                            i139 += lazyStaggeredGridMeasuredItemB6.m;
                            arrayList21.add(lazyStaggeredGridMeasuredItemB6);
                            arrayList20 = arrayList21;
                        } else {
                            lazyStaggeredGridLaneInfo2 = lazyStaggeredGridLaneInfo2;
                            arrayList20 = arrayList17;
                        }
                        size2 = i141;
                        iArrCopyOf3 = iArr7;
                        list = list2;
                        lazyStaggeredGridLaneInfo = lazyStaggeredGridLaneInfo2;
                        i13 = i13;
                        i140 = i24 + 1;
                        i5 = i23;
                    }
                    int[] iArr22 = iArrCopyOf3;
                    int i144 = i5;
                    ArrayList arrayList22 = arrayList20;
                    int i145 = i13;
                    List list6 = arrayList22 == null ? emptyList : arrayList22;
                    ArrayList arrayList23 = new ArrayList();
                    arrayList23.addAll(obj);
                    arrayList23.addAll(arrayList19);
                    arrayList23.addAll(list6);
                    final LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator = lazyStaggeredGridState.u;
                    int i146 = (int) f;
                    ContextScope contextScope3 = lazyStaggeredGridMeasureContext2.n;
                    MutableScatterSet mutableScatterSet3 = lazyStaggeredGridItemPlacementAnimator.d;
                    ArrayList arrayList24 = lazyStaggeredGridItemPlacementAnimator.h;
                    ArrayList arrayList25 = lazyStaggeredGridItemPlacementAnimator.g;
                    ArrayList arrayList26 = lazyStaggeredGridItemPlacementAnimator.f;
                    ArrayList arrayList27 = lazyStaggeredGridItemPlacementAnimator.e;
                    MutableScatterMap mutableScatterMap = lazyStaggeredGridItemPlacementAnimator.a;
                    float f2 = f;
                    int size3 = arrayList23.size();
                    int i147 = 0;
                    while (true) {
                        if (i147 >= size3) {
                            if (mutableScatterMap.c()) {
                                mutableScatterMap.d();
                                lazyStaggeredGridItemPlacementAnimator.b = LazyLayoutKeyIndexMap.Empty.a;
                                lazyStaggeredGridItemPlacementAnimator.c = -1;
                                iArr22 = iArr22;
                                i16 = i34;
                                arrayList2 = arrayList23;
                            }
                            i17 = length7;
                            i18 = 0;
                            while (true) {
                                if (i18 >= i17) {
                                    z4 = false;
                                    break;
                                }
                                i20 = i16;
                                if (iArr10[i18] > i20) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z4 = true;
                                    break;
                                }
                                i18++;
                                i16 = i20;
                            }
                            if (z4) {
                                z5 = true;
                            } else {
                                iArr6 = iArr22;
                                length = iArr6.length;
                                i19 = 0;
                                while (true) {
                                    if (i19 < length) {
                                        z6 = true;
                                        break;
                                    }
                                    if (iArr6[i19] < i144 - 1) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        z6 = false;
                                        break;
                                    }
                                    i19++;
                                }
                                if (z6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                            return new LazyStaggeredGridMeasureResult(iArr5, iArr21, f2, lazyLayoutMeasureScope2.V(i14, i15, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$29
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj2) {
                                    ItemInfo itemInfo;
                                    LazyLayoutAnimation[] lazyLayoutAnimationArr2;
                                    char c;
                                    int i148;
                                    int i149;
                                    LazyStaggeredGridMeasureKt$measure$1$29 lazyStaggeredGridMeasureKt$measure$1$29 = this;
                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj2;
                                    ArrayList arrayList28 = arrayList2;
                                    int size4 = arrayList28.size();
                                    int i150 = 0;
                                    while (true) {
                                        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                                        if (i150 >= size4) {
                                            lazyStaggeredGridMeasureContext3.a.v.getF();
                                            return Unit.a;
                                        }
                                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem5 = (LazyStaggeredGridMeasuredItem) arrayList28.get(i150);
                                        boolean z17 = lazyStaggeredGridMeasuredItem5.d;
                                        if (lazyStaggeredGridMeasuredItem5.n == -1) {
                                            j.x("position() should be called first");
                                            return null;
                                        }
                                        List list7 = lazyStaggeredGridMeasuredItem5.c;
                                        int size5 = list7.size();
                                        int i151 = 0;
                                        while (i151 < size5) {
                                            Placeable placeable = (Placeable) list7.get(i151);
                                            int i152 = lazyStaggeredGridMeasuredItem5.o - (z17 ? placeable.g : placeable.f);
                                            int i153 = lazyStaggeredGridMeasuredItem5.p;
                                            int i154 = i150;
                                            long jA7 = lazyStaggeredGridMeasuredItem5.r;
                                            LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator2 = lazyStaggeredGridMeasuredItem5.j;
                                            Object obj3 = lazyStaggeredGridMeasuredItem5.b;
                                            MutableScatterMap mutableScatterMap2 = lazyStaggeredGridItemPlacementAnimator2.a;
                                            LazyLayoutAnimation lazyLayoutAnimation = (mutableScatterMap2.c() || (itemInfo = (ItemInfo) mutableScatterMap2.b(obj3)) == null || (lazyLayoutAnimationArr2 = itemInfo.d) == null) ? null : lazyLayoutAnimationArr2[i151];
                                            if (lazyLayoutAnimation != null) {
                                                c = ' ';
                                                LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimation;
                                                long j5 = ((IntOffset) lazyLayoutAnimation.g.getF()).a;
                                                long jA8 = IntOffsetKt.a(((int) (j5 >> 32)) + ((int) (jA7 >> 32)), ((int) (jA7 & 4294967295L)) + ((int) (j5 & 4294967295L)));
                                                if ((lazyStaggeredGridMeasuredItem5.b(jA7) <= i152 && lazyStaggeredGridMeasuredItem5.b(jA8) <= i152) || (lazyStaggeredGridMeasuredItem5.b(jA7) >= i153 && lazyStaggeredGridMeasuredItem5.b(jA8) >= i153)) {
                                                    lazyLayoutAnimation2.a();
                                                }
                                                jA7 = jA8;
                                            } else {
                                                c = ' ';
                                            }
                                            if (lazyStaggeredGridMeasureContext3.l) {
                                                int i155 = IntOffset.c;
                                                if (z17) {
                                                    i148 = (int) (jA7 >> c);
                                                } else {
                                                    i148 = (lazyStaggeredGridMeasuredItem5.n - ((int) (jA7 >> c))) - (z17 ? placeable.g : placeable.f);
                                                }
                                                if (z17) {
                                                    i149 = (lazyStaggeredGridMeasuredItem5.n - ((int) (jA7 & 4294967295L))) - (z17 ? placeable.g : placeable.f);
                                                } else {
                                                    i149 = (int) (jA7 & 4294967295L);
                                                }
                                                jA7 = IntOffsetKt.a(i148, i149);
                                            }
                                            long j6 = lazyStaggeredGridMeasureContext3.i;
                                            int i156 = IntOffset.c;
                                            placementScope = placementScope;
                                            Placeable.PlacementScope.i(placementScope, placeable, IntOffsetKt.a(((int) (jA7 >> c)) + ((int) (j6 >> c)), ((int) (jA7 & 4294967295L)) + ((int) (j6 & 4294967295L))), null, 6);
                                            i151++;
                                            size5 = size5;
                                            i150 = i154;
                                        }
                                        i150++;
                                        lazyStaggeredGridMeasureKt$measure$1$29 = this;
                                    }
                                }
                            }), z5, lazyStaggeredGridMeasureContext.f, z15, i144, arrayList19, i40, i69, lazyStaggeredGridMeasureContext.m);
                        }
                        int i148 = size3;
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem5 = (LazyStaggeredGridMeasuredItem) arrayList23.get(i147);
                        int i149 = i147;
                        int size4 = lazyStaggeredGridMeasuredItem5.c.size();
                        int i150 = 0;
                        while (true) {
                            if (i150 < size4) {
                                int i151 = size4;
                                Object v = ((Placeable) lazyStaggeredGridMeasuredItem5.c.get(i150)).getV();
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem6 = lazyStaggeredGridMeasuredItem5;
                                if ((v instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v : null) == null) {
                                    i150++;
                                    size4 = i151;
                                    lazyStaggeredGridMeasuredItem5 = lazyStaggeredGridMeasuredItem6;
                                }
                            } else {
                                i147 = i149 + 1;
                                size3 = i148;
                            }
                        }
                        int i152 = lazyStaggeredGridItemPlacementAnimator.c;
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem7 = (LazyStaggeredGridMeasuredItem) CollectionsKt.y(arrayList23);
                        lazyStaggeredGridItemPlacementAnimator.c = lazyStaggeredGridMeasuredItem7 != null ? lazyStaggeredGridMeasuredItem7.a : 0;
                        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = lazyStaggeredGridItemPlacementAnimator.b;
                        lazyStaggeredGridItemPlacementAnimator.b = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b.a();
                        int i153 = z11 ? i15 : i14;
                        long jA7 = z11 ? IntOffsetKt.a(0, i146) : IntOffsetKt.a(i146, 0);
                        Object[] objArr3 = mutableScatterMap.b;
                        long[] jArr = mutableScatterMap.a;
                        int length16 = jArr.length - 2;
                        if (length16 >= 0) {
                            i16 = i34;
                            i21 = i153;
                            int i154 = 0;
                            while (true) {
                                long j5 = jArr[i154];
                                arrayList3 = arrayList24;
                                arrayList4 = arrayList25;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i154 != length16) {
                                        break;
                                        break;
                                    }
                                    i154++;
                                    arrayList24 = arrayList3;
                                    arrayList25 = arrayList4;
                                } else {
                                    int i155 = 8 - ((~(i154 - length16)) >>> 31);
                                    for (int i156 = 0; i156 < i155; i156++) {
                                        if ((j5 & 255) < 128) {
                                            mutableScatterSet3.c(objArr3[(i154 << 3) + i156]);
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i155 != 8) {
                                        break;
                                    }
                                    if (i154 != length16) {
                                        break;
                                    }
                                    i154++;
                                    arrayList24 = arrayList3;
                                    arrayList25 = arrayList4;
                                }
                            }
                        } else {
                            arrayList3 = arrayList24;
                            arrayList4 = arrayList25;
                            i16 = i34;
                            i21 = i153;
                        }
                        int size5 = arrayList23.size();
                        int i157 = 0;
                        while (i157 < size5) {
                            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem8 = (LazyStaggeredGridMeasuredItem) arrayList23.get(i157);
                            Object obj2 = lazyStaggeredGridMeasuredItem8.b;
                            boolean z17 = lazyStaggeredGridMeasuredItem8.d;
                            List list7 = lazyStaggeredGridMeasuredItem8.c;
                            int i158 = size5;
                            int i159 = lazyStaggeredGridMeasuredItem8.f;
                            int i160 = i157;
                            int i161 = lazyStaggeredGridMeasuredItem8.e;
                            mutableScatterSet3.h(obj2);
                            int size6 = list7.size();
                            ArrayList arrayList28 = arrayList23;
                            int i162 = 0;
                            while (true) {
                                if (i162 >= size6) {
                                    i152 = i152;
                                    contextScope = contextScope3;
                                    arrayList12 = arrayList26;
                                    arrayList13 = arrayList27;
                                    mutableScatterMap.h(obj2);
                                    break;
                                }
                                int i163 = i162;
                                Object v2 = ((Placeable) list7.get(i162)).getV();
                                int i164 = size6;
                                if ((v2 instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v2 : null) != null) {
                                    ItemInfo itemInfo = (ItemInfo) mutableScatterMap.b(obj2);
                                    if (itemInfo != null) {
                                        ArrayList arrayList29 = arrayList26;
                                        ArrayList arrayList30 = arrayList27;
                                        ContextScope contextScope4 = contextScope3;
                                        LazyLayoutAnimation[] lazyLayoutAnimationArr2 = itemInfo.d;
                                        int length17 = lazyLayoutAnimationArr2.length;
                                        int i165 = 0;
                                        while (i165 < length17) {
                                            int i166 = i152;
                                            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr2[i165];
                                            if (lazyLayoutAnimation != null) {
                                                contextScope2 = contextScope4;
                                                arrayList15 = arrayList29;
                                                i22 = length17;
                                                arrayList14 = arrayList30;
                                                if (!IntOffset.b(lazyLayoutAnimation.d, LazyLayoutAnimation.k)) {
                                                    long j6 = lazyLayoutAnimation.d;
                                                    lazyLayoutAnimation.d = IntOffsetKt.a(((int) (j6 >> 32)) + ((int) (jA7 >> 32)), ((int) (jA7 & 4294967295L)) + ((int) (j6 & 4294967295L)));
                                                }
                                            } else {
                                                i22 = length17;
                                                arrayList14 = arrayList30;
                                                contextScope2 = contextScope4;
                                                arrayList15 = arrayList29;
                                            }
                                            i165++;
                                            length17 = i22;
                                            i152 = i166;
                                            arrayList29 = arrayList15;
                                            contextScope4 = contextScope2;
                                            arrayList30 = arrayList14;
                                        }
                                        i152 = i152;
                                        arrayList13 = arrayList30;
                                        contextScope = contextScope4;
                                        arrayList12 = arrayList29;
                                        itemInfo.a = i161;
                                        itemInfo.b = i159;
                                        long j7 = lazyStaggeredGridMeasuredItem8.r;
                                        int i167 = IntOffset.c;
                                        itemInfo.c = (int) (z17 ? j7 >> 32 : j7 & 4294967295L);
                                        lazyStaggeredGridItemPlacementAnimator.b(lazyStaggeredGridMeasuredItem8);
                                        break;
                                    }
                                    ArrayList arrayList31 = arrayList26;
                                    ArrayList arrayList32 = arrayList27;
                                    long j8 = lazyStaggeredGridMeasuredItem8.r;
                                    int i168 = IntOffset.c;
                                    int i169 = (int) (z17 ? j8 >> 32 : j8 & 4294967295L);
                                    ItemInfo itemInfo2 = new ItemInfo();
                                    itemInfo2.a = i161;
                                    itemInfo2.b = i159;
                                    itemInfo2.c = i169;
                                    itemInfo2.d = LazyStaggeredGridItemPlacementAnimatorKt.a;
                                    int size7 = list7.size();
                                    int length18 = itemInfo2.d.length;
                                    while (true) {
                                        lazyLayoutAnimationArr = itemInfo2.d;
                                        if (size7 >= length18) {
                                            break;
                                        }
                                        LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimationArr[size7];
                                        if (lazyLayoutAnimation2 != null) {
                                            lazyLayoutAnimation2.f();
                                        }
                                        size7++;
                                    }
                                    if (lazyLayoutAnimationArr.length != list7.size()) {
                                        itemInfo2.d = (LazyLayoutAnimation[]) Arrays.copyOf(itemInfo2.d, list7.size());
                                    }
                                    int size8 = list7.size();
                                    for (int i170 = 0; i170 < size8; i170++) {
                                        Object v3 = ((Placeable) list7.get(i170)).getV();
                                        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = v3 instanceof LazyLayoutAnimationSpecsNode ? (LazyLayoutAnimationSpecsNode) v3 : null;
                                        LazyLayoutAnimation[] lazyLayoutAnimationArr3 = itemInfo2.d;
                                        if (lazyLayoutAnimationSpecsNode == null) {
                                            LazyLayoutAnimation lazyLayoutAnimation3 = lazyLayoutAnimationArr3[i170];
                                            if (lazyLayoutAnimation3 != null) {
                                                lazyLayoutAnimation3.f();
                                            }
                                            itemInfo2.d[i170] = null;
                                        } else if (lazyLayoutAnimationArr3[i170] == null) {
                                            itemInfo2.d[i170] = new LazyLayoutAnimation(contextScope3);
                                        }
                                    }
                                    mutableScatterMap.j(obj2, itemInfo2);
                                    int iC5 = lazyLayoutKeyIndexMap.c(obj2);
                                    if (iC5 == -1 || lazyStaggeredGridMeasuredItem8.a == iC5) {
                                        ContextScope contextScope5 = contextScope3;
                                        long j9 = lazyStaggeredGridMeasuredItem8.r;
                                        int i171 = IntOffset.c;
                                        LazyStaggeredGridItemPlacementAnimator.a(lazyStaggeredGridMeasuredItem8, (int) (z17 ? j9 & 4294967295L : j9 >> 32), itemInfo2);
                                        arrayList13 = arrayList32;
                                        contextScope = contextScope5;
                                    } else {
                                        if (iC5 < i152) {
                                            arrayList16 = arrayList32;
                                            arrayList16.add(lazyStaggeredGridMeasuredItem8);
                                        } else {
                                            arrayList16 = arrayList32;
                                            arrayList31.add(lazyStaggeredGridMeasuredItem8);
                                        }
                                        contextScope = contextScope3;
                                        arrayList13 = arrayList16;
                                    }
                                    arrayList12 = arrayList31;
                                    break;
                                }
                                i162 = i163 + 1;
                                size6 = i164;
                            }
                            i157 = i160 + 1;
                            size5 = i158;
                            arrayList23 = arrayList28;
                            i152 = i152;
                            arrayList26 = arrayList12;
                            contextScope3 = contextScope;
                            arrayList27 = arrayList13;
                        }
                        arrayList2 = arrayList23;
                        ArrayList arrayList33 = arrayList26;
                        ArrayList arrayList34 = arrayList27;
                        int[] iArr23 = new int[i145];
                        for (int i172 = 0; i172 < i145; i172++) {
                            iArr23[i172] = 0;
                        }
                        if (arrayList34.isEmpty()) {
                            arrayList5 = arrayList34;
                        } else {
                            if (arrayList34.size() > 1) {
                                arrayList5 = arrayList34;
                                CollectionsKt.Z(arrayList5, new Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj3, Object obj4) {
                                        Object obj5 = ((LazyStaggeredGridMeasuredItem) obj4).b;
                                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj5)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyStaggeredGridMeasuredItem) obj3).b)));
                                    }
                                });
                            } else {
                                arrayList5 = arrayList34;
                            }
                            int size9 = arrayList5.size();
                            for (int i173 = 0; i173 < size9; i173++) {
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem9 = (LazyStaggeredGridMeasuredItem) arrayList5.get(i173);
                                int i174 = lazyStaggeredGridMeasuredItem9.e;
                                int i175 = iArr23[i174] + lazyStaggeredGridMeasuredItem9.l;
                                iArr23[i174] = i175;
                                int i176 = 0 - i175;
                                Object objB = mutableScatterMap.b(lazyStaggeredGridMeasuredItem9.b);
                                objB.getClass();
                                LazyStaggeredGridItemPlacementAnimator.a(lazyStaggeredGridMeasuredItem9, i176, (ItemInfo) objB);
                                lazyStaggeredGridItemPlacementAnimator.b(lazyStaggeredGridMeasuredItem9);
                            }
                            ArraysKt.u(iArr23, 0, 0, 6);
                        }
                        if (arrayList33.isEmpty()) {
                            arrayList6 = arrayList33;
                        } else {
                            if (arrayList33.size() > 1) {
                                arrayList6 = arrayList33;
                                CollectionsKt.Z(arrayList6, new Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj3, Object obj4) {
                                        Object obj5 = ((LazyStaggeredGridMeasuredItem) obj3).b;
                                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj5)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyStaggeredGridMeasuredItem) obj4).b)));
                                    }
                                });
                            } else {
                                arrayList6 = arrayList33;
                            }
                            int size10 = arrayList6.size();
                            for (int i177 = 0; i177 < size10; i177++) {
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem10 = (LazyStaggeredGridMeasuredItem) arrayList6.get(i177);
                                int i178 = lazyStaggeredGridMeasuredItem10.e;
                                int i179 = iArr23[i178];
                                iArr23[i178] = i179 + lazyStaggeredGridMeasuredItem10.l;
                                Object objB2 = mutableScatterMap.b(lazyStaggeredGridMeasuredItem10.b);
                                objB2.getClass();
                                LazyStaggeredGridItemPlacementAnimator.a(lazyStaggeredGridMeasuredItem10, i21 + i179, (ItemInfo) objB2);
                                lazyStaggeredGridItemPlacementAnimator.b(lazyStaggeredGridMeasuredItem10);
                            }
                            ArraysKt.u(iArr23, 0, 0, 6);
                        }
                        Object[] objArr4 = mutableScatterSet3.b;
                        long[] jArr2 = mutableScatterSet3.a;
                        int length19 = jArr2.length - 2;
                        if (length19 >= 0) {
                            long[] jArr3 = jArr2;
                            int i180 = 0;
                            while (true) {
                                long j10 = jArr3[i180];
                                long[] jArr4 = jArr3;
                                arrayList7 = arrayList5;
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i181 = 8 - ((~(i180 - length19)) >>> 31);
                                    int i182 = 0;
                                    while (i182 < i181) {
                                        if ((j10 & 255) < 128) {
                                            Object obj3 = objArr4[(i180 << 3) + i182];
                                            Object objB3 = mutableScatterMap.b(obj3);
                                            objB3.getClass();
                                            objArr2 = objArr4;
                                            ItemInfo itemInfo3 = (ItemInfo) objB3;
                                            j3 = j10;
                                            int iC6 = lazyStaggeredGridItemPlacementAnimator.b.c(obj3);
                                            if (iC6 == -1) {
                                                mutableScatterMap.h(obj3);
                                                mutableScatterSet2 = mutableScatterSet3;
                                            } else {
                                                mutableScatterSet2 = mutableScatterSet3;
                                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemB7 = lazyStaggeredGridMeasureContext$measuredItemProvider$1.b(SpanRange.a(itemInfo3.a, itemInfo3.b), iC6);
                                                lazyStaggeredGridMeasuredItemB7.q = true;
                                                LazyLayoutAnimation[] lazyLayoutAnimationArr4 = itemInfo3.d;
                                                int length20 = lazyLayoutAnimationArr4.length;
                                                int i183 = 0;
                                                while (true) {
                                                    if (i183 < length20) {
                                                        LazyLayoutAnimation lazyLayoutAnimation4 = lazyLayoutAnimationArr4[i183];
                                                        int i184 = i183;
                                                        if (lazyLayoutAnimation4 != null && lazyLayoutAnimation4.b()) {
                                                        }
                                                        i183 = i184 + 1;
                                                        length20 = length20;
                                                    } else {
                                                        if (iC6 == lazyLayoutKeyIndexMap.c(obj3)) {
                                                            mutableScatterMap.h(obj3);
                                                        }
                                                        i182++;
                                                        arrayList4 = arrayList11;
                                                        arrayList3 = arrayList10;
                                                        objArr4 = objArr2;
                                                        mutableScatterSet3 = mutableScatterSet2;
                                                        j10 = j3 >> 8;
                                                    }
                                                    if (iC6 < lazyStaggeredGridItemPlacementAnimator.c) {
                                                        arrayList11 = arrayList4;
                                                        arrayList11.add(lazyStaggeredGridMeasuredItemB7);
                                                        arrayList10 = arrayList3;
                                                    } else {
                                                        arrayList10 = arrayList3;
                                                        arrayList11 = arrayList4;
                                                        arrayList10.add(lazyStaggeredGridMeasuredItemB7);
                                                    }
                                                    i182++;
                                                    arrayList4 = arrayList11;
                                                    arrayList3 = arrayList10;
                                                    objArr4 = objArr2;
                                                    mutableScatterSet3 = mutableScatterSet2;
                                                    j10 = j3 >> 8;
                                                }
                                            }
                                        } else {
                                            objArr2 = objArr4;
                                            j3 = j10;
                                            mutableScatterSet2 = mutableScatterSet3;
                                        }
                                        arrayList10 = arrayList3;
                                        arrayList11 = arrayList4;
                                        i182++;
                                        arrayList4 = arrayList11;
                                        arrayList3 = arrayList10;
                                        objArr4 = objArr2;
                                        mutableScatterSet3 = mutableScatterSet2;
                                        j10 = j3 >> 8;
                                    }
                                    objArr = objArr4;
                                    mutableScatterSet = mutableScatterSet3;
                                    arrayList8 = arrayList3;
                                    arrayList9 = arrayList4;
                                    if (i181 != 8) {
                                        break;
                                    }
                                } else {
                                    objArr = objArr4;
                                    mutableScatterSet = mutableScatterSet3;
                                    arrayList8 = arrayList3;
                                    arrayList9 = arrayList4;
                                }
                                if (i180 == length19) {
                                    break;
                                }
                                i180++;
                                arrayList4 = arrayList9;
                                arrayList3 = arrayList8;
                                jArr3 = jArr4;
                                objArr4 = objArr;
                                mutableScatterSet3 = mutableScatterSet;
                                arrayList5 = arrayList7;
                            }
                        } else {
                            mutableScatterSet = mutableScatterSet3;
                            arrayList7 = arrayList5;
                            arrayList8 = arrayList3;
                            arrayList9 = arrayList4;
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList9.size() > 1) {
                                CollectionsKt.Z(arrayList9, new Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj4, Object obj5) {
                                        LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator2 = lazyStaggeredGridItemPlacementAnimator;
                                        return ComparisonsKt.a(Integer.valueOf(lazyStaggeredGridItemPlacementAnimator2.b.c(((LazyStaggeredGridMeasuredItem) obj5).b)), Integer.valueOf(lazyStaggeredGridItemPlacementAnimator2.b.c(((LazyStaggeredGridMeasuredItem) obj4).b)));
                                    }
                                });
                            }
                            int size11 = arrayList9.size();
                            for (int i185 = 0; i185 < size11; i185++) {
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem11 = (LazyStaggeredGridMeasuredItem) arrayList9.get(i185);
                                int i186 = lazyStaggeredGridMeasuredItem11.e;
                                int i187 = iArr23[i186] + lazyStaggeredGridMeasuredItem11.l;
                                iArr23[i186] = i187;
                                Object objB4 = mutableScatterMap.b(lazyStaggeredGridMeasuredItem11.b);
                                objB4.getClass();
                                lazyStaggeredGridMeasuredItem11.d(0 - i187, ((ItemInfo) objB4).c, i21);
                                arrayList2.add(lazyStaggeredGridMeasuredItem11);
                                lazyStaggeredGridItemPlacementAnimator.b(lazyStaggeredGridMeasuredItem11);
                            }
                            ArraysKt.u(iArr23, 0, 0, 6);
                        }
                        if (!arrayList8.isEmpty()) {
                            if (arrayList8.size() > 1) {
                                CollectionsKt.Z(arrayList8, new Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj4, Object obj5) {
                                        LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator2 = lazyStaggeredGridItemPlacementAnimator;
                                        return ComparisonsKt.a(Integer.valueOf(lazyStaggeredGridItemPlacementAnimator2.b.c(((LazyStaggeredGridMeasuredItem) obj4).b)), Integer.valueOf(lazyStaggeredGridItemPlacementAnimator2.b.c(((LazyStaggeredGridMeasuredItem) obj5).b)));
                                    }
                                });
                            }
                            int size12 = arrayList8.size();
                            for (int i188 = 0; i188 < size12; i188++) {
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem12 = (LazyStaggeredGridMeasuredItem) arrayList8.get(i188);
                                int i189 = lazyStaggeredGridMeasuredItem12.e;
                                int i190 = iArr23[i189];
                                iArr23[i189] = i190 + lazyStaggeredGridMeasuredItem12.l;
                                Object objB5 = mutableScatterMap.b(lazyStaggeredGridMeasuredItem12.b);
                                objB5.getClass();
                                lazyStaggeredGridMeasuredItem12.d(i21 + i190, ((ItemInfo) objB5).c, i21);
                                arrayList2.add(lazyStaggeredGridMeasuredItem12);
                                lazyStaggeredGridItemPlacementAnimator.b(lazyStaggeredGridMeasuredItem12);
                            }
                        }
                        arrayList7.clear();
                        arrayList6.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        mutableScatterSet.d();
                        i17 = length7;
                        i18 = 0;
                        while (true) {
                            if (i18 >= i17) {
                                z4 = false;
                                break;
                            }
                            i20 = i16;
                            if (iArr10[i18] > i20) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                z4 = true;
                                break;
                            }
                            i18++;
                            i16 = i20;
                        }
                        if (z4) {
                            iArr6 = iArr22;
                            length = iArr6.length;
                            i19 = 0;
                            while (true) {
                                if (i19 < length) {
                                    z6 = true;
                                    break;
                                }
                                if (iArr6[i19] < i144 - 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (!z7) {
                                    z6 = false;
                                    break;
                                }
                                i19++;
                            }
                            if (z6) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = true;
                        }
                        return new LazyStaggeredGridMeasureResult(iArr5, iArr21, f2, lazyLayoutMeasureScope2.V(i14, i15, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$29
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj4) {
                                ItemInfo itemInfo4;
                                LazyLayoutAnimation[] lazyLayoutAnimationArr5;
                                char c;
                                int i1410;
                                int i1411;
                                LazyStaggeredGridMeasureKt$measure$1$29 lazyStaggeredGridMeasureKt$measure$1$29 = this;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj4;
                                ArrayList arrayList210 = arrayList2;
                                int size13 = arrayList210.size();
                                int i1510 = 0;
                                while (true) {
                                    LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                                    if (i1510 >= size13) {
                                        lazyStaggeredGridMeasureContext3.a.v.getF();
                                        return Unit.a;
                                    }
                                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem13 = (LazyStaggeredGridMeasuredItem) arrayList210.get(i1510);
                                    boolean z18 = lazyStaggeredGridMeasuredItem13.d;
                                    if (lazyStaggeredGridMeasuredItem13.n == -1) {
                                        j.x("position() should be called first");
                                        return null;
                                    }
                                    List list8 = lazyStaggeredGridMeasuredItem13.c;
                                    int size14 = list8.size();
                                    int i1511 = 0;
                                    while (i1511 < size14) {
                                        Placeable placeable = (Placeable) list8.get(i1511);
                                        int i1512 = lazyStaggeredGridMeasuredItem13.o - (z18 ? placeable.g : placeable.f);
                                        int i1513 = lazyStaggeredGridMeasuredItem13.p;
                                        int i1514 = i1510;
                                        long jA8 = lazyStaggeredGridMeasuredItem13.r;
                                        LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator2 = lazyStaggeredGridMeasuredItem13.j;
                                        Object obj5 = lazyStaggeredGridMeasuredItem13.b;
                                        MutableScatterMap mutableScatterMap2 = lazyStaggeredGridItemPlacementAnimator2.a;
                                        LazyLayoutAnimation lazyLayoutAnimation5 = (mutableScatterMap2.c() || (itemInfo4 = (ItemInfo) mutableScatterMap2.b(obj5)) == null || (lazyLayoutAnimationArr5 = itemInfo4.d) == null) ? null : lazyLayoutAnimationArr5[i1511];
                                        if (lazyLayoutAnimation5 != null) {
                                            c = ' ';
                                            LazyLayoutAnimation lazyLayoutAnimation6 = lazyLayoutAnimation5;
                                            long j11 = ((IntOffset) lazyLayoutAnimation5.g.getF()).a;
                                            long jA9 = IntOffsetKt.a(((int) (j11 >> 32)) + ((int) (jA8 >> 32)), ((int) (jA8 & 4294967295L)) + ((int) (j11 & 4294967295L)));
                                            if ((lazyStaggeredGridMeasuredItem13.b(jA8) <= i1512 && lazyStaggeredGridMeasuredItem13.b(jA9) <= i1512) || (lazyStaggeredGridMeasuredItem13.b(jA8) >= i1513 && lazyStaggeredGridMeasuredItem13.b(jA9) >= i1513)) {
                                                lazyLayoutAnimation6.a();
                                            }
                                            jA8 = jA9;
                                        } else {
                                            c = ' ';
                                        }
                                        if (lazyStaggeredGridMeasureContext3.l) {
                                            int i1515 = IntOffset.c;
                                            if (z18) {
                                                i1410 = (int) (jA8 >> c);
                                            } else {
                                                i1410 = (lazyStaggeredGridMeasuredItem13.n - ((int) (jA8 >> c))) - (z18 ? placeable.g : placeable.f);
                                            }
                                            if (z18) {
                                                i1411 = (lazyStaggeredGridMeasuredItem13.n - ((int) (jA8 & 4294967295L))) - (z18 ? placeable.g : placeable.f);
                                            } else {
                                                i1411 = (int) (jA8 & 4294967295L);
                                            }
                                            jA8 = IntOffsetKt.a(i1410, i1411);
                                        }
                                        long j12 = lazyStaggeredGridMeasureContext3.i;
                                        int i1516 = IntOffset.c;
                                        placementScope = placementScope;
                                        Placeable.PlacementScope.i(placementScope, placeable, IntOffsetKt.a(((int) (jA8 >> c)) + ((int) (j12 >> c)), ((int) (jA8 & 4294967295L)) + ((int) (j12 & 4294967295L))), null, 6);
                                        i1511++;
                                        size14 = size14;
                                        i1510 = i1514;
                                    }
                                    i1510++;
                                    lazyStaggeredGridMeasureKt$measure$1$29 = this;
                                }
                            }
                        }), z5, lazyStaggeredGridMeasureContext.f, z15, i144, arrayList19, i40, i69, lazyStaggeredGridMeasureContext.m);
                    }
                }
                if (!arrayDequeArr[i138].isEmpty()) {
                    break;
                }
                i138++;
            }
            int i191 = Integer.MAX_VALUE;
            int i192 = 0;
            i25 = -1;
            while (i192 < i13) {
                int i193 = i192;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem13 = (LazyStaggeredGridMeasuredItem) arrayDequeArr[i192].h();
                int i194 = lazyStaggeredGridMeasuredItem13 != null ? lazyStaggeredGridMeasuredItem13.a : Integer.MAX_VALUE;
                if (i191 > i194) {
                    i191 = i194;
                    i25 = i193;
                }
                i192 = i193 + 1;
            }
            lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDequeArr[i25].removeFirst();
            i26 = lazyStaggeredGridMeasuredItem.e;
        } while (i26 != i25);
        c(iArrCopyOf4, SpanRange.a(i26, lazyStaggeredGridMeasuredItem.f));
        lazyStaggeredGridMeasureContext2.d.getClass();
        throw null;
    }

    public static final boolean e(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = lazyStaggeredGridMeasureContext.p;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (lazyStaggeredGridLaneInfo.d(iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (lazyStaggeredGridLaneInfo.d(iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int iF = lazyStaggeredGridLaneInfo.f(0);
        return (iF == 0 || iF == -1 || iF == -2) ? false : true;
    }

    public static final void f(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }
}
