package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import defpackage.e3;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DependencyGraph {
    public ConstraintWidgetContainer a;
    public boolean b;
    public boolean c;
    public ConstraintWidgetContainer d;
    public ArrayList e;
    public BasicMeasure.Measurer f;
    public BasicMeasure.Measure g;
    public ArrayList h;

    public final void a(DependencyNode dependencyNode, int i, ArrayList arrayList, RunGroup runGroup) {
        WidgetRun widgetRun = dependencyNode.d;
        RunGroup runGroup2 = widgetRun.c;
        DependencyNode dependencyNode2 = widgetRun.i;
        DependencyNode dependencyNode3 = widgetRun.h;
        if (runGroup2 == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.a;
            if (widgetRun == constraintWidgetContainer.d || widgetRun == constraintWidgetContainer.e) {
                return;
            }
            if (runGroup == null) {
                runGroup = new RunGroup();
                runGroup.a = null;
                runGroup.b = new ArrayList();
                runGroup.a = widgetRun;
                arrayList.add(runGroup);
            }
            widgetRun.c = runGroup;
            runGroup.b.add(widgetRun);
            ArrayList arrayList2 = dependencyNode3.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                Dependency dependency = (Dependency) obj;
                if (dependency instanceof DependencyNode) {
                    a((DependencyNode) dependency, i, arrayList, runGroup);
                }
            }
            ArrayList arrayList3 = dependencyNode2.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                Dependency dependency2 = (Dependency) obj2;
                if (dependency2 instanceof DependencyNode) {
                    a((DependencyNode) dependency2, i, arrayList, runGroup);
                }
            }
            if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                ArrayList arrayList4 = ((VerticalWidgetRun) widgetRun).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    Dependency dependency3 = (Dependency) obj3;
                    if (dependency3 instanceof DependencyNode) {
                        a((DependencyNode) dependency3, i, arrayList, runGroup);
                    }
                }
            }
            ArrayList arrayList5 = dependencyNode3.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                a((DependencyNode) obj4, i, arrayList, runGroup);
            }
            ArrayList arrayList6 = dependencyNode2.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                a((DependencyNode) obj5, i, arrayList, runGroup);
            }
            if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                ArrayList arrayList7 = ((VerticalWidgetRun) widgetRun).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    a((DependencyNode) obj6, i, arrayList, runGroup);
                }
            }
        }
    }

    public final void b(ConstraintWidgetContainer constraintWidgetContainer) {
        int i;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        int i2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ArrayList arrayList = constraintWidgetContainer.r0;
        int size = arrayList.size();
        char c = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.U;
            ConstraintAnchor[] constraintAnchorArr = constraintWidget.R;
            ConstraintAnchor constraintAnchor = constraintWidget.M;
            ConstraintAnchor constraintAnchor2 = constraintWidget.K;
            ConstraintAnchor constraintAnchor3 = constraintWidget.L;
            ConstraintAnchor constraintAnchor4 = constraintWidget.J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[c];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[1];
            if (constraintWidget.i0 == 8) {
                constraintWidget.a = true;
            } else {
                float f = constraintWidget.w;
                char c2 = c;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.h;
                if (f < 1.0f && dimensionBehaviour6 == dimensionBehaviour8) {
                    constraintWidget.r = 2;
                }
                float f2 = constraintWidget.z;
                if (f2 < 1.0f && dimensionBehaviour7 == dimensionBehaviour8) {
                    constraintWidget.s = 2;
                }
                float f3 = constraintWidget.Y;
                ArrayList arrayList2 = arrayList;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.g;
                int i4 = size;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.f;
                if (f3 <= 0.0f) {
                    i = i3;
                } else {
                    if (dimensionBehaviour6 == dimensionBehaviour8 && (dimensionBehaviour7 == dimensionBehaviour9 || dimensionBehaviour7 == dimensionBehaviour10)) {
                        constraintWidget.r = 3;
                    } else if (dimensionBehaviour7 == dimensionBehaviour8 && (dimensionBehaviour6 == dimensionBehaviour9 || dimensionBehaviour6 == dimensionBehaviour10)) {
                        constraintWidget.s = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour8 && dimensionBehaviour7 == dimensionBehaviour8) {
                        i = i3;
                        if (constraintWidget.r == 0) {
                            constraintWidget.r = 3;
                        }
                        if (constraintWidget.s == 0) {
                            constraintWidget.s = 3;
                        }
                    }
                    i = i3;
                }
                if (dimensionBehaviour6 == dimensionBehaviour8 && constraintWidget.r == 1 && (constraintAnchor4.f == null || constraintAnchor3.f == null)) {
                    dimensionBehaviour6 = dimensionBehaviour9;
                }
                if (dimensionBehaviour7 == dimensionBehaviour8 && constraintWidget.s == 1 && (constraintAnchor2.f == null || constraintAnchor.f == null)) {
                    dimensionBehaviour7 = dimensionBehaviour9;
                }
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.d;
                horizontalWidgetRun.d = dimensionBehaviour6;
                int i5 = constraintWidget.r;
                horizontalWidgetRun.a = i5;
                VerticalWidgetRun verticalWidgetRun = constraintWidget.e;
                verticalWidgetRun.d = dimensionBehaviour7;
                int i6 = constraintWidget.s;
                verticalWidgetRun.a = i6;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.i;
                if ((dimensionBehaviour6 == dimensionBehaviour11 || dimensionBehaviour6 == dimensionBehaviour10 || dimensionBehaviour6 == dimensionBehaviour9) && (dimensionBehaviour7 == dimensionBehaviour11 || dimensionBehaviour7 == dimensionBehaviour10 || dimensionBehaviour7 == dimensionBehaviour9)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviour6;
                    int iR = constraintWidget.r();
                    if (dimensionBehaviour12 == dimensionBehaviour11) {
                        iR = (constraintWidgetContainer.r() - constraintAnchor4.g) - constraintAnchor3.g;
                        dimensionBehaviour12 = dimensionBehaviour10;
                    }
                    int iL = constraintWidget.l();
                    if (dimensionBehaviour7 == dimensionBehaviour11) {
                        iL = (constraintWidgetContainer.l() - constraintAnchor2.g) - constraintAnchor.g;
                        dimensionBehaviour = dimensionBehaviour10;
                    } else {
                        dimensionBehaviour = dimensionBehaviour7;
                    }
                    h(constraintWidget, dimensionBehaviour12, iR, dimensionBehaviour, iL);
                    constraintWidget.d.e.d(constraintWidget.r());
                    constraintWidget.e.e.d(constraintWidget.l());
                    constraintWidget.a = true;
                } else {
                    if (dimensionBehaviour6 != dimensionBehaviour8 || (dimensionBehaviour7 != dimensionBehaviour9 && dimensionBehaviour7 != dimensionBehaviour10)) {
                        dimensionBehaviour2 = dimensionBehaviour9;
                        dimensionBehaviour3 = dimensionBehaviour7;
                    } else if (i5 == 3) {
                        if (dimensionBehaviour7 == dimensionBehaviour9) {
                            h(constraintWidget, dimensionBehaviour9, 0, dimensionBehaviour9, 0);
                        }
                        int iL2 = constraintWidget.l();
                        h(constraintWidget, dimensionBehaviour10, (int) ((iL2 * constraintWidget.Y) + 0.5f), dimensionBehaviour10, iL2);
                        constraintWidget.d.e.d(constraintWidget.r());
                        constraintWidget.e.e.d(constraintWidget.l());
                        constraintWidget.a = true;
                    } else {
                        dimensionBehaviour2 = dimensionBehaviour9;
                        if (i5 == 1) {
                            h(constraintWidget, dimensionBehaviour2, 0, dimensionBehaviour7, 0);
                            constraintWidget.d.e.m = constraintWidget.r();
                        } else {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dimensionBehaviour7;
                            if (i5 == 2) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = constraintWidgetContainer.U[c2];
                                if (dimensionBehaviour14 == dimensionBehaviour10 || dimensionBehaviour14 == dimensionBehaviour11) {
                                    h(constraintWidget, dimensionBehaviour10, (int) ((f * constraintWidgetContainer.r()) + 0.5f), dimensionBehaviour13, constraintWidget.l());
                                    constraintWidget.d.e.d(constraintWidget.r());
                                    constraintWidget.e.e.d(constraintWidget.l());
                                    constraintWidget.a = true;
                                } else {
                                    dimensionBehaviour10 = dimensionBehaviour10;
                                    dimensionBehaviour3 = dimensionBehaviour13;
                                }
                            } else {
                                dimensionBehaviour10 = dimensionBehaviour10;
                                dimensionBehaviour3 = dimensionBehaviour13;
                                if (constraintAnchorArr[c2].f == null || constraintAnchorArr[1].f == null) {
                                    h(constraintWidget, dimensionBehaviour2, 0, dimensionBehaviour3, 0);
                                    constraintWidget.d.e.d(constraintWidget.r());
                                    constraintWidget.e.e.d(constraintWidget.l());
                                    constraintWidget.a = true;
                                }
                            }
                        }
                    }
                    if (dimensionBehaviour3 != dimensionBehaviour8 || (dimensionBehaviour6 != dimensionBehaviour2 && dimensionBehaviour6 != dimensionBehaviour10)) {
                        dimensionBehaviour4 = dimensionBehaviour2;
                        i2 = 1;
                        dimensionBehaviour10 = dimensionBehaviour10;
                        dimensionBehaviour5 = dimensionBehaviour6;
                    } else if (i6 == 3) {
                        if (dimensionBehaviour6 == dimensionBehaviour2) {
                            h(constraintWidget, dimensionBehaviour2, 0, dimensionBehaviour2, 0);
                        }
                        int iR2 = constraintWidget.r();
                        float f4 = constraintWidget.Y;
                        if (constraintWidget.Z == -1) {
                            f4 = 1.0f / f4;
                        }
                        h(constraintWidget, dimensionBehaviour10, iR2, dimensionBehaviour10, (int) ((iR2 * f4) + 0.5f));
                        constraintWidget.d.e.d(constraintWidget.r());
                        constraintWidget.e.e.d(constraintWidget.l());
                        constraintWidget.a = true;
                    } else if (i6 == 1) {
                        h(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour2, 0);
                        constraintWidget.e.e.m = constraintWidget.l();
                    } else {
                        dimensionBehaviour4 = dimensionBehaviour2;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = dimensionBehaviour6;
                        if (i6 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = constraintWidgetContainer.U[1];
                            if (dimensionBehaviour16 == dimensionBehaviour10 || dimensionBehaviour16 == dimensionBehaviour11) {
                                h(constraintWidget, dimensionBehaviour15, constraintWidget.r(), dimensionBehaviour10, (int) ((f2 * constraintWidgetContainer.l()) + 0.5f));
                                constraintWidget.d.e.d(constraintWidget.r());
                                constraintWidget.e.e.d(constraintWidget.l());
                                constraintWidget.a = true;
                            } else {
                                dimensionBehaviour5 = dimensionBehaviour15;
                                i2 = 1;
                            }
                        } else {
                            dimensionBehaviour5 = dimensionBehaviour15;
                            if (constraintAnchorArr[2].f == null || constraintAnchorArr[3].f == null) {
                                h(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour3, 0);
                                constraintWidget.d.e.d(constraintWidget.r());
                                constraintWidget.e.e.d(constraintWidget.l());
                                constraintWidget.a = true;
                            } else {
                                i2 = 1;
                            }
                        }
                    }
                    if (dimensionBehaviour5 == dimensionBehaviour8 && dimensionBehaviour3 == dimensionBehaviour8) {
                        if (i5 == i2 || i6 == i2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = dimensionBehaviour4;
                            h(constraintWidget, dimensionBehaviour17, 0, dimensionBehaviour17, 0);
                            constraintWidget.d.e.m = constraintWidget.r();
                            constraintWidget.e.e.m = constraintWidget.l();
                        } else if (i6 == 2 && i5 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidgetContainer.U;
                            if (dimensionBehaviourArr2[c2] == dimensionBehaviour10 && dimensionBehaviourArr2[i2] == dimensionBehaviour10) {
                                h(constraintWidget, dimensionBehaviour10, (int) ((f * constraintWidgetContainer.r()) + 0.5f), dimensionBehaviour10, (int) ((f2 * constraintWidgetContainer.l()) + 0.5f));
                                constraintWidget.d.e.d(constraintWidget.r());
                                constraintWidget.e.e.d(constraintWidget.l());
                                constraintWidget.a = true;
                            }
                        }
                    }
                }
                c = c2;
                arrayList = arrayList2;
                size = i4;
                i3 = i;
            }
        }
    }

    public final void c() {
        ConstraintWidgetContainer constraintWidgetContainer = this.a;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        ConstraintWidgetContainer constraintWidgetContainer2 = this.d;
        constraintWidgetContainer2.d.f();
        constraintWidgetContainer2.e.f();
        arrayList2.add(constraintWidgetContainer2.d);
        arrayList2.add(constraintWidgetContainer2.e);
        ArrayList arrayList3 = constraintWidgetContainer2.r0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            if (constraintWidget instanceof Guideline) {
                GuidelineReference guidelineReference = new GuidelineReference(constraintWidget);
                constraintWidget.d.f();
                constraintWidget.e.f();
                guidelineReference.f = ((Guideline) constraintWidget).v0;
                arrayList2.add(guidelineReference);
            } else {
                if (constraintWidget.y()) {
                    if (constraintWidget.b == null) {
                        constraintWidget.b = new ChainRun(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.b);
                } else {
                    arrayList2.add(constraintWidget.d);
                }
                if (constraintWidget.z()) {
                    if (constraintWidget.c == null) {
                        constraintWidget.c = new ChainRun(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.c);
                } else {
                    arrayList2.add(constraintWidget.e);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList2.add(new HelperReferences(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((WidgetRun) obj2).f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.b != constraintWidgetContainer2) {
                widgetRun.d();
            }
        }
        arrayList.clear();
        g(constraintWidgetContainer.d, 0, arrayList);
        g(constraintWidgetContainer.e, 1, arrayList);
        this.b = false;
    }

    public final int d(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        ArrayList arrayList;
        int i2;
        long j;
        float f;
        long j2;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j3 = 0;
        int i3 = 0;
        long jMax = 0;
        while (i3 < size) {
            WidgetRun widgetRun = ((RunGroup) arrayList2.get(i3)).a;
            if (!(widgetRun instanceof ChainRun) ? !(i != 0 ? (widgetRun instanceof VerticalWidgetRun) : (widgetRun instanceof HorizontalWidgetRun)) : ((ChainRun) widgetRun).f != i) {
                DependencyNode dependencyNode = (i == 0 ? constraintWidgetContainer.d : constraintWidgetContainer.e).h;
                DependencyNode dependencyNode2 = (i == 0 ? constraintWidgetContainer.d : constraintWidgetContainer.e).i;
                DependencyNode dependencyNode3 = widgetRun.h;
                DependencyNode dependencyNode4 = widgetRun.i;
                boolean zContains = dependencyNode3.l.contains(dependencyNode);
                boolean zContains2 = dependencyNode4.l.contains(dependencyNode2);
                long j4 = widgetRun.j();
                if (zContains && zContains2) {
                    long jB = RunGroup.b(dependencyNode3, j3);
                    arrayList = arrayList2;
                    long jA = RunGroup.a(dependencyNode4, j3);
                    long j5 = jB - j4;
                    int i4 = dependencyNode4.f;
                    i2 = i3;
                    if (j5 >= (-i4)) {
                        j5 += (long) i4;
                    }
                    long j6 = dependencyNode3.f;
                    long j7 = ((-jA) - j4) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    ConstraintWidget constraintWidget = widgetRun.b;
                    if (i == 0) {
                        f = constraintWidget.f0;
                    } else if (i == 1) {
                        f = constraintWidget.g0;
                    } else {
                        constraintWidget.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j5 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) dependencyNode3.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) e3.a(1.0f, f, f2, 0.5f)))) - ((long) dependencyNode4.f);
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    if (zContains) {
                        j = Math.max(RunGroup.b(dependencyNode3, dependencyNode3.f), ((long) dependencyNode3.f) + j4);
                    } else if (zContains2) {
                        j = Math.max(-RunGroup.a(dependencyNode4, dependencyNode4.f), ((long) (-dependencyNode4.f)) + j4);
                    } else {
                        j = (widgetRun.j() + ((long) dependencyNode3.f)) - ((long) dependencyNode4.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j = j3;
                i2 = i3;
            }
            jMax = Math.max(jMax, j);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            j3 = 0;
        }
        return (int) jMax;
    }

    public final boolean e(boolean z) {
        boolean z2;
        ArrayList arrayList = this.e;
        ConstraintWidgetContainer constraintWidgetContainer = this.a;
        boolean z3 = false;
        if (this.b || this.c) {
            ArrayList arrayList2 = constraintWidgetContainer.r0;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.i();
                constraintWidget.a = false;
                constraintWidget.d.n();
                constraintWidget.e.m();
            }
            constraintWidgetContainer.i();
            constraintWidgetContainer.a = false;
            constraintWidgetContainer.d.n();
            constraintWidgetContainer.e.m();
            this.c = false;
        }
        b(this.d);
        constraintWidgetContainer.a0 = 0;
        constraintWidgetContainer.b0 = 0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourK = constraintWidgetContainer.k(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourK2 = constraintWidgetContainer.k(1);
        if (this.b) {
            c();
        }
        int iS = constraintWidgetContainer.s();
        int iT = constraintWidgetContainer.t();
        constraintWidgetContainer.d.h.d(iS);
        constraintWidgetContainer.e.h.d(iT);
        i();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.f;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.g;
        if (dimensionBehaviourK == dimensionBehaviour2 || dimensionBehaviourK2 == dimensionBehaviour2) {
            if (z) {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (!((WidgetRun) obj2).k()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && dimensionBehaviourK == dimensionBehaviour2) {
                constraintWidgetContainer.N(dimensionBehaviour);
                constraintWidgetContainer.P(d(constraintWidgetContainer, 0));
                constraintWidgetContainer.d.e.d(constraintWidgetContainer.r());
            }
            if (z && dimensionBehaviourK2 == dimensionBehaviour2) {
                constraintWidgetContainer.O(dimensionBehaviour);
                constraintWidgetContainer.M(d(constraintWidgetContainer, 1));
                constraintWidgetContainer.e.e.d(constraintWidgetContainer.l());
            }
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidgetContainer.U[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.i;
        if (dimensionBehaviour3 == dimensionBehaviour || dimensionBehaviour3 == dimensionBehaviour4) {
            int iR = constraintWidgetContainer.r() + iS;
            constraintWidgetContainer.d.i.d(iR);
            constraintWidgetContainer.d.e.d(iR - iS);
            i();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = constraintWidgetContainer.U[1];
            if (dimensionBehaviour5 == dimensionBehaviour || dimensionBehaviour5 == dimensionBehaviour4) {
                int iL = constraintWidgetContainer.l() + iT;
                constraintWidgetContainer.e.i.d(iL);
                constraintWidgetContainer.e.e.d(iL - iT);
            }
            i();
            z2 = true;
        } else {
            z2 = false;
        }
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.b != constraintWidgetContainer || widgetRun.g) {
                widgetRun.e();
            }
        }
        int size4 = arrayList.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj4 = arrayList.get(i4);
            i4++;
            WidgetRun widgetRun2 = (WidgetRun) obj4;
            if (z2 || widgetRun2.b != constraintWidgetContainer) {
                if (!widgetRun2.h.j || ((!widgetRun2.i.j && !(widgetRun2 instanceof GuidelineReference)) || (!widgetRun2.e.j && !(widgetRun2 instanceof ChainRun) && !(widgetRun2 instanceof GuidelineReference)))) {
                    constraintWidgetContainer.N(dimensionBehaviourK);
                    constraintWidgetContainer.O(dimensionBehaviourK2);
                    return z3;
                }
            }
        }
        z3 = true;
        constraintWidgetContainer.N(dimensionBehaviourK);
        constraintWidgetContainer.O(dimensionBehaviourK2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    public final boolean f(int i, boolean z) {
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z3;
        ArrayList arrayList = this.e;
        ConstraintWidgetContainer constraintWidgetContainer = this.a;
        boolean z4 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourK = constraintWidgetContainer.k(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourK2 = constraintWidgetContainer.k(1);
        int iS = constraintWidgetContainer.s();
        int iT = constraintWidgetContainer.t();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.f;
        if (z && (dimensionBehaviourK == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.g) || dimensionBehaviourK2 == dimensionBehaviour)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z3 = z;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                WidgetRun widgetRun = (WidgetRun) obj;
                if (widgetRun.f == i && !widgetRun.k()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && dimensionBehaviourK == dimensionBehaviour) {
                    constraintWidgetContainer.N(dimensionBehaviour2);
                    constraintWidgetContainer.P(d(constraintWidgetContainer, 0));
                    constraintWidgetContainer.d.e.d(constraintWidgetContainer.r());
                }
            } else if (z3 && dimensionBehaviourK2 == dimensionBehaviour) {
                constraintWidgetContainer.O(dimensionBehaviour2);
                constraintWidgetContainer.M(d(constraintWidgetContainer, 1));
                constraintWidgetContainer.e.e.d(constraintWidgetContainer.l());
            }
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidgetContainer.U;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.i;
        if (i == 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviourArr[0];
            if (dimensionBehaviour4 == dimensionBehaviour2 || dimensionBehaviour4 == dimensionBehaviour3) {
                int iR = constraintWidgetContainer.r() + iS;
                constraintWidgetContainer.d.i.d(iR);
                constraintWidgetContainer.d.e.d(iR - iS);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[1];
            if (dimensionBehaviour5 == dimensionBehaviour2 || dimensionBehaviour5 == dimensionBehaviour3) {
                int iL = constraintWidgetContainer.l() + iT;
                constraintWidgetContainer.e.i.d(iL);
                constraintWidgetContainer.e.e.d(iL - iT);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        i();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            WidgetRun widgetRun2 = (WidgetRun) obj2;
            if (widgetRun2.f == i && (widgetRun2.b != constraintWidgetContainer || widgetRun2.g)) {
                widgetRun2.e();
            }
        }
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            WidgetRun widgetRun3 = (WidgetRun) obj3;
            if (widgetRun3.f == i && (z2 || widgetRun3.b != constraintWidgetContainer)) {
                if (!widgetRun3.h.j || !widgetRun3.i.j || (!(widgetRun3 instanceof ChainRun) && !widgetRun3.e.j)) {
                    constraintWidgetContainer.N(dimensionBehaviourK);
                    constraintWidgetContainer.O(dimensionBehaviourK2);
                    return z4;
                }
            }
        }
        z4 = true;
        constraintWidgetContainer.N(dimensionBehaviourK);
        constraintWidgetContainer.O(dimensionBehaviourK2);
        return z4;
    }

    public final void g(WidgetRun widgetRun, int i, ArrayList arrayList) {
        DependencyNode dependencyNode = widgetRun.h;
        DependencyNode dependencyNode2 = widgetRun.i;
        ArrayList arrayList2 = dependencyNode.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            Dependency dependency = (Dependency) obj;
            if (dependency instanceof DependencyNode) {
                a((DependencyNode) dependency, i, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                a(((WidgetRun) dependency).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = dependencyNode2.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            Dependency dependency2 = (Dependency) obj2;
            if (dependency2 instanceof DependencyNode) {
                a((DependencyNode) dependency2, i, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                a(((WidgetRun) dependency2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((VerticalWidgetRun) widgetRun).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                Dependency dependency3 = (Dependency) obj3;
                if (dependency3 instanceof DependencyNode) {
                    a((DependencyNode) dependency3, i, arrayList, null);
                }
            }
        }
    }

    public final void h(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        BasicMeasure.Measure measure = this.g;
        measure.a = dimensionBehaviour;
        measure.b = dimensionBehaviour2;
        measure.c = i;
        measure.d = i2;
        this.f.b(constraintWidget, measure);
        constraintWidget.P(measure.e);
        constraintWidget.M(measure.f);
        constraintWidget.E = measure.h;
        constraintWidget.J(measure.g);
    }

    public final void i() {
        BaselineDimensionDependency baselineDimensionDependency;
        DependencyGraph dependencyGraph = this;
        ArrayList arrayList = dependencyGraph.a.r0;
        int size = arrayList.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayList.get(i);
            if (!constraintWidget.a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.U;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[c];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i3 = constraintWidget.r;
                int i4 = constraintWidget.s;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.h;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.g;
                char c2 = (dimensionBehaviour == dimensionBehaviour4 || (dimensionBehaviour == dimensionBehaviour3 && i3 == 1)) ? (char) 1 : c;
                char c3 = (dimensionBehaviour2 == dimensionBehaviour4 || (dimensionBehaviour2 == dimensionBehaviour3 && i4 == 1)) ? (char) 1 : c;
                DimensionDependency dimensionDependency = constraintWidget.d.e;
                boolean z = dimensionDependency.j;
                DimensionDependency dimensionDependency2 = constraintWidget.e.e;
                boolean z2 = dimensionDependency2.j;
                char c4 = c2;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.f;
                if (z && z2) {
                    dependencyGraph.h(constraintWidget, dimensionBehaviour5, dimensionDependency.g, dimensionBehaviour5, dimensionDependency2.g);
                    constraintWidget.a = true;
                } else if (z && c3 != 0) {
                    h(constraintWidget, dimensionBehaviour5, dimensionDependency.g, dimensionBehaviour4, dimensionDependency2.g);
                    VerticalWidgetRun verticalWidgetRun = constraintWidget.e;
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        verticalWidgetRun.e.m = constraintWidget.l();
                    } else {
                        verticalWidgetRun.e.d(constraintWidget.l());
                        constraintWidget.a = true;
                    }
                } else if (z2 && c4 != 0) {
                    h(constraintWidget, dimensionBehaviour4, dimensionDependency.g, dimensionBehaviour5, dimensionDependency2.g);
                    HorizontalWidgetRun horizontalWidgetRun = constraintWidget.d;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        horizontalWidgetRun.e.m = constraintWidget.r();
                    } else {
                        horizontalWidgetRun.e.d(constraintWidget.r());
                        constraintWidget.a = true;
                    }
                }
                if (constraintWidget.a && (baselineDimensionDependency = constraintWidget.e.l) != null) {
                    baselineDimensionDependency.d(constraintWidget.c0);
                }
                c = 0;
                dependencyGraph = this;
            }
            i = i2;
        }
    }
}
