package com.google.firebase.components;

import defpackage.j;
import defpackage.l;
import defpackage.wa;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Dependency {
    public final Qualified a;
    public final int b;
    public final int c;

    public Dependency(Qualified qualified, int i, int i2) {
        this.a = qualified;
        this.b = i;
        this.c = i2;
    }

    public static Dependency a(Class cls) {
        return new Dependency(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Dependency)) {
            return false;
        }
        Dependency dependency = (Dependency) obj;
        return this.a.equals(dependency.a) && this.b == dependency.b && this.c == dependency.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str2 = "direct";
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                j.i(wa.e(i2, "Unsupported injection: "));
                return null;
            }
            str2 = "deferred";
        }
        return l.p(sb, str2, "}");
    }

    public Dependency(int i, int i2, Class cls) {
        this(Qualified.a(cls), i, i2);
    }
}
