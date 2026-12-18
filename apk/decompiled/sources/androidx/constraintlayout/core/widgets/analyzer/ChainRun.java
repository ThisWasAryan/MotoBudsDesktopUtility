package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import defpackage.e3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ChainRun extends WidgetRun {
    public final ArrayList k;
    public int l;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        super(constraintWidget);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        ConstraintWidget constraintWidget3 = this.b;
        ConstraintWidget constraintWidgetN = constraintWidget3.n(i);
        while (true) {
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = constraintWidgetN;
            if (constraintWidget3 == null) {
                break;
            } else {
                constraintWidgetN = constraintWidget3.n(this.f);
            }
        }
        this.b = constraintWidget2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? constraintWidget2.d : i2 == 1 ? constraintWidget2.e : null);
        ConstraintWidget constraintWidgetM = constraintWidget2.m(this.f);
        while (constraintWidgetM != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? constraintWidgetM.d : i3 == 1 ? constraintWidgetM.e : null);
            constraintWidgetM = constraintWidgetM.m(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            WidgetRun widgetRun = (WidgetRun) obj;
            int i5 = this.f;
            if (i5 == 0) {
                widgetRun.b.b = this;
            } else if (i5 == 1) {
                widgetRun.b.c = this;
            }
        }
        if (this.f == 0 && ((ConstraintWidgetContainer) this.b.V).w0 && arrayList.size() > 1) {
            this.b = ((WidgetRun) e3.d(arrayList, 1)).b;
        }
        int i6 = this.f;
        ConstraintWidget constraintWidget4 = this.b;
        this.l = i6 == 0 ? constraintWidget4.k0 : constraintWidget4.l0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e6 A[ADDED_TO_REGION] */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public final void a(Dependency dependency) {
        int i;
        int i2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f3;
        DependencyNode dependencyNode = this.h;
        if (dependencyNode.j) {
            DependencyNode dependencyNode2 = this.i;
            if (dependencyNode2.j) {
                ConstraintWidget constraintWidget = this.b.V;
                boolean z2 = constraintWidget instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) constraintWidget).w0 : false;
                int i13 = dependencyNode2.g - dependencyNode.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((WidgetRun) arrayList.get(i14)).b.i0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((WidgetRun) arrayList.get(i16)).b.i0 != 8) {
                        i = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.h;
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i18 = 0;
                    i5 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    while (i18 < size) {
                        WidgetRun widgetRun = (WidgetRun) arrayList.get(i18);
                        boolean z3 = z2;
                        ConstraintWidget constraintWidget2 = widgetRun.b;
                        int i21 = i17;
                        if (constraintWidget2.i0 != i2) {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += widgetRun.h.f;
                            }
                            DimensionDependency dimensionDependency = widgetRun.e;
                            int i22 = dimensionDependency.g;
                            boolean z4 = widgetRun.d != dimensionBehaviour;
                            if (z4) {
                                int i23 = this.f;
                                if (i23 == 0 && !constraintWidget2.d.e.j) {
                                    return;
                                }
                                if (i23 == 1 && !constraintWidget2.e.e.j) {
                                    return;
                                } else {
                                    i11 = i5;
                                }
                            } else {
                                i11 = i5;
                                if (widgetRun.a == 1 && i21 == 0) {
                                    i12 = dimensionDependency.m;
                                    i19++;
                                } else {
                                    if (dimensionDependency.j) {
                                        i12 = i22;
                                    }
                                    if (z4) {
                                        i5 = i11 + i12;
                                    } else {
                                        i19++;
                                        f3 = constraintWidget2.m0[this.f];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                        i5 = i11;
                                    }
                                    if (i18 >= i15 && i18 < i) {
                                        i5 += -widgetRun.i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f3 = constraintWidget2.m0[this.f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                    i5 = i11;
                                } else {
                                    i5 = i11 + i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i22;
                            if (z4) {
                                i19++;
                                f3 = constraintWidget2.m0[this.f];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                                i5 = i11;
                            } else {
                                i5 = i11 + i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i17 = i21;
                        i2 = 8;
                    }
                    z = z2;
                    int i24 = i17;
                    if (i5 < i13 || i19 == 0) {
                        i3 = i19;
                        i4 = i20;
                        break;
                    } else {
                        i17 = i24 + 1;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i25 = dependencyNode.g;
                if (z) {
                    i25 = dependencyNode2.g;
                }
                float f4 = 0.5f;
                if (i5 > i13) {
                    i25 = z ? i25 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i25 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f5 = i13 - i5;
                    int i26 = (int) ((f5 / i3) + 0.5f);
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < size) {
                        float f6 = f4;
                        WidgetRun widgetRun2 = (WidgetRun) arrayList.get(i27);
                        int i29 = i25;
                        ConstraintWidget constraintWidget3 = widgetRun2.b;
                        int i30 = i3;
                        DimensionDependency dimensionDependency2 = widgetRun2.e;
                        float f7 = f5;
                        int i31 = i26;
                        if (constraintWidget3.i0 != 8 && widgetRun2.d == dimensionBehaviour && !dimensionDependency2.j) {
                            int i32 = f > 0.0f ? (int) (((constraintWidget3.m0[this.f] * f7) / f) + f6) : i31;
                            if (this.f == 0) {
                                i9 = constraintWidget3.v;
                                i10 = constraintWidget3.u;
                            } else {
                                i9 = constraintWidget3.y;
                                i10 = constraintWidget3.x;
                            }
                            int iMax = Math.max(i10, widgetRun2.a == 1 ? Math.min(i32, dimensionDependency2.m) : i32);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i32) {
                                i28++;
                                i32 = iMax;
                            }
                            dimensionDependency2.d(i32);
                        }
                        i27++;
                        i25 = i29;
                        f4 = f6;
                        i3 = i30;
                        f5 = f7;
                        i26 = i31;
                    }
                    i6 = i25;
                    f2 = f4;
                    int i33 = i3;
                    if (i28 > 0) {
                        i3 = i33 - i28;
                        i5 = 0;
                        for (int i34 = 0; i34 < size; i34++) {
                            WidgetRun widgetRun3 = (WidgetRun) arrayList.get(i34);
                            if (widgetRun3.b.i0 != 8) {
                                if (i34 > 0 && i34 >= i14) {
                                    i5 += widgetRun3.h.f;
                                }
                                i5 += widgetRun3.e.g;
                                if (i34 < i15 && i34 < i) {
                                    i5 += -widgetRun3.i.f;
                                }
                            }
                        }
                    } else {
                        i3 = i33;
                    }
                    i8 = 2;
                    if (this.l == 2 && i28 == 0) {
                        i7 = 0;
                        this.l = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i25;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i13) {
                    this.l = i8;
                }
                if (i4 > 0 && i3 == 0 && i14 == i) {
                    this.l = i8;
                }
                int i35 = this.l;
                if (i35 == 1) {
                    int i36 = i4 > 1 ? (i13 - i5) / (i4 - 1) : i4 == 1 ? (i13 - i5) / 2 : i7;
                    if (i3 > 0) {
                        i36 = i7;
                    }
                    int i37 = i6;
                    for (int i38 = i7; i38 < size; i38++) {
                        WidgetRun widgetRun4 = (WidgetRun) arrayList.get(z ? size - (i38 + 1) : i38);
                        ConstraintWidget constraintWidget4 = widgetRun4.b;
                        DependencyNode dependencyNode3 = widgetRun4.i;
                        DependencyNode dependencyNode4 = widgetRun4.h;
                        if (constraintWidget4.i0 == 8) {
                            dependencyNode4.d(i37);
                            dependencyNode3.d(i37);
                        } else {
                            if (i38 > 0) {
                                i37 = z ? i37 - i36 : i37 + i36;
                            }
                            if (i38 > 0 && i38 >= i14) {
                                i37 = z ? i37 - dependencyNode4.f : i37 + dependencyNode4.f;
                            }
                            if (z) {
                                dependencyNode3.d(i37);
                            } else {
                                dependencyNode4.d(i37);
                            }
                            DimensionDependency dimensionDependency3 = widgetRun4.e;
                            int i39 = dimensionDependency3.g;
                            if (widgetRun4.d == dimensionBehaviour && widgetRun4.a == 1) {
                                i39 = dimensionDependency3.m;
                            }
                            i37 = z ? i37 - i39 : i37 + i39;
                            if (z) {
                                dependencyNode4.d(i37);
                            } else {
                                dependencyNode3.d(i37);
                            }
                            widgetRun4.g = true;
                            if (i38 < i15 && i38 < i) {
                                i37 = z ? i37 - (-dependencyNode3.f) : i37 + (-dependencyNode3.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 0) {
                    int i40 = (i13 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i40 = i7;
                    }
                    int i41 = i6;
                    for (int i42 = i7; i42 < size; i42++) {
                        WidgetRun widgetRun5 = (WidgetRun) arrayList.get(z ? size - (i42 + 1) : i42);
                        ConstraintWidget constraintWidget5 = widgetRun5.b;
                        DependencyNode dependencyNode5 = widgetRun5.i;
                        DependencyNode dependencyNode6 = widgetRun5.h;
                        if (constraintWidget5.i0 == 8) {
                            dependencyNode6.d(i41);
                            dependencyNode5.d(i41);
                        } else {
                            int i43 = z ? i41 - i40 : i41 + i40;
                            if (i42 > 0 && i42 >= i14) {
                                i43 = z ? i43 - dependencyNode6.f : i43 + dependencyNode6.f;
                            }
                            if (z) {
                                dependencyNode5.d(i43);
                            } else {
                                dependencyNode6.d(i43);
                            }
                            DimensionDependency dimensionDependency4 = widgetRun5.e;
                            int iMin = dimensionDependency4.g;
                            if (widgetRun5.d == dimensionBehaviour && widgetRun5.a == 1) {
                                iMin = Math.min(iMin, dimensionDependency4.m);
                            }
                            i41 = z ? i43 - iMin : i43 + iMin;
                            if (z) {
                                dependencyNode6.d(i41);
                            } else {
                                dependencyNode5.d(i41);
                            }
                            if (i42 < i15 && i42 < i) {
                                i41 = z ? i41 - (-dependencyNode5.f) : i41 + (-dependencyNode5.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 2) {
                    int i44 = this.f;
                    ConstraintWidget constraintWidget6 = this.b;
                    float f8 = i44 == 0 ? constraintWidget6.f0 : constraintWidget6.g0;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i45 = (int) (((i13 - i5) * f8) + f2);
                    if (i45 < 0 || i3 > 0) {
                        i45 = i7;
                    }
                    int i46 = z ? i6 - i45 : i6 + i45;
                    for (int i47 = i7; i47 < size; i47++) {
                        WidgetRun widgetRun6 = (WidgetRun) arrayList.get(z ? size - (i47 + 1) : i47);
                        ConstraintWidget constraintWidget7 = widgetRun6.b;
                        DependencyNode dependencyNode7 = widgetRun6.i;
                        DependencyNode dependencyNode8 = widgetRun6.h;
                        if (constraintWidget7.i0 == 8) {
                            dependencyNode8.d(i46);
                            dependencyNode7.d(i46);
                        } else {
                            if (i47 > 0 && i47 >= i14) {
                                i46 = z ? i46 - dependencyNode8.f : i46 + dependencyNode8.f;
                            }
                            if (z) {
                                dependencyNode7.d(i46);
                            } else {
                                dependencyNode8.d(i46);
                            }
                            DimensionDependency dimensionDependency5 = widgetRun6.e;
                            int i48 = dimensionDependency5.g;
                            if (widgetRun6.d == dimensionBehaviour && widgetRun6.a == 1) {
                                i48 = dimensionDependency5.m;
                            }
                            i46 = z ? i46 - i48 : i46 + i48;
                            if (z) {
                                dependencyNode8.d(i46);
                            } else {
                                dependencyNode7.d(i46);
                            }
                            if (i47 < i15 && i47 < i) {
                                i46 = z ? i46 - (-dependencyNode7.f) : i46 + (-dependencyNode7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(0)).b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        DependencyNode dependencyNode = this.i;
        DependencyNode dependencyNode2 = this.h;
        if (i2 == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.J;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.L;
            DependencyNode dependencyNodeI = WidgetRun.i(constraintAnchor, 0);
            int iE = constraintAnchor.e();
            ConstraintWidget constraintWidgetM = m();
            if (constraintWidgetM != null) {
                iE = constraintWidgetM.J.e();
            }
            if (dependencyNodeI != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI, iE);
            }
            DependencyNode dependencyNodeI2 = WidgetRun.i(constraintAnchor2, 0);
            int iE2 = constraintAnchor2.e();
            ConstraintWidget constraintWidgetN = n();
            if (constraintWidgetN != null) {
                iE2 = constraintWidgetN.L.e();
            }
            if (dependencyNodeI2 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI2, -iE2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.K;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.M;
            DependencyNode dependencyNodeI3 = WidgetRun.i(constraintAnchor3, 1);
            int iE3 = constraintAnchor3.e();
            ConstraintWidget constraintWidgetM2 = m();
            if (constraintWidgetM2 != null) {
                iE3 = constraintWidgetM2.K.e();
            }
            if (dependencyNodeI3 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI3, iE3);
            }
            DependencyNode dependencyNodeI4 = WidgetRun.i(constraintAnchor4, 1);
            int iE4 = constraintAnchor4.e();
            ConstraintWidget constraintWidgetN2 = n();
            if (constraintWidgetN2 != null) {
                iE4 = constraintWidgetN2.M.e();
            }
            if (dependencyNodeI4 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI4, -iE4);
            }
        }
        dependencyNode2.a = this;
        dependencyNode.a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((WidgetRun) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun widgetRun = (WidgetRun) arrayList.get(i);
            j = ((long) widgetRun.i.f) + widgetRun.j() + j + ((long) widgetRun.h.f);
        }
        return j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final ConstraintWidget m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(i)).b;
            if (constraintWidget.i0 != 8) {
                return constraintWidget;
            }
            i++;
        }
    }

    public final ConstraintWidget n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ConstraintWidget constraintWidget = ((WidgetRun) arrayList.get(size)).b;
            if (constraintWidget.i0 != 8) {
                return constraintWidget;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((WidgetRun) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
