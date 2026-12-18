package androidx.constraintlayout.core;

import defpackage.e3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {
    public final ArrayRowVariables d;
    public SolverVariable a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ArrayRowVariables {
        int a();

        boolean b(SolverVariable solverVariable);

        float c(ArrayRow arrayRow, boolean z);

        void clear();

        void d(SolverVariable solverVariable, float f);

        SolverVariable e(int i);

        void f(SolverVariable solverVariable, float f, boolean z);

        void g();

        float h(int i);

        float i(SolverVariable solverVariable, boolean z);

        float j(SolverVariable solverVariable);

        void k(float f);
    }

    public ArrayRow(Cache cache) {
        this.d = new ArrayLinkedVariables(this, cache);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(LinearSystem linearSystem, int i) {
        SolverVariable solverVariableJ = linearSystem.j(i);
        ArrayRowVariables arrayRowVariables = this.d;
        arrayRowVariables.d(solverVariableJ, 1.0f);
        arrayRowVariables.d(linearSystem.j(i), -1.0f);
    }

    public final void c(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        ArrayRowVariables arrayRowVariables = this.d;
        if (z) {
            arrayRowVariables.d(solverVariable, 1.0f);
            arrayRowVariables.d(solverVariable2, -1.0f);
            arrayRowVariables.d(solverVariable3, -1.0f);
        } else {
            arrayRowVariables.d(solverVariable, -1.0f);
            arrayRowVariables.d(solverVariable2, 1.0f);
            arrayRowVariables.d(solverVariable3, 1.0f);
        }
    }

    public final void d(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        ArrayRowVariables arrayRowVariables = this.d;
        if (z) {
            arrayRowVariables.d(solverVariable, 1.0f);
            arrayRowVariables.d(solverVariable2, -1.0f);
            arrayRowVariables.d(solverVariable3, 1.0f);
        } else {
            arrayRowVariables.d(solverVariable, -1.0f);
            arrayRowVariables.d(solverVariable2, 1.0f);
            arrayRowVariables.d(solverVariable3, -1.0f);
        }
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.a() == 0;
    }

    public final SolverVariable f(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        ArrayRowVariables arrayRowVariables = this.d;
        int iA = arrayRowVariables.a();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < iA; i++) {
            float fH = arrayRowVariables.h(i);
            if (fH < 0.0f) {
                SolverVariable solverVariableE = arrayRowVariables.e(i);
                if ((zArr == null || !zArr[solverVariableE.g]) && solverVariableE != solverVariable && (((type = solverVariableE.n) == SolverVariable.Type.g || type == SolverVariable.Type.h) && fH < f)) {
                    f = fH;
                    solverVariable2 = solverVariableE;
                }
            }
        }
        return solverVariable2;
    }

    public final void g(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.a;
        ArrayRowVariables arrayRowVariables = this.d;
        if (solverVariable2 != null) {
            arrayRowVariables.d(solverVariable2, -1.0f);
            this.a.h = -1;
            this.a = null;
        }
        float fI = arrayRowVariables.i(solverVariable, true) * (-1.0f);
        this.a = solverVariable;
        if (fI == 1.0f) {
            return;
        }
        this.b /= fI;
        arrayRowVariables.k(fI);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public final SolverVariable getKey() {
        return this.a;
    }

    public final void h(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable.k) {
            ArrayRowVariables arrayRowVariables = this.d;
            float fJ = arrayRowVariables.j(solverVariable);
            this.b = (solverVariable.j * fJ) + this.b;
            arrayRowVariables.i(solverVariable, z);
            if (z) {
                solverVariable.b(this);
            }
            if (arrayRowVariables.a() == 0) {
                this.e = true;
                linearSystem.a = true;
            }
        }
    }

    public void i(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        ArrayRowVariables arrayRowVariables = this.d;
        float fC = arrayRowVariables.c(arrayRow, z);
        this.b = (arrayRow.b * fC) + this.b;
        if (z) {
            arrayRow.a.b(this);
        }
        if (this.a == null || arrayRowVariables.a() != 0) {
            return;
        }
        this.e = true;
        linearSystem.a = true;
    }

    public String toString() {
        boolean z;
        String strConcat = (this.a == null ? "0" : "" + this.a).concat(" = ");
        if (this.b != 0.0f) {
            StringBuilder sbO = e3.o(strConcat);
            sbO.append(this.b);
            strConcat = sbO.toString();
            z = true;
        } else {
            z = false;
        }
        ArrayRowVariables arrayRowVariables = this.d;
        int iA = arrayRowVariables.a();
        for (int i = 0; i < iA; i++) {
            SolverVariable solverVariableE = arrayRowVariables.e(i);
            if (solverVariableE != null) {
                float fH = arrayRowVariables.h(i);
                if (fH != 0.0f) {
                    String string = solverVariableE.toString();
                    if (z) {
                        if (fH > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            fH *= -1.0f;
                        }
                    } else if (fH < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        fH *= -1.0f;
                    }
                    strConcat = fH == 1.0f ? strConcat.concat(string) : strConcat + fH + " " + string;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }
}
