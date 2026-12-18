package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/SlotWriter;", "", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SlotWriter {
    public final SlotTable a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final IntStack o;
    public final IntStack p;
    public final IntStack q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public PrioritySet v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/SlotWriter$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static List a(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z, boolean z2, boolean z3) {
            List list;
            List list2;
            boolean zB;
            List list3;
            int i2;
            Anchor anchorJ;
            List list4;
            Anchor anchorJ2;
            HashMap map;
            int iO = slotWriter.o(i);
            int i3 = i + iO;
            int iF = slotWriter.f(slotWriter.b, slotWriter.n(i));
            int iF2 = slotWriter.f(slotWriter.b, slotWriter.n(i3));
            int i4 = iF2 - iF;
            boolean z4 = i >= 0 && (slotWriter.b[(slotWriter.n(i) * 5) + 1] & 201326592) != 0;
            slotWriter2.q(iO);
            slotWriter2.r(i4, slotWriter2.r);
            if (slotWriter.f < i3) {
                slotWriter.u(i3);
            }
            if (slotWriter.j < iF2) {
                slotWriter.v(iF2, i3);
            }
            int[] iArr = slotWriter2.b;
            int i5 = slotWriter2.r;
            int i6 = i5 * 5;
            ArraysKt.l(i6, i * 5, i3 * 5, slotWriter.b, iArr);
            Object[] objArr = slotWriter2.c;
            int i7 = slotWriter2.h;
            ArraysKt.m(i7, iF, iF2, slotWriter.c, objArr);
            int i8 = slotWriter2.t;
            iArr[i6 + 2] = i8;
            int i9 = i5 - i;
            int i10 = i5 + iO;
            int iF3 = i7 - slotWriter2.f(iArr, i5);
            int i11 = slotWriter2.l;
            int i12 = slotWriter2.k;
            int length = objArr.length;
            int i13 = i11;
            int i14 = i5;
            while (i14 < i10) {
                if (i14 != i5) {
                    int i15 = (i14 * 5) + 2;
                    iArr[i15] = iArr[i15] + i9;
                }
                boolean z5 = z4;
                int iF4 = slotWriter2.f(iArr, i14) + iF3;
                if (iF4 > (i13 < i14 ? 0 : slotWriter2.j)) {
                    iF4 = -(((length - i12) - iF4) + 1);
                }
                iArr[(i14 * 5) + 4] = iF4;
                if (i14 == i13) {
                    i13++;
                }
                i14++;
                i7 = i7;
                z4 = z5;
            }
            boolean z6 = z4;
            int i16 = i7;
            slotWriter2.l = i13;
            int iE = SlotTableKt.e(slotWriter.d, i, slotWriter.m());
            int iE2 = SlotTableKt.e(slotWriter.d, i3, slotWriter.m());
            if (iE < iE2) {
                ArrayList arrayList = slotWriter.d;
                ArrayList arrayList2 = new ArrayList(iE2 - iE);
                int i17 = iE;
                while (i17 < iE2) {
                    int i18 = i17;
                    Anchor anchor = (Anchor) arrayList.get(i17);
                    int i19 = i9;
                    anchor.a += i19;
                    arrayList2.add(anchor);
                    i17 = i18 + 1;
                    i9 = i19;
                }
                slotWriter2.d.addAll(SlotTableKt.e(slotWriter2.d, slotWriter2.r, slotWriter2.m()), arrayList2);
                arrayList.subList(iE, iE2).clear();
                list = arrayList2;
            } else {
                list = EmptyList.f;
            }
            if (!list.isEmpty() && (map = slotWriter.e) != null) {
                HashMap map2 = slotWriter2.e;
                int size = list.size();
                for (int i20 = 0; i20 < size; i20++) {
                    Anchor anchor2 = (Anchor) list.get(i20);
                    GroupSourceInformation groupSourceInformation = (GroupSourceInformation) map.get(anchor2);
                    if (groupSourceInformation != null) {
                        map.remove(anchor2);
                        if (map2 == null) {
                            map2 = new HashMap();
                            slotWriter2.e = map2;
                        }
                        map2.put(anchor2, groupSourceInformation);
                    }
                }
                if (map.isEmpty()) {
                    slotWriter.e = null;
                }
            }
            int i21 = slotWriter2.t;
            HashMap map3 = slotWriter2.e;
            GroupSourceInformation groupSourceInformation2 = (map3 == null || (anchorJ2 = slotWriter2.J(i8)) == null) ? null : (GroupSourceInformation) map3.get(anchorJ2);
            if (groupSourceInformation2 != null) {
                int i22 = i21 + 1;
                int i23 = slotWriter2.r;
                int i24 = -1;
                while (i22 < i23) {
                    i24 = i22;
                    i22 = slotWriter2.b[(i22 * 5) + 3] + i22;
                }
                ArrayList arrayList3 = groupSourceInformation2.a;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    groupSourceInformation2.a = arrayList3;
                }
                if (i24 >= 0 && (anchorJ = slotWriter2.J(i24)) != null) {
                    int size2 = arrayList3.size();
                    int i25 = 0;
                    List list5 = list;
                    while (true) {
                        if (i25 >= size2) {
                            list3 = list5;
                            i2 = -1;
                            break;
                        }
                        Object obj = arrayList3.get(i25);
                        if (Intrinsics.a(obj, anchorJ)) {
                            list4 = list5;
                        } else {
                            list4 = list5;
                            if (!(obj instanceof GroupSourceInformation) || !((GroupSourceInformation) obj).a(anchorJ)) {
                                i25++;
                                list5 = list4;
                            }
                        }
                        i2 = i25;
                        list3 = list4;
                        break;
                    }
                }
                list3 = list;
                i2 = 0;
                arrayList3.add(i2, slotWriter2.b(i23));
                list2 = list3;
            } else {
                list2 = list;
            }
            int iY = slotWriter.y(slotWriter.b, i);
            if (!z3) {
                zB = false;
            } else if (z) {
                boolean z7 = iY >= 0;
                if (z7) {
                    slotWriter.H();
                    slotWriter.a(iY - slotWriter.r);
                    slotWriter.H();
                }
                slotWriter.a(i - slotWriter.r);
                boolean zA = slotWriter.A();
                if (z7) {
                    slotWriter.F();
                    slotWriter.h();
                    slotWriter.F();
                    slotWriter.h();
                }
                zB = zA;
            } else {
                zB = slotWriter.B(i, iO);
                slotWriter.C(iF, i4, i - 1);
            }
            if (zB) {
                ComposerKt.c("Unexpectedly removed anchors");
                throw null;
            }
            slotWriter2.n += SlotTableKt.d(iArr, i5) ? 1 : SlotTableKt.f(iArr, i5);
            if (z2) {
                slotWriter2.r = i10;
                slotWriter2.h = i16 + i4;
            }
            if (z6) {
                slotWriter2.M(i8);
            }
            return list2;
        }
    }

    public SlotWriter(SlotTable slotTable) {
        this.a = slotTable;
        int[] iArr = slotTable.f;
        this.b = iArr;
        Object[] objArr = slotTable.h;
        this.c = objArr;
        this.d = slotTable.m;
        this.e = slotTable.n;
        int i = slotTable.g;
        this.f = i;
        this.g = (iArr.length / 5) - i;
        int i2 = slotTable.i;
        this.j = i2;
        this.k = objArr.length - i2;
        this.l = i;
        this.o = new IntStack();
        this.p = new IntStack();
        this.q = new IntStack();
        this.s = i;
        this.t = -1;
    }

    public static void s(SlotWriter slotWriter) {
        int i = slotWriter.t;
        int iN = slotWriter.n(i);
        int[] iArr = slotWriter.b;
        int i2 = (iN * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        iArr[i2] = i3 | 134217728;
        if (SlotTableKt.a(iArr, iN)) {
            return;
        }
        slotWriter.M(slotWriter.y(slotWriter.b, i));
    }

    public final boolean A() {
        Anchor anchorJ;
        Anchor anchorJ2;
        GroupSourceInformation groupSourceInformation = null;
        if (this.m != 0) {
            ComposerKt.c("Cannot remove group while inserting");
            throw null;
        }
        int i = this.r;
        int i2 = this.h;
        int iE = E();
        int i3 = this.t;
        HashMap map = this.e;
        if (map != null && (anchorJ2 = J(i3)) != null) {
            groupSourceInformation = (GroupSourceInformation) map.get(anchorJ2);
        }
        if (groupSourceInformation != null && (anchorJ = J(i)) != null) {
            groupSourceInformation.c(anchorJ);
        }
        PrioritySet prioritySet = this.v;
        if (prioritySet != null) {
            ArrayList arrayList = prioritySet.a;
            while (!arrayList.isEmpty() && ((Number) CollectionsKt.w(arrayList)).intValue() >= i) {
                prioritySet.b();
            }
        }
        boolean zB = B(i, this.r - i);
        C(i2, this.h - i2, i - 1);
        this.r = i;
        this.h = i2;
        this.n -= iE;
        return zB;
    }

    public final boolean B(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            u(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iE = SlotTableKt.e(this.d, i3, l() - this.g);
                if (iE >= this.d.size()) {
                    iE--;
                }
                int i4 = iE + 1;
                int i5 = 0;
                while (iE >= 0) {
                    Anchor anchor = (Anchor) this.d.get(iE);
                    int iC = c(anchor);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        anchor.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iE + 1;
                        }
                        i4 = iE;
                    }
                    iE--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.f = i;
            this.g += i2;
            int i6 = this.l;
            if (i6 > i) {
                this.l = Math.max(i, i6 - i2);
            }
            int i7 = this.s;
            if (i7 >= this.f) {
                this.s = i7 - i2;
            }
            int i8 = this.t;
            if (i8 >= 0 && SlotTableKt.a(this.b, n(i8))) {
                M(i8);
            }
        }
        return z;
    }

    public final void C(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.k;
            int i5 = i + i2;
            v(i5, i3);
            this.j = i;
            this.k = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.i;
            if (i6 >= i) {
                this.i = i6 - i2;
            }
        }
    }

    public final Object D(int i, int i2, Object obj) {
        int iG = G(this.b, n(i));
        int iF = f(this.b, n(i + 1));
        int i3 = iG + i2;
        if (i3 >= iG && i3 < iF) {
            int iG2 = g(i3);
            Object[] objArr = this.c;
            Object obj2 = objArr[iG2];
            objArr[iG2] = obj;
            return obj2;
        }
        ComposerKt.c(("Write to an invalid slot index " + i2 + " for group " + i).toString());
        throw null;
    }

    public final int E() {
        int iN = n(this.r);
        int i = this.r;
        int[] iArr = this.b;
        int i2 = iArr[(iN * 5) + 3] + i;
        this.r = i2;
        this.h = f(iArr, n(i2));
        if (SlotTableKt.d(this.b, iN)) {
            return 1;
        }
        return SlotTableKt.f(this.b, iN);
    }

    public final void F() {
        int i = this.s;
        this.r = i;
        this.h = f(this.b, n(i));
    }

    public final int G(int[] iArr, int i) {
        if (i >= l()) {
            return this.c.length - this.k;
        }
        int iG = SlotTableKt.g(iArr, i);
        return iG < 0 ? (this.c.length - this.k) + iG + 1 : iG;
    }

    public final void H() {
        if (this.m != 0) {
            ComposerKt.c("Key must be supplied when inserting");
            throw null;
        }
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        I(0, composer$Companion$Empty$1, composer$Companion$Empty$1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i, Object obj, Object obj2, boolean z) {
        int i2;
        Anchor anchorJ;
        int i3 = this.t;
        Object[] objArr = this.m > 0;
        this.q.b(this.n);
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (objArr == true) {
            q(1);
            int i4 = this.r;
            int iN = n(i4);
            int i5 = obj != composer$Companion$Empty$1 ? 1 : 0;
            int i6 = (z || obj2 == composer$Companion$Empty$1) ? 0 : 1;
            int[] iArr = this.b;
            int i7 = this.t;
            int i8 = this.h;
            int i9 = z ? 1073741824 : 0;
            int i10 = i5 != 0 ? 536870912 : 0;
            int i11 = i6 != 0 ? 268435456 : 0;
            int i12 = iN * 5;
            iArr[i12] = i;
            iArr[i12 + 1] = i9 | i10 | i11;
            iArr[i12 + 2] = i7;
            iArr[i12 + 3] = 0;
            iArr[i12 + 4] = i8;
            this.i = i8;
            int i13 = (z ? 1 : 0) + i5 + i6;
            if (i13 > 0) {
                r(i13, i4);
                Object[] objArr2 = this.c;
                int i14 = this.h;
                if (z) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (i5 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (i6 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.h = i14;
            }
            this.n = 0;
            i2 = i4 + 1;
            this.t = i4;
            this.r = i2;
            if (i3 >= 0) {
                HashMap map = this.e;
                GroupSourceInformation groupSourceInformation = null;
                if (map != null && (anchorJ = J(i3)) != null) {
                    groupSourceInformation = (GroupSourceInformation) map.get(anchorJ);
                }
                if (groupSourceInformation != null) {
                    GroupSourceInformation groupSourceInformationB = groupSourceInformation.b();
                    Anchor anchorB = b(i4);
                    ArrayList arrayList = groupSourceInformationB.a;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    groupSourceInformationB.a = arrayList;
                    arrayList.add(anchorB);
                }
            }
        } else {
            this.o.b(i3);
            this.p.b((l() - this.g) - this.s);
            int i15 = this.r;
            int iN2 = n(i15);
            if (!Intrinsics.a(obj2, composer$Companion$Empty$1)) {
                if (z) {
                    N(this.r, obj2);
                } else {
                    L(obj2);
                }
            }
            this.h = G(this.b, iN2);
            this.i = f(this.b, n(this.r + 1));
            this.n = SlotTableKt.f(this.b, iN2);
            this.t = i15;
            this.r = i15 + 1;
            i2 = i15 + this.b[(iN2 * 5) + 3];
        }
        this.s = i2;
    }

    public final Anchor J(int i) {
        ArrayList arrayList;
        int iJ;
        if (i < 0 || i >= m() || (iJ = SlotTableKt.j((arrayList = this.d), i, m())) < 0) {
            return null;
        }
        return (Anchor) arrayList.get(iJ);
    }

    public final void K(Object obj) {
        if (this.m > 0) {
            r(1, this.t);
        }
        Object[] objArr = this.c;
        int i = this.h;
        this.h = i + 1;
        Object obj2 = objArr[g(i)];
        int i2 = this.h;
        if (i2 <= this.i) {
            this.c[g(i2 - 1)] = obj;
        } else {
            ComposerKt.c("Writing to an invalid slot");
            throw null;
        }
    }

    public final void L(Object obj) {
        int iN = n(this.r);
        if (!SlotTableKt.b(this.b, iN)) {
            ComposerKt.c("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        int iF = f(iArr, iN);
        int i = 1;
        switch (iArr[(iN * 5) + 1] >> 29) {
            case 0:
                i = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        objArr[g(i + iF)] = obj;
    }

    public final void M(int i) {
        if (i >= 0) {
            PrioritySet prioritySet = this.v;
            if (prioritySet == null) {
                prioritySet = new PrioritySet();
                this.v = prioritySet;
            }
            prioritySet.a(i);
        }
    }

    public final void N(int i, Object obj) {
        int iN = n(i);
        int[] iArr = this.b;
        if (iN < iArr.length && SlotTableKt.d(iArr, iN)) {
            this.c[g(f(this.b, iN))] = obj;
            return;
        }
        ComposerKt.c(("Updating the node of a group at " + i + " that was not created with as a node group").toString());
        throw null;
    }

    public final void a(int i) {
        if (i < 0) {
            ComposerKt.c("Cannot seek backwards");
            throw null;
        }
        if (this.m > 0) {
            j.m("Cannot call seek() while inserting");
            return;
        }
        if (i == 0) {
            return;
        }
        int i2 = this.r + i;
        if (i2 >= this.t && i2 <= this.s) {
            this.r = i2;
            int iF = f(this.b, n(i2));
            this.h = iF;
            this.i = iF;
            return;
        }
        ComposerKt.c(("Cannot seek outside the current group (" + this.t + '-' + this.s + ')').toString());
        throw null;
    }

    public final Anchor b(int i) {
        ArrayList arrayList = this.d;
        int iJ = SlotTableKt.j(arrayList, i, m());
        if (iJ >= 0) {
            return (Anchor) arrayList.get(iJ);
        }
        if (i > this.f) {
            i = -(m() - i);
        }
        Anchor anchor = new Anchor(i);
        arrayList.add(-(iJ + 1), anchor);
        return anchor;
    }

    public final int c(Anchor anchor) {
        int i = anchor.a;
        return i < 0 ? m() + i : i;
    }

    public final void d() {
        int i = this.m;
        this.m = i + 1;
        if (i == 0) {
            this.p.b((l() - this.g) - this.s);
        }
    }

    public final void e() {
        this.u = true;
        if (this.o.b == 0) {
            u(m());
            v(this.c.length - this.k, this.f);
            int i = this.j;
            Arrays.fill(this.c, i, this.k + i, (Object) null);
            z();
        }
        int[] iArr = this.b;
        int i2 = this.f;
        Object[] objArr = this.c;
        int i3 = this.j;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        SlotTable slotTable = this.a;
        if (!slotTable.k) {
            j.x("Unexpected writer close()");
            return;
        }
        slotTable.k = false;
        slotTable.f = iArr;
        slotTable.g = i2;
        slotTable.h = objArr;
        slotTable.i = i3;
        slotTable.m = arrayList;
        slotTable.n = map;
    }

    public final int f(int[] iArr, int i) {
        if (i >= l()) {
            return this.c.length - this.k;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.c.length - this.k) + i2 + 1 : i2;
    }

    public final int g(int i) {
        return i < this.j ? i : i + this.k;
    }

    public final void h() {
        boolean z = this.m > 0;
        int i = this.r;
        int i2 = this.s;
        int i3 = this.t;
        int iN = n(i3);
        int i4 = this.n;
        int i5 = i - i3;
        boolean zD = SlotTableKt.d(this.b, iN);
        IntStack intStack = this.q;
        if (z) {
            SlotTableKt.h(iN, i5, this.b);
            SlotTableKt.i(iN, i4, this.b);
            this.n = intStack.a() + (zD ? 1 : i4);
            this.t = y(this.b, i3);
            return;
        }
        if (i != i2) {
            ComposerKt.c("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.b;
        int i6 = iArr[(iN * 5) + 3];
        int iF = SlotTableKt.f(iArr, iN);
        SlotTableKt.h(iN, i5, this.b);
        SlotTableKt.i(iN, i4, this.b);
        int iA = this.o.a();
        this.s = (l() - this.g) - this.p.a();
        this.t = iA;
        int iY = y(this.b, i3);
        int iA2 = intStack.a();
        this.n = iA2;
        if (iY == iA) {
            this.n = iA2 + (zD ? 0 : i4 - iF);
            return;
        }
        int i7 = i5 - i6;
        int i8 = zD ? 0 : i4 - iF;
        if (i7 != 0 || i8 != 0) {
            while (iY != 0 && iY != iA && (i8 != 0 || i7 != 0)) {
                int iN2 = n(iY);
                if (i7 != 0) {
                    int[] iArr2 = this.b;
                    SlotTableKt.h(iN2, iArr2[(iN2 * 5) + 3] + i7, iArr2);
                }
                if (i8 != 0) {
                    int[] iArr3 = this.b;
                    SlotTableKt.i(iN2, SlotTableKt.f(iArr3, iN2) + i8, iArr3);
                }
                if (SlotTableKt.d(this.b, iN2)) {
                    i8 = 0;
                }
                iY = y(this.b, iY);
            }
        }
        this.n += i8;
    }

    public final void i() {
        int i = this.m;
        if (i <= 0) {
            j.m("Unbalanced begin/end insert");
            return;
        }
        int i2 = i - 1;
        this.m = i2;
        if (i2 == 0) {
            if (this.q.b == this.o.b) {
                this.s = (l() - this.g) - this.p.a();
            } else {
                ComposerKt.c("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void j(int i) {
        if (this.m > 0) {
            ComposerKt.c("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i2 = this.t;
        if (i2 != i) {
            if (i < i2 || i >= this.s) {
                ComposerKt.c(("Started group at " + i + " must be a subgroup of the group at " + i2).toString());
                throw null;
            }
            int i3 = this.r;
            int i4 = this.h;
            int i5 = this.i;
            this.r = i;
            H();
            this.r = i3;
            this.h = i4;
            this.i = i5;
        }
    }

    public final void k(int i, int i2, int i3) {
        if (i >= this.f) {
            i = -((m() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(n(i3) * 5) + 2] = i;
            int i4 = this.b[(n(i3) * 5) + 3] + i3;
            k(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public final int l() {
        return this.b.length / 5;
    }

    public final int m() {
        return l() - this.g;
    }

    public final int n(int i) {
        return i < this.f ? i : i + this.g;
    }

    public final int o(int i) {
        return this.b[(n(i) * 5) + 3];
    }

    public final boolean p(int i, int i2) {
        int iL;
        int iO;
        if (i2 == this.t) {
            iL = this.s;
        } else {
            IntStack intStack = this.o;
            int i3 = intStack.b;
            if (i2 > (i3 > 0 ? intStack.a[i3 - 1] : 0)) {
                iO = o(i2);
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    }
                    if (intStack.a[i4] == i2) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    iO = o(i2);
                } else {
                    iL = (l() - this.g) - this.p.a[i4];
                }
            }
            iL = iO + i2;
        }
        return i > i2 && i < iL;
    }

    public final void q(int i) {
        if (i > 0) {
            int i2 = this.r;
            u(i2);
            int i3 = this.f;
            int i4 = this.g;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                ArraysKt.l(0, 0, i3 * 5, iArr, iArr2);
                ArraysKt.l((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.s;
            if (i7 >= i3) {
                this.s = i7 + i;
            }
            int i8 = i3 + i;
            this.f = i8;
            this.g = i4 - i;
            int iF = i5 > 0 ? f(this.b, n(i2 + i)) : 0;
            int i9 = this.l >= i3 ? this.j : 0;
            int i10 = this.k;
            int length2 = this.c.length;
            if (iF > i9) {
                iF = -(((length2 - i10) - iF) + 1);
            }
            for (int i11 = i3; i11 < i8; i11++) {
                this.b[(i11 * 5) + 4] = iF;
            }
            int i12 = this.l;
            if (i12 >= i3) {
                this.l = i12 + i;
            }
        }
    }

    public final void r(int i, int i2) {
        if (i > 0) {
            v(this.h, i2);
            int i3 = this.j;
            int i4 = this.k;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                ArraysKt.m(0, 0, i3, objArr, objArr2);
                ArraysKt.m(i3 + i7, i4 + i3, length, objArr, objArr2);
                this.c = objArr2;
                i4 = i7;
            }
            int i8 = this.i;
            if (i8 >= i3) {
                this.i = i8 + i;
            }
            this.j = i3 + i;
            this.k = i4 - i;
        }
    }

    public final void t(SlotTable slotTable, int i) {
        ComposerKt.g(this.m > 0);
        if (i == 0 && this.r == 0 && this.a.g == 0) {
            int[] iArr = slotTable.f;
            int i2 = iArr[(i * 5) + 3];
            int i3 = slotTable.g;
            if (i2 == i3) {
                int[] iArr2 = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                Object[] objArr2 = slotTable.h;
                int i4 = slotTable.i;
                HashMap map2 = slotTable.n;
                this.b = iArr;
                this.c = objArr2;
                this.d = slotTable.m;
                this.f = i3;
                this.g = (iArr.length / 5) - i3;
                this.j = i4;
                this.k = objArr2.length - i4;
                this.l = i3;
                this.e = map2;
                slotTable.f = iArr2;
                slotTable.g = 0;
                slotTable.h = objArr;
                slotTable.i = 0;
                slotTable.m = arrayList;
                slotTable.n = map;
                return;
            }
        }
        SlotWriter slotWriterE = slotTable.e();
        try {
            Companion.a(slotWriterE, i, this, true, true, false);
        } finally {
            slotWriterE.e();
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.r + " end=" + this.s + " size = " + m() + " gap=" + this.f + '-' + (this.f + this.g) + ')';
    }

    public final void u(int i) {
        Anchor anchor;
        int i2;
        Anchor anchor2;
        int i3;
        int i4;
        int i5 = this.g;
        int i6 = this.f;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iL = l() - this.g;
                ArrayList arrayList = this.d;
                if (i6 < i) {
                    for (int iE = SlotTableKt.e(arrayList, i6, iL); iE < this.d.size() && (i3 = (anchor2 = (Anchor) this.d.get(iE)).a) < 0 && (i4 = i3 + iL) < i; iE++) {
                        anchor2.a = i4;
                    }
                } else {
                    for (int iE2 = SlotTableKt.e(arrayList, i, iL); iE2 < this.d.size() && (i2 = (anchor = (Anchor) this.d.get(iE2)).a) >= 0; iE2++) {
                        anchor.a = -(iL - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    ArraysKt.l(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    ArraysKt.l(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iL2 = l();
            ComposerKt.g(i6 < iL2);
            while (i6 < iL2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.b[i10];
                int iM = i11 > -2 ? i11 : (m() + i11) - (-2);
                if (iM >= i) {
                    iM = -((m() - iM) - (-2));
                }
                if (iM != i11) {
                    this.b[i10] = iM;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.f = i;
    }

    public final void v(int i, int i2) {
        int i3 = this.k;
        int i4 = this.j;
        int i5 = this.l;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                ArraysKt.m(i + i3, i, i4, objArr, objArr);
            } else {
                ArraysKt.m(i4, i4 + i3, i + i3, objArr, objArr);
            }
        }
        int iMin = Math.min(i2 + 1, m());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iN = n(iMin);
                int iN2 = n(i5);
                int i6 = this.f;
                while (iN < iN2) {
                    int[] iArr = this.b;
                    int i7 = (iN * 5) + 4;
                    int i8 = iArr[i7];
                    if (i8 < 0) {
                        ComposerKt.c("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i7] = -((length - i8) + 1);
                    iN++;
                    if (iN == i6) {
                        iN += this.g;
                    }
                }
            } else {
                int iN3 = n(i5);
                int iN4 = n(iMin);
                while (iN3 < iN4) {
                    int[] iArr2 = this.b;
                    int i9 = (iN3 * 5) + 4;
                    int i10 = iArr2[i9];
                    if (i10 >= 0) {
                        ComposerKt.c("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i9] = i10 + length + 1;
                    iN3++;
                    if (iN3 == this.f) {
                        iN3 += this.g;
                    }
                }
            }
            this.l = iMin;
        }
        this.j = i;
    }

    public final List w(Anchor anchor, SlotWriter slotWriter) {
        ComposerKt.g(slotWriter.m > 0);
        ComposerKt.g(this.m == 0);
        ComposerKt.g(anchor.a != Integer.MIN_VALUE);
        int iC = c(anchor) + 1;
        int i = this.r;
        ComposerKt.g(i <= iC && iC < this.s);
        int iY = y(this.b, iC);
        int iO = o(iC);
        int iF = SlotTableKt.d(this.b, n(iC)) ? 1 : SlotTableKt.f(this.b, n(iC));
        List listA = Companion.a(this, iC, slotWriter, false, false, true);
        M(iY);
        boolean z = iF > 0;
        while (iY >= i) {
            int iN = n(iY);
            int[] iArr = this.b;
            SlotTableKt.h(iN, iArr[(iN * 5) + 3] - iO, iArr);
            if (z) {
                if (SlotTableKt.d(this.b, iN)) {
                    z = false;
                } else {
                    int[] iArr2 = this.b;
                    SlotTableKt.i(iN, SlotTableKt.f(iArr2, iN) - iF, iArr2);
                }
            }
            iY = y(this.b, iY);
        }
        if (z) {
            ComposerKt.g(this.n >= iF);
            this.n -= iF;
        }
        return listA;
    }

    public final Object x(int i) {
        int iN = n(i);
        if (SlotTableKt.d(this.b, iN)) {
            return this.c[g(f(this.b, iN))];
        }
        return null;
    }

    public final int y(int[] iArr, int i) {
        int i2 = iArr[(n(i) * 5) + 2];
        return i2 > -2 ? i2 : (m() + i2) - (-2);
    }

    public final void z() {
        boolean z;
        PrioritySet prioritySet = this.v;
        if (prioritySet != null) {
            while (!prioritySet.a.isEmpty()) {
                int iB = prioritySet.b();
                int iN = n(iB);
                int iO = iB + 1;
                int iO2 = o(iB) + iB;
                while (true) {
                    if (iO >= iO2) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(n(iO) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iO += o(iO);
                    }
                }
                if (SlotTableKt.a(this.b, iN) != z) {
                    int[] iArr = this.b;
                    int i = (iN * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iY = y(iArr, iB);
                    if (iY >= 0) {
                        prioritySet.a(iY);
                    }
                }
            }
        }
    }
}
