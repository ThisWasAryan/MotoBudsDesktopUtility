package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Escapers {

    /* JADX INFO: renamed from: com.google.common.escape.Escapers$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends CharEscaper {
    }

    /* JADX INFO: renamed from: com.google.common.escape.Escapers$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends UnicodeEscaper {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public final HashMap a = new HashMap();
        public char b = 65535;
        public String c = null;

        /* JADX INFO: renamed from: com.google.common.escape.Escapers$Builder$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends ArrayBasedCharEscaper {
        }

        public final void a() {
            char[][] cArr;
            HashMap map = this.a;
            map.getClass();
            if (map.isEmpty()) {
                cArr = ArrayBasedEscaperMap.a;
            } else {
                char[][] cArr2 = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
                for (Character ch : map.keySet()) {
                    cArr2[ch.charValue()] = ((String) map.get(ch)).toCharArray();
                }
                cArr = cArr2;
            }
            int length = cArr.length;
            String str = this.c;
            if (str != null) {
                str.toCharArray();
            }
        }
    }
}
