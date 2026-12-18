package com.google.common.xml;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escapers;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public class XmlEscapers {
    static {
        Escapers.Builder builder = new Escapers.Builder();
        builder.b = (char) 65533;
        builder.c = "�";
        char c = 0;
        while (true) {
            HashMap map = builder.a;
            if (c > 31) {
                map.put('&', "&amp;");
                map.put('<', "&lt;");
                map.put('>', "&gt;");
                builder.a();
                map.put('\'', "&apos;");
                map.put('\"', "&quot;");
                builder.a();
                map.put('\t', "&#x9;");
                map.put('\n', "&#xA;");
                map.put('\r', "&#xD;");
                builder.a();
                return;
            }
            if (c != '\t' && c != '\n' && c != '\r') {
                map.put(Character.valueOf(c), "�");
            }
            c = (char) (c + 1);
        }
    }
}
