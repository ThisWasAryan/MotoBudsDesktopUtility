package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import defpackage.j;
import defpackage.y5;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {
    public final FragmentManager r;
    public boolean s;
    public int t;
    public boolean u;

    public BackStackRecord(BackStackRecord backStackRecord) {
        backStackRecord.r.M();
        FragmentHostCallback fragmentHostCallback = backStackRecord.r.w;
        if (fragmentHostCallback != null) {
            fragmentHostCallback.g.getClassLoader();
        }
        ArrayList arrayList = backStackRecord.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            FragmentTransaction.Op op = (FragmentTransaction.Op) obj;
            ArrayList arrayList2 = this.a;
            FragmentTransaction.Op op2 = new FragmentTransaction.Op();
            op2.a = op.a;
            op2.b = op.b;
            op2.c = op.c;
            op2.d = op.d;
            op2.e = op.e;
            op2.f = op.f;
            op2.g = op.g;
            op2.h = op.h;
            op2.i = op.i;
            arrayList2.add(op2);
        }
        this.b = backStackRecord.b;
        this.c = backStackRecord.c;
        this.d = backStackRecord.d;
        this.e = backStackRecord.e;
        this.f = backStackRecord.f;
        this.g = backStackRecord.g;
        this.h = backStackRecord.h;
        this.i = backStackRecord.i;
        this.l = backStackRecord.l;
        this.m = backStackRecord.m;
        this.j = backStackRecord.j;
        this.k = backStackRecord.k;
        if (backStackRecord.n != null) {
            ArrayList arrayList3 = new ArrayList();
            this.n = arrayList3;
            arrayList3.addAll(backStackRecord.n);
        }
        if (backStackRecord.o != null) {
            ArrayList arrayList4 = new ArrayList();
            this.o = arrayList4;
            arrayList4.addAll(backStackRecord.o);
        }
        this.p = backStackRecord.p;
        this.t = -1;
        this.u = false;
        this.r = backStackRecord.r;
        this.s = backStackRecord.s;
        this.t = backStackRecord.t;
        this.u = backStackRecord.u;
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int d() {
        return m(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void e() {
        if (this.g) {
            j.m("This transaction is already being added to the back stack");
        } else {
            this.h = false;
            this.r.D(this, false);
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void f(int i, Fragment fragment, String str, int i2) {
        super.f(i, fragment, str, i2);
        fragment.z = this.r;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final boolean g() {
        return this.a.isEmpty();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void h(Fragment fragment) {
        FragmentManager fragmentManager = fragment.z;
        if (fragmentManager == null || fragmentManager == this.r) {
            super.h(fragment);
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void j(Fragment fragment, Lifecycle.State state) {
        FragmentManager fragmentManager = fragment.z;
        FragmentManager fragmentManager2 = this.r;
        if (fragmentManager != fragmentManager2) {
            y5.p(fragmentManager2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return;
        }
        if (state == Lifecycle.State.g && fragment.f > -1) {
            y5.o(state, " after the Fragment has been created", "Cannot set maximum Lifecycle to ");
        } else if (state != Lifecycle.State.f) {
            super.j(fragment, state);
        } else {
            y5.o(state, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.", "Cannot set maximum Lifecycle to ");
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void k(Fragment fragment) {
        FragmentManager fragmentManager = fragment.z;
        if (fragmentManager == null || fragmentManager == this.r) {
            super.k(fragment);
            return;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final void l(int i) {
        if (this.g) {
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentTransaction.Op op = (FragmentTransaction.Op) arrayList.get(i2);
                Fragment fragment = op.b;
                if (fragment != null) {
                    fragment.y += i;
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + op.b + " to " + op.b.y);
                    }
                }
            }
        }
    }

    public final int m(boolean z) {
        if (this.s) {
            j.m("commit already called");
            return 0;
        }
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new LogWriter());
            n("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z2 = this.g;
        FragmentManager fragmentManager = this.r;
        if (z2) {
            this.t = fragmentManager.j.getAndIncrement();
        } else {
            this.t = -1;
        }
        fragmentManager.A(this, z);
        return this.t;
    }

    public final void n(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransaction.Op op = (FragmentTransaction.Op) arrayList.get(i);
            switch (op.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + op.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(op.b);
            if (z) {
                if (op.d != 0 || op.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(op.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(op.e));
                }
                if (op.f != 0 || op.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(op.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(op.g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }

    public BackStackRecord(FragmentManager fragmentManager) {
        fragmentManager.M();
        FragmentHostCallback fragmentHostCallback = fragmentManager.w;
        if (fragmentHostCallback != null) {
            fragmentHostCallback.g.getClassLoader();
        }
        this.t = -1;
        this.u = false;
        this.r = fragmentManager;
    }
}
