package androidx.appsearch.app;

import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PropertyPath implements Iterable<PathSegment> {
    public final ArrayList f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PathSegment {
        public final String a;
        public final int b;

        public PathSegment(String str, int i) {
            str.getClass();
            this.a = str;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof PathSegment)) {
                return false;
            }
            PathSegment pathSegment = (PathSegment) obj;
            return this.b == pathSegment.b && this.a.equals(pathSegment.a);
        }

        public final int hashCode() {
            return Objects.hash(this.a, Integer.valueOf(this.b));
        }

        public final String toString() {
            int i = this.b;
            String str = this.a;
            if (i == -1) {
                return str;
            }
            return str + "[" + i + "]";
        }
    }

    public PropertyPath(String str) {
        str.getClass();
        this.f = new ArrayList();
        try {
            b(str);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + ": " + str);
        }
    }

    public final void b(String str) {
        boolean z;
        String strSubstring;
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z = false;
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == ']') {
                j.x("Malformed path (no starting '[')");
                return;
            }
            if (cCharAt == '[' || cCharAt == '.') {
                if (cCharAt != '[') {
                    z = false;
                    break;
                } else {
                    z = true;
                    break;
                }
            }
            i++;
        }
        if (i == 0 || str.isEmpty()) {
            j.x("Malformed path (blank property name)");
            return;
        }
        ArrayList arrayList = this.f;
        if (i == -1) {
            arrayList.add(new PathSegment(str, -1));
            return;
        }
        if (z) {
            String strSubstring2 = str.substring(0, i);
            int iIndexOf = str.indexOf(93, i);
            if (iIndexOf == -1) {
                j.x("Malformed path (no ending ']')");
                return;
            }
            int i2 = iIndexOf + 1;
            if (i2 < str.length() && str.charAt(i2) != '.') {
                j.x("Malformed path (']' not followed by '.'): ".concat(str));
                return;
            }
            String strSubstring3 = str.substring(i + 1, iIndexOf);
            try {
                int i3 = Integer.parseInt(strSubstring3);
                if (i3 < 0) {
                    j.x("Malformed path (path index less than 0)");
                    return;
                }
                arrayList.add(new PathSegment(strSubstring2, i3));
                strSubstring = i2 < str.length() ? str.substring(iIndexOf + 2) : null;
                if (strSubstring == null) {
                    return;
                }
            } catch (NumberFormatException unused) {
                j.x(l.k("Malformed path (\"", strSubstring3, "\" as path index)"));
                return;
            }
        } else {
            String strSubstring4 = str.substring(0, i);
            strSubstring = str.substring(i + 1);
            arrayList.add(new PathSegment(strSubstring4, -1));
        }
        b(strSubstring);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof PropertyPath)) {
            return Objects.equals(this.f, ((PropertyPath) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            return arrayList.hashCode();
        }
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<PathSegment> iterator() {
        return this.f.iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return sb.toString();
            }
            sb.append(((PathSegment) arrayList.get(i)).toString());
            if (i < arrayList.size() - 1) {
                sb.append('.');
            }
            i++;
        }
    }
}
