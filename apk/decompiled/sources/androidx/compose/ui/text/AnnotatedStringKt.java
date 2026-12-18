package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.yb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnnotatedStringKt {
    public static final AnnotatedString a = new AnnotatedString(6, "", null);

    public static final ArrayList a(List list, int i, int i2) {
        if (i > i2) {
            yb.m("start (", i, ") should be less than or equal to end (", i2, 41);
            return null;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                AnnotatedString.Range range = (AnnotatedString.Range) obj;
                if (c(i, i2, range.b, range.c)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i4);
                arrayList2.add(new AnnotatedString.Range(Math.max(i, range2.b) - i, Math.min(i2, range2.c) - i, range2.a, range2.d));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }

    public static final List b(AnnotatedString annotatedString, int i, int i2) {
        List list;
        if (i == i2 || (list = annotatedString.g) == null) {
            return null;
        }
        if (i == 0 && i2 >= annotatedString.f.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (c(i, i2, range.b, range.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i4);
            arrayList2.add(new AnnotatedString.Range(RangesKt.c(range2.b, i, i2) - i, RangesKt.c(range2.c, i, i2) - i, range2.a));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    public static final boolean c(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        if (Math.max(i, i3) >= Math.min(i2, i4)) {
            if (i > i3 || i4 > i2) {
                if (i3 <= i && i2 <= i4) {
                    if (i4 == i2) {
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i3 == i4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z == z2) {
                        }
                    }
                }
                return false;
            }
            if (i2 == i4) {
                if ((i3 == i4) != (i == i2)) {
                    if (i3 <= i) {
                        if (i4 == i2) {
                            if (i == i2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i3 == i4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z == z2) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
