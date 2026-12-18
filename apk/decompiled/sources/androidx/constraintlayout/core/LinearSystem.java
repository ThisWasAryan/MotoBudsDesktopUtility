package androidx.constraintlayout.core;

import androidx.constraintlayout.core.PriorityGoalRow.GoalVariableAccessor;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LinearSystem {
    public static boolean p = false;
    public static int q = 1000;
    public final PriorityGoalRow c;
    public ArrayRow[] f;
    public final Cache l;
    public ArrayRow o;
    public boolean a = false;
    public int b = 0;
    public int d = 32;
    public int e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public SolverVariable[] m = new SolverVariable[q];
    public int n = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Row {
        SolverVariable a(boolean[] zArr);

        SolverVariable getKey();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ValuesRow extends ArrayRow {
    }

    public LinearSystem() {
        this.f = null;
        this.f = new ArrayRow[32];
        s();
        Cache cache = new Cache();
        new Pools.SimplePool();
        cache.a = new Pools.SimplePool();
        cache.b = new Pools.SimplePool();
        cache.c = new SolverVariable[32];
        this.l = cache;
        PriorityGoalRow priorityGoalRow = new PriorityGoalRow(cache);
        priorityGoalRow.f = new SolverVariable[128];
        priorityGoalRow.g = new SolverVariable[128];
        priorityGoalRow.h = 0;
        priorityGoalRow.i = priorityGoalRow.new GoalVariableAccessor();
        this.c = priorityGoalRow;
        this.o = new ArrayRow(cache);
    }

    public static int n(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).i;
        if (solverVariable != null) {
            return (int) (solverVariable.j + 0.5f);
        }
        return 0;
    }

    public final SolverVariable a(SolverVariable.Type type) {
        Pools.SimplePool simplePool = this.l.b;
        int i = simplePool.b;
        Object obj = null;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = simplePool.a;
            Object obj2 = objArr[i2];
            objArr[i2] = null;
            simplePool.b = i2;
            obj = obj2;
        }
        SolverVariable solverVariable = (SolverVariable) obj;
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type);
            solverVariable.n = type;
        } else {
            solverVariable.c();
            solverVariable.n = type;
        }
        int i3 = this.n;
        int i4 = q;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            q = i5;
            this.m = (SolverVariable[]) Arrays.copyOf(this.m, i5);
        }
        SolverVariable[] solverVariableArr = this.m;
        int i6 = this.n;
        this.n = i6 + 1;
        solverVariableArr[i6] = solverVariable;
        return solverVariable;
    }

    public final void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow arrayRowL = l();
        if (solverVariable2 == solverVariable3) {
            arrayRowL.d.d(solverVariable, 1.0f);
            arrayRowL.d.d(solverVariable4, 1.0f);
            arrayRowL.d.d(solverVariable2, -2.0f);
        } else {
            ArrayRow.ArrayRowVariables arrayRowVariables = arrayRowL.d;
            if (f == 0.5f) {
                arrayRowVariables.d(solverVariable, 1.0f);
                arrayRowL.d.d(solverVariable2, -1.0f);
                arrayRowL.d.d(solverVariable3, -1.0f);
                arrayRowL.d.d(solverVariable4, 1.0f);
                if (i > 0 || i2 > 0) {
                    arrayRowL.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                arrayRowVariables.d(solverVariable, -1.0f);
                arrayRowL.d.d(solverVariable2, 1.0f);
                arrayRowL.b = i;
            } else if (f >= 1.0f) {
                arrayRowVariables.d(solverVariable4, -1.0f);
                arrayRowL.d.d(solverVariable3, 1.0f);
                arrayRowL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                arrayRowVariables.d(solverVariable, f2 * 1.0f);
                arrayRowL.d.d(solverVariable2, f2 * (-1.0f));
                arrayRowL.d.d(solverVariable3, (-1.0f) * f);
                arrayRowL.d.d(solverVariable4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    arrayRowL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            arrayRowL.b(this, i3);
        }
        c(arrayRowL);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0197  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    public final void c(ArrayRow arrayRow) {
        boolean z;
        SolverVariable.Type type;
        boolean z2;
        SolverVariable solverVariableF;
        boolean z3 = true;
        if (this.j + 1 >= this.k || this.i + 1 >= this.e) {
            o();
        }
        if (arrayRow.e) {
            z = false;
        } else {
            ArrayList arrayList = arrayRow.c;
            if (this.f.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int iA = arrayRow.d.a();
                    for (int i = 0; i < iA; i++) {
                        SolverVariable solverVariableE = arrayRow.d.e(i);
                        if (solverVariableE.h != -1 || solverVariableE.k) {
                            arrayList.add(solverVariableE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            SolverVariable solverVariable = (SolverVariable) arrayList.get(i2);
                            if (solverVariable.k) {
                                arrayRow.h(this, solverVariable, true);
                            } else {
                                arrayRow.i(this, this.f[solverVariable.h], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
                if (arrayRow.a != null && arrayRow.d.a() == 0) {
                    arrayRow.e = true;
                    this.a = true;
                }
            }
            if (arrayRow.e()) {
                return;
            }
            float f = arrayRow.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                arrayRow.b = f * (-1.0f);
                arrayRow.d.g();
            }
            int iA2 = arrayRow.d.a();
            float f3 = 0.0f;
            float f4 = 0.0f;
            SolverVariable solverVariable2 = null;
            SolverVariable solverVariable3 = null;
            int i3 = 0;
            boolean z5 = false;
            boolean z6 = false;
            while (true) {
                type = SolverVariable.Type.f;
                if (i3 >= iA2) {
                    break;
                }
                float fH = arrayRow.d.h(i3);
                float f5 = f2;
                SolverVariable solverVariableE2 = arrayRow.d.e(i3);
                if (solverVariableE2.n == type) {
                    if (solverVariable2 == null) {
                        if (solverVariableE2.q <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        f3 = fH;
                        solverVariable2 = solverVariableE2;
                    } else {
                        if (f3 > fH) {
                            if (solverVariableE2.q > 1) {
                                z5 = false;
                            }
                            f3 = fH;
                            solverVariable2 = solverVariableE2;
                        } else if (z5 || solverVariableE2.q > 1) {
                        }
                        z5 = true;
                        f3 = fH;
                        solverVariable2 = solverVariableE2;
                    }
                } else if (solverVariable2 == null && fH < f5) {
                    if (solverVariable3 == null) {
                        if (solverVariableE2.q <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        f4 = fH;
                        solverVariable3 = solverVariableE2;
                    } else {
                        if (f4 > fH) {
                            if (solverVariableE2.q > 1) {
                                z6 = false;
                            }
                            f4 = fH;
                            solverVariable3 = solverVariableE2;
                        } else if (z6 || solverVariableE2.q > 1) {
                        }
                        z6 = true;
                        f4 = fH;
                        solverVariable3 = solverVariableE2;
                    }
                }
                i3++;
                f2 = f5;
            }
            float f6 = f2;
            if (solverVariable2 == null) {
                solverVariable2 = solverVariable3;
            }
            if (solverVariable2 == null) {
                z2 = true;
            } else {
                arrayRow.g(solverVariable2);
                z2 = false;
            }
            if (arrayRow.d.a() == 0) {
                arrayRow.e = true;
            }
            if (z2) {
                if (this.i + 1 >= this.e) {
                    o();
                }
                SolverVariable solverVariableA = a(SolverVariable.Type.g);
                int i4 = this.b + 1;
                this.b = i4;
                this.i++;
                solverVariableA.g = i4;
                Cache cache = this.l;
                cache.c[i4] = solverVariableA;
                arrayRow.a = solverVariableA;
                int i5 = this.j;
                h(arrayRow);
                if (this.j == i5 + 1) {
                    ArrayRow arrayRow2 = this.o;
                    arrayRow2.a = null;
                    arrayRow2.d.clear();
                    for (int i6 = 0; i6 < arrayRow.d.a(); i6++) {
                        arrayRow2.d.f(arrayRow.d.e(i6), arrayRow.d.h(i6), true);
                    }
                    r(this.o);
                    if (solverVariableA.h == -1) {
                        if (arrayRow.a == solverVariableA && (solverVariableF = arrayRow.f(null, solverVariableA)) != null) {
                            arrayRow.g(solverVariableF);
                        }
                        if (!arrayRow.e) {
                            arrayRow.a.e(this, arrayRow);
                        }
                        cache.a.a(arrayRow);
                        this.j--;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            SolverVariable solverVariable4 = arrayRow.a;
            if (solverVariable4 == null) {
                return;
            }
            if (solverVariable4.n != type && arrayRow.b < f6) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        h(arrayRow);
    }

    public final void d(SolverVariable solverVariable, int i) {
        int i2 = solverVariable.h;
        if (i2 == -1) {
            solverVariable.d(this, i);
            for (int i3 = 0; i3 < this.b + 1; i3++) {
                SolverVariable solverVariable2 = this.l.c[i3];
            }
            return;
        }
        if (i2 == -1) {
            ArrayRow arrayRowL = l();
            arrayRowL.a = solverVariable;
            float f = i;
            solverVariable.j = f;
            arrayRowL.b = f;
            arrayRowL.e = true;
            c(arrayRowL);
            return;
        }
        ArrayRow arrayRow = this.f[i2];
        if (arrayRow.e) {
            arrayRow.b = i;
            return;
        }
        if (arrayRow.d.a() == 0) {
            arrayRow.e = true;
            arrayRow.b = i;
            return;
        }
        ArrayRow arrayRowL2 = l();
        if (i < 0) {
            arrayRowL2.b = i * (-1);
            arrayRowL2.d.d(solverVariable, 1.0f);
        } else {
            arrayRowL2.b = i;
            arrayRowL2.d.d(solverVariable, -1.0f);
        }
        c(arrayRowL2);
    }

    public final void e(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (i2 == 8 && solverVariable2.k && solverVariable.h == -1) {
            solverVariable.d(this, solverVariable2.j + i);
            return;
        }
        ArrayRow arrayRowL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            arrayRowL.b = i;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRowL.d;
        if (z) {
            arrayRowVariables.d(solverVariable, 1.0f);
            arrayRowL.d.d(solverVariable2, -1.0f);
        } else {
            arrayRowVariables.d(solverVariable, -1.0f);
            arrayRowL.d.d(solverVariable2, 1.0f);
        }
        if (i2 != 8) {
            arrayRowL.b(this, i2);
        }
        c(arrayRowL);
    }

    public final void f(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.i = 0;
        arrayRowL.c(solverVariable, solverVariable2, solverVariableM, i);
        if (i2 != 8) {
            arrayRowL.d.d(j(i2), (int) (arrayRowL.d.j(solverVariableM) * (-1.0f)));
        }
        c(arrayRowL);
    }

    public final void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.i = 0;
        arrayRowL.d(solverVariable, solverVariable2, solverVariableM, i);
        if (i2 != 8) {
            arrayRowL.d.d(j(i2), (int) (arrayRowL.d.j(solverVariableM) * (-1.0f)));
        }
        c(arrayRowL);
    }

    public final void h(ArrayRow arrayRow) {
        int i;
        if (arrayRow.e) {
            arrayRow.a.d(this, arrayRow.b);
        } else {
            ArrayRow[] arrayRowArr = this.f;
            int i2 = this.j;
            arrayRowArr[i2] = arrayRow;
            SolverVariable solverVariable = arrayRow.a;
            solverVariable.h = i2;
            this.j = i2 + 1;
            solverVariable.e(this, arrayRow);
        }
        if (this.a) {
            int i3 = 0;
            while (i3 < this.j) {
                if (this.f[i3] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.f[i3];
                if (arrayRow2 != null && arrayRow2.e) {
                    arrayRow2.a.d(this, arrayRow2.b);
                    this.l.a.a(arrayRow2);
                    this.f[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.j;
                        if (i4 >= i) {
                            break;
                        }
                        ArrayRow[] arrayRowArr2 = this.f;
                        int i6 = i4 - 1;
                        ArrayRow arrayRow3 = arrayRowArr2[i4];
                        arrayRowArr2[i6] = arrayRow3;
                        SolverVariable solverVariable2 = arrayRow3.a;
                        if (solverVariable2.h == i4) {
                            solverVariable2.h = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f[i5] = null;
                    }
                    this.j = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.j; i++) {
            ArrayRow arrayRow = this.f[i];
            arrayRow.a.j = arrayRow.b;
        }
    }

    public final SolverVariable j(int i) {
        if (this.i + 1 >= this.e) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.h);
        float[] fArr = solverVariableA.m;
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        solverVariableA.g = i2;
        solverVariableA.i = i;
        this.l.c[i2] = solverVariableA;
        PriorityGoalRow priorityGoalRow = this.c;
        priorityGoalRow.i.a = solverVariableA;
        Arrays.fill(fArr, 0.0f);
        fArr[solverVariableA.i] = 1.0f;
        priorityGoalRow.j(solverVariableA);
        return solverVariableA;
    }

    public final SolverVariable k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            o();
        }
        if (!(obj instanceof ConstraintAnchor)) {
            return null;
        }
        ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
        SolverVariable solverVariable = constraintAnchor.i;
        if (solverVariable == null) {
            constraintAnchor.k();
            solverVariable = constraintAnchor.i;
        }
        int i = solverVariable.g;
        Cache cache = this.l;
        if (i != -1 && i <= this.b && cache.c[i] != null) {
            return solverVariable;
        }
        if (i != -1) {
            solverVariable.c();
        }
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        solverVariable.g = i2;
        solverVariable.n = SolverVariable.Type.f;
        cache.c[i2] = solverVariable;
        return solverVariable;
    }

    public final ArrayRow l() {
        Object obj;
        Cache cache = this.l;
        Pools.SimplePool simplePool = cache.a;
        int i = simplePool.b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = simplePool.a;
            obj = objArr[i2];
            objArr[i2] = null;
            simplePool.b = i2;
        } else {
            obj = null;
        }
        ArrayRow arrayRow = (ArrayRow) obj;
        if (arrayRow == null) {
            return new ArrayRow(cache);
        }
        arrayRow.a = null;
        arrayRow.d.clear();
        arrayRow.b = 0.0f;
        arrayRow.e = false;
        return arrayRow;
    }

    public final SolverVariable m() {
        if (this.i + 1 >= this.e) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.g);
        int i = this.b + 1;
        this.b = i;
        this.i++;
        solverVariableA.g = i;
        this.l.c[i] = solverVariableA;
        return solverVariableA;
    }

    public final void o() {
        int i = this.d * 2;
        this.d = i;
        this.f = (ArrayRow[]) Arrays.copyOf(this.f, i);
        Cache cache = this.l;
        cache.c = (SolverVariable[]) Arrays.copyOf(cache.c, this.d);
        int i2 = this.d;
        this.h = new boolean[i2];
        this.e = i2;
        this.k = i2;
    }

    public final void p() {
        PriorityGoalRow priorityGoalRow = this.c;
        if (priorityGoalRow.e()) {
            i();
            return;
        }
        if (!this.g) {
            q(priorityGoalRow);
            return;
        }
        for (int i = 0; i < this.j; i++) {
            if (!this.f[i].e) {
                q(priorityGoalRow);
                return;
            }
        }
        i();
    }

    public final void q(PriorityGoalRow priorityGoalRow) {
        for (int i = 0; i < this.j; i++) {
            ArrayRow arrayRow = this.f[i];
            SolverVariable.Type type = arrayRow.a.n;
            SolverVariable.Type type2 = SolverVariable.Type.f;
            if (type != type2) {
                float f = 0.0f;
                if (arrayRow.b < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i3 = 0;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        while (i3 < this.j) {
                            ArrayRow arrayRow2 = this.f[i3];
                            if (arrayRow2.a.n != type2 && !arrayRow2.e && arrayRow2.b < f) {
                                int iA = arrayRow2.d.a();
                                int i7 = 0;
                                while (i7 < iA) {
                                    SolverVariable solverVariableE = arrayRow2.d.e(i7);
                                    float f3 = f;
                                    float fJ = arrayRow2.d.j(solverVariableE);
                                    if (fJ > f3) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f4 = solverVariableE.l[i8] / fJ;
                                            if ((f4 < f2 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i5 = solverVariableE.g;
                                                i4 = i3;
                                                f2 = f4;
                                            }
                                        }
                                    }
                                    i7++;
                                    f = f3;
                                }
                            }
                            i3++;
                            f = f;
                        }
                        float f5 = f;
                        if (i4 != -1) {
                            ArrayRow arrayRow3 = this.f[i4];
                            arrayRow3.a.h = -1;
                            arrayRow3.g(this.l.c[i5]);
                            SolverVariable solverVariable = arrayRow3.a;
                            solverVariable.h = i4;
                            solverVariable.e(this, arrayRow3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.i / 2) {
                            z = true;
                        }
                        f = f5;
                    }
                    break;
                }
            }
        }
        r(priorityGoalRow);
        i();
    }

    public final void r(Row row) {
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.i * 2) {
                return;
            }
            if (row.getKey() != null) {
                this.h[row.getKey().g] = true;
            }
            SolverVariable solverVariableA = row.a(this.h);
            if (solverVariableA != null) {
                boolean[] zArr = this.h;
                int i3 = solverVariableA.g;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (solverVariableA != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    ArrayRow arrayRow = this.f[i5];
                    if (arrayRow.a.n != SolverVariable.Type.f && !arrayRow.e && arrayRow.d.b(solverVariableA)) {
                        float fJ = arrayRow.d.j(solverVariableA);
                        if (fJ < 0.0f) {
                            float f2 = (-arrayRow.b) / fJ;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    ArrayRow arrayRow2 = this.f[i4];
                    arrayRow2.a.h = -1;
                    arrayRow2.g(solverVariableA);
                    SolverVariable solverVariable = arrayRow2.a;
                    solverVariable.h = i4;
                    solverVariable.e(this, arrayRow2);
                }
            } else {
                z = true;
            }
        }
    }

    public final void s() {
        for (int i = 0; i < this.j; i++) {
            ArrayRow arrayRow = this.f[i];
            if (arrayRow != null) {
                this.l.a.a(arrayRow);
            }
            this.f[i] = null;
        }
    }

    public final void t() {
        Cache cache;
        int i = 0;
        while (true) {
            cache = this.l;
            SolverVariable[] solverVariableArr = cache.c;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.c();
            }
            i++;
        }
        Pools.SimplePool simplePool = cache.b;
        SolverVariable[] solverVariableArr2 = this.m;
        int length = this.n;
        simplePool.getClass();
        if (length > solverVariableArr2.length) {
            length = solverVariableArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            SolverVariable solverVariable2 = solverVariableArr2[i2];
            int i3 = simplePool.b;
            Object[] objArr = simplePool.a;
            if (i3 < objArr.length) {
                objArr[i3] = solverVariable2;
                simplePool.b = i3 + 1;
            }
        }
        this.n = 0;
        Arrays.fill(cache.c, (Object) null);
        this.b = 0;
        PriorityGoalRow priorityGoalRow = this.c;
        priorityGoalRow.h = 0;
        priorityGoalRow.b = 0.0f;
        this.i = 1;
        for (int i4 = 0; i4 < this.j; i4++) {
            ArrayRow arrayRow = this.f[i4];
        }
        s();
        this.j = 0;
        this.o = new ArrayRow(cache);
    }
}
