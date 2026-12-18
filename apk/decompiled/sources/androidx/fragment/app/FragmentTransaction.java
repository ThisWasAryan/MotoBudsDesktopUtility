package androidx.fragment.app;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import defpackage.j;
import defpackage.y5;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentTransaction {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList q;
    public final ArrayList a = new ArrayList();
    public boolean h = true;
    public boolean p = false;

    public final void b(Op op) {
        this.a.add(op);
        op.d = this.b;
        op.e = this.c;
        op.f = this.d;
        op.g = this.e;
    }

    public final void c(String str) {
        if (!this.h) {
            j.m("This FragmentTransaction is not allowed to be added to the back stack.");
        } else {
            this.g = true;
            this.i = str;
        }
    }

    public abstract int d();

    public abstract void e();

    public void f(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.W;
        if (str2 != null) {
            FragmentStrictMode.c(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            y5.g(cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.", "Fragment ");
            return;
        }
        if (str != null) {
            String str3 = fragment.F;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                String str4 = fragment.F;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            fragment.F = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.D;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                int i4 = fragment.D;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.D = i;
            fragment.E = i;
        }
        b(new Op(i2, fragment));
    }

    public abstract boolean g();

    public void h(Fragment fragment) {
        b(new Op(3, fragment));
    }

    public final void i(int i, Fragment fragment, String str) {
        if (i != 0) {
            f(i, fragment, str, 2);
        } else {
            j.x("Must use non-zero containerViewId");
        }
    }

    public void j(Fragment fragment, Lifecycle.State state) {
        Op op = new Op();
        op.a = 10;
        op.b = fragment;
        op.c = false;
        op.h = fragment.X;
        op.i = state;
        b(op);
    }

    public void k(Fragment fragment) {
        b(new Op(8, fragment));
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Op {
        public int a;
        public Fragment b;
        public boolean c = false;
        public int d;
        public int e;
        public int f;
        public int g;
        public Lifecycle.State h;
        public Lifecycle.State i;

        public Op(int i, Fragment fragment) {
            this.a = i;
            this.b = fragment;
            Lifecycle.State state = Lifecycle.State.j;
            this.h = state;
            this.i = state;
        }

        public Op(int i, Fragment fragment, int i2) {
            this.a = i;
            this.b = fragment;
            Lifecycle.State state = Lifecycle.State.j;
            this.h = state;
            this.i = state;
        }
    }
}
