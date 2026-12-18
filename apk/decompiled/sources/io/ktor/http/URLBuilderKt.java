package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.xb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class URLBuilderKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(URLBuilder uRLBuilder, StringBuilder sb) {
        List listG;
        sb.append(uRLBuilder.d().f);
        String str = uRLBuilder.d().f;
        switch (str.hashCode()) {
            case -1081572750:
                if (str.equals("mailto")) {
                    StringBuilder sb2 = new StringBuilder();
                    String str2 = uRLBuilder.e;
                    String str3 = uRLBuilder.f;
                    if (str2 != null) {
                        sb2.append(str2);
                        if (str3 != null) {
                            sb2.append(':');
                            sb2.append(str3);
                        }
                        sb2.append("@");
                    }
                    CharSequence string = sb2.toString();
                    CharSequence charSequence = uRLBuilder.a;
                    sb.append(":");
                    sb.append(string);
                    sb.append(charSequence);
                    return;
                }
                break;
            case 114715:
                if (str.equals("tel")) {
                    CharSequence charSequence2 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence2);
                    return;
                }
                break;
            case 3076010:
                if (str.equals("data")) {
                    CharSequence charSequence3 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence3);
                    return;
                }
                break;
            case 3143036:
                if (str.equals("file")) {
                    CharSequence charSequence4 = uRLBuilder.a;
                    String strC = c(uRLBuilder);
                    sb.append("://");
                    sb.append(charSequence4);
                    if (!StringsKt.U(strC, '/')) {
                        sb.append('/');
                    }
                    sb.append((CharSequence) strC);
                    return;
                }
                break;
            case 92611469:
                if (str.equals("about")) {
                    CharSequence charSequence5 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence5);
                    return;
                }
                break;
        }
        sb.append("://");
        sb.append(b(uRLBuilder));
        String strC2 = c(uRLBuilder);
        ParametersBuilder parametersBuilder = uRLBuilder.i;
        boolean z = uRLBuilder.b;
        strC2.getClass();
        parametersBuilder.getClass();
        if (!StringsKt.B(strC2) && !StringsKt.S(strC2, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) strC2);
        if (!parametersBuilder.isEmpty() || z) {
            sb.append("?");
        }
        Set<Map.Entry> setE = parametersBuilder.e();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setE) {
            String str4 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listG = CollectionsKt.G(new Pair(str4, null));
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Pair(str4, (String) it.next()));
                }
                listG = arrayList2;
            }
            CollectionsKt.i(arrayList, listG);
        }
        CollectionsKt.C(arrayList, sb, "&", new xb(16), 60);
        if (uRLBuilder.g.length() > 0) {
            sb.append('#');
            sb.append(uRLBuilder.g);
        }
    }

    public static final String b(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String str = uRLBuilder.e;
        String str2 = uRLBuilder.f;
        if (str != null) {
            sb2.append(str);
            if (str2 != null) {
                sb2.append(':');
                sb2.append(str2);
            }
            sb2.append("@");
        }
        sb.append(sb2.toString());
        sb.append(uRLBuilder.a);
        int i = uRLBuilder.c;
        if (i != 0 && i != uRLBuilder.d().g) {
            sb.append(":");
            sb.append(String.valueOf(uRLBuilder.c));
        }
        return sb.toString();
    }

    public static final String c(URLBuilder uRLBuilder) {
        List list = uRLBuilder.h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) CollectionsKt.w(list)).length() == 0 ? "/" : (String) CollectionsKt.w(list);
        }
        return CollectionsKt.D(list, "/", null, null, null, 62);
    }

    public static final void d(URLBuilder uRLBuilder, String str) {
        List arrayList;
        uRLBuilder.getClass();
        str.getClass();
        if (StringsKt.B(str)) {
            arrayList = EmptyList.f;
        } else {
            arrayList = str.equals("/") ? URLParserKt.a : new ArrayList(StringsKt.O(str, new char[]{'/'}));
        }
        arrayList.getClass();
        uRLBuilder.h = arrayList;
    }
}
