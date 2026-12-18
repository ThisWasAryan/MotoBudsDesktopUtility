package androidx.appsearch.util;

import androidx.annotation.RestrictTo;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class IndentingStringBuilder {
    public final StringBuilder a = new StringBuilder();
    public boolean b = false;
    public int c = 0;

    public final void a(String str) {
        int iIndexOf = str.indexOf("\n");
        StringBuilder sb = this.a;
        if (iIndexOf == 0) {
            sb.append("\n");
            this.b = true;
            if (str.length() > 1) {
                a(str.substring(iIndexOf + 1));
                return;
            }
            return;
        }
        if (iIndexOf >= 1) {
            a(str.substring(0, iIndexOf));
            sb.append("\n");
            this.b = true;
            int i = iIndexOf + 1;
            if (str.length() > i) {
                a(str.substring(i));
                return;
            }
            return;
        }
        if (this.b) {
            for (int i2 = 0; i2 < this.c; i2++) {
                sb.append("  ");
            }
            this.b = false;
        }
        sb.append(str);
    }

    public final void b() {
        int i = this.c;
        if (i != 0) {
            this.c = i - 1;
        } else {
            j.m("Cannot set indent level below 0.");
        }
    }

    public final void c() {
        this.c++;
    }

    public final String toString() {
        return this.a.toString();
    }
}
