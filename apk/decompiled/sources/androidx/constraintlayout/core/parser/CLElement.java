package androidx.constraintlayout.core.parser;

import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CLElement {
    public String toString() {
        String strSubstring = new String((char[]) null).substring(0, 1);
        StringBuilder sb = new StringBuilder();
        String string = getClass().toString();
        sb.append(string.substring(string.lastIndexOf(46) + 1));
        sb.append(" (0 : 0) <<");
        return l.p(sb, strSubstring, ">>");
    }
}
