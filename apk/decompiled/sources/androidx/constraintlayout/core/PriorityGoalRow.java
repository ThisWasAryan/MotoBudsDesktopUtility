package androidx.constraintlayout.core;

import defpackage.e3;
import defpackage.l;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {
    public SolverVariable[] f;
    public SolverVariable[] g;
    public int h;
    public GoalVariableAccessor i;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.PriorityGoalRow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Comparator<SolverVariable> {
        @Override // java.util.Comparator
        public final int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.g - solverVariable2.g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class GoalVariableAccessor {
        public SolverVariable a;

        public GoalVariableAccessor() {
        }

        public final String toString() {
            String string = "[ ";
            if (this.a != null) {
                for (int i = 0; i < 9; i++) {
                    StringBuilder sbO = e3.o(string);
                    sbO.append(this.a.m[i]);
                    sbO.append(" ");
                    string = sbO.toString();
                }
            }
            StringBuilder sbR = l.r(string, "] ");
            sbR.append(this.a);
            return sbR.toString();
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public final SolverVariable a(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            SolverVariable[] solverVariableArr = this.f;
            SolverVariable solverVariable = solverVariableArr[i2];
            if (!zArr[solverVariable.g]) {
                GoalVariableAccessor goalVariableAccessor = this.i;
                goalVariableAccessor.a = solverVariable;
                int i3 = 8;
                if (i != -1) {
                    SolverVariable solverVariable2 = solverVariableArr[i];
                    while (i3 >= 0) {
                        float f = solverVariable2.m[i3];
                        float f2 = goalVariableAccessor.a.m[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = goalVariableAccessor.a.m[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public final boolean e() {
        return this.h == 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public final void i(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        SolverVariable solverVariable = arrayRow.a;
        if (solverVariable == null) {
            return;
        }
        float[] fArr = solverVariable.m;
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.d;
        int iA = arrayRowVariables.a();
        for (int i = 0; i < iA; i++) {
            SolverVariable solverVariableE = arrayRowVariables.e(i);
            float fH = arrayRowVariables.h(i);
            GoalVariableAccessor goalVariableAccessor = this.i;
            goalVariableAccessor.a = solverVariableE;
            if (solverVariableE.f) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = goalVariableAccessor.a.m;
                    float f = (fArr[i2] * fH) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        goalVariableAccessor.a.m[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    PriorityGoalRow.this.k(goalVariableAccessor.a);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fH;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        goalVariableAccessor.a.m[i3] = f3;
                    } else {
                        goalVariableAccessor.a.m[i3] = 0.0f;
                    }
                }
                j(solverVariableE);
            }
            this.b = (arrayRow.b * fH) + this.b;
        }
        k(solverVariable);
    }

    public final void j(SolverVariable solverVariable) {
        int i;
        SolverVariable[] solverVariableArr;
        int i2 = this.h + 1;
        SolverVariable[] solverVariableArr2 = this.f;
        if (i2 > solverVariableArr2.length) {
            SolverVariable[] solverVariableArr3 = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
            this.f = solverVariableArr3;
            this.g = (SolverVariable[]) Arrays.copyOf(solverVariableArr3, solverVariableArr3.length * 2);
        }
        SolverVariable[] solverVariableArr4 = this.f;
        int i3 = this.h;
        solverVariableArr4[i3] = solverVariable;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && solverVariableArr4[i3].g > solverVariable.g) {
            int i5 = 0;
            while (true) {
                i = this.h;
                solverVariableArr = this.g;
                if (i5 >= i) {
                    break;
                }
                solverVariableArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(solverVariableArr, 0, i, new AnonymousClass1());
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        solverVariable.f = true;
        solverVariable.a(this);
    }

    public final void k(SolverVariable solverVariable) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == solverVariable) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        solverVariable.f = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f;
                        int i3 = i + 1;
                        solverVariableArr[i] = solverVariableArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public final String toString() {
        GoalVariableAccessor goalVariableAccessor = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            goalVariableAccessor.a = this.f[i];
            str = str + goalVariableAccessor + " ";
        }
        return str;
    }
}
