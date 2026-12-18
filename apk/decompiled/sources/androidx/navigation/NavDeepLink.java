package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import androidx.navigation.NavDeepLink;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/NavDeepLink;", "", "ParamQuery", "MimeType", "Builder", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavDeepLink {
    public static final Regex q = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Regex r = new Regex("\\{(.+?)\\}");
    public static final Regex s = new Regex("http[s]?://");
    public static final Regex t = new Regex(".*");
    public static final Regex u = new Regex("([^/]*?|)");
    public static final Regex v = new Regex("^[^?#]+\\?([^#]*).*");
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final String e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final String n;
    public final Lazy o;
    public final boolean p;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/NavDeepLink$Builder;", "", "Companion", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public String a;
        public String b;
        public String c;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDeepLink$Builder$Companion;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Companion {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/navigation/NavDeepLink$Companion;", "", "Lkotlin/text/Regex;", "SCHEME_PATTERN", "Lkotlin/text/Regex;", "FILL_IN_PATTERN", "SCHEME_REGEX", "WILDCARD_REGEX", "PATH_REGEX", "QUERY_PATTERN", "", "ANY_SYMBOLS_IN_THE_TAIL", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDeepLink$MimeType;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class MimeType implements Comparable<MimeType> {
        public final String f;
        public final String g;

        public MimeType(String str) {
            List listC0;
            str.getClass();
            List listH = new Regex("/").h(str);
            if (listH.isEmpty()) {
                listC0 = EmptyList.f;
            } else {
                ListIterator listIterator = listH.listIterator(listH.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listC0 = CollectionsKt.c0(listIterator.nextIndex() + 1, listH);
                    }
                }
                listC0 = EmptyList.f;
            }
            this.f = (String) listC0.get(0);
            this.g = (String) listC0.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(MimeType mimeType) {
            mimeType.getClass();
            int i = Intrinsics.a(this.f, mimeType.f) ? 2 : 0;
            return Intrinsics.a(this.g, mimeType.g) ? i + 1 : i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavDeepLink$ParamQuery;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class ParamQuery {
        public String a;
        public final ArrayList b = new ArrayList();
    }

    public NavDeepLink(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        boolean z = false;
        z = false;
        final int i = z ? 1 : 0;
        this.f = LazyKt.b(new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i2 = i;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i2) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.g = LazyKt.b(new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i3 = i2;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i3) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.g;
        this.h = LazyKt.a(lazyThreadSafetyMode, new Function0() { // from class: androidx.navigation.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NavDeepLink navDeepLink = this.f;
                String str4 = navDeepLink.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) navDeepLink.g.getValue()).booleanValue()) {
                    str4.getClass();
                    Uri uri = Uri.parse(str4);
                    uri.getClass();
                    for (String str5 : uri.getQueryParameterNames()) {
                        StringBuilder sb = new StringBuilder();
                        List<String> queryParameters = uri.getQueryParameters(str5);
                        if (queryParameters.size() > 1) {
                            j.v(e3.m("Query parameter ", str5, " must only be present once in ", str4, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                            return null;
                        }
                        String str6 = (String) CollectionsKt.y(queryParameters);
                        if (str6 == null) {
                            navDeepLink.i = true;
                            str6 = str5;
                        }
                        NavDeepLink.ParamQuery paramQuery = new NavDeepLink.ParamQuery();
                        int i3 = 0;
                        for (MatchResult matchResultB = Regex.b(NavDeepLink.r, str6); matchResultB != null; matchResultB = matchResultB.next()) {
                            MatchGroup matchGroupC = matchResultB.getC().c(1);
                            matchGroupC.getClass();
                            paramQuery.b.add(matchGroupC.a);
                            if (matchResultB.c().f > i3) {
                                String strQuote = Pattern.quote(str6.substring(i3, matchResultB.c().f));
                                strQuote.getClass();
                                sb.append(strQuote);
                            }
                            sb.append("([\\s\\S]+?)?");
                            i3 = matchResultB.c().g + 1;
                        }
                        if (i3 < str6.length()) {
                            String strQuote2 = Pattern.quote(str6.substring(i3));
                            strQuote2.getClass();
                            sb.append(strQuote2);
                        }
                        sb.append("$");
                        paramQuery.a = NavDeepLink.f(sb.toString());
                        linkedHashMap.put(str5, paramQuery);
                    }
                }
                return linkedHashMap;
            }
        });
        final int i3 = 2;
        this.j = LazyKt.a(lazyThreadSafetyMode, new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i4 = i3;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i4) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        this.k = LazyKt.a(lazyThreadSafetyMode, new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i5 = i4;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i5) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        final int i5 = 4;
        this.l = LazyKt.a(lazyThreadSafetyMode, new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i6 = i5;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i6) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        final int i6 = 5;
        this.m = LazyKt.b(new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i7 = i6;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i7) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        final int i7 = 6;
        this.o = LazyKt.b(new Function0(this) { // from class: na
            public final /* synthetic */ NavDeepLink g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i8 = i7;
                boolean z2 = false;
                NavDeepLink navDeepLink = this.g;
                switch (i8) {
                    case 0:
                        String str4 = navDeepLink.e;
                        if (str4 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr = RegexOption.g;
                        return new Regex(str4, 0);
                    case 1:
                        String str5 = navDeepLink.a;
                        if (str5 != null && NavDeepLink.v.f(str5)) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    case 2:
                        String str6 = navDeepLink.a;
                        if (str6 == null) {
                            return null;
                        }
                        Uri uri = Uri.parse(str6);
                        uri.getClass();
                        if (uri.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        String fragment = uri2.getFragment();
                        StringBuilder sb = new StringBuilder();
                        fragment.getClass();
                        NavDeepLink.a(fragment, arrayList2, sb);
                        return new Pair(arrayList2, sb.toString());
                    case 3:
                        Regex regex = NavDeepLink.q;
                        Pair pair = (Pair) navDeepLink.j.getValue();
                        return (pair == null || (list = (List) pair.f) == null) ? new ArrayList() : list;
                    case 4:
                        Regex regex2 = NavDeepLink.q;
                        Pair pair2 = (Pair) navDeepLink.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.g;
                        }
                        return null;
                    case 5:
                        String str7 = (String) navDeepLink.l.getValue();
                        if (str7 == null) {
                            return null;
                        }
                        RegexOption[] regexOptionArr2 = RegexOption.g;
                        return new Regex(str7, 0);
                    default:
                        String str8 = navDeepLink.n;
                        if (str8 != null) {
                            return new Regex(str8);
                        }
                        return null;
                }
            }
        });
        if (str != null) {
            StringBuilder sb = new StringBuilder("^");
            Regex regex = q;
            regex.getClass();
            if (!regex.f.matcher(str).find()) {
                String strPattern = s.f.pattern();
                strPattern.getClass();
                sb.append(strPattern);
            }
            MatchResult matchResultB = Regex.b(new Regex("(\\?|#|$)"), str);
            if (matchResultB != null) {
                a(str.substring(0, matchResultB.c().f), arrayList, sb);
                Regex regex2 = t;
                regex2.getClass();
                if (!regex2.f.matcher(sb).find()) {
                    Regex regex3 = u;
                    regex3.getClass();
                    if (!regex3.f.matcher(sb).find()) {
                        z = true;
                    }
                }
                this.p = z;
                sb.append("($|(\\?(.)*)|(#(.)*))");
            }
            this.e = f(sb.toString());
        }
        if (str3 == null) {
            return;
        }
        if (!new Regex("^[\\s\\S]+/[\\s\\S]+$").f(str3)) {
            j.v(l.k("The given mimeType ", str3, " does not match to required \"type/subtype\" format"));
            throw null;
        }
        MimeType mimeType = new MimeType(str3);
        this.n = StringsKt.M("^(" + mimeType.f + "|[*]+)/(" + mimeType.g + "|[*]+)$", "*|[*]", "[\\s\\S]");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        int i = 0;
        for (MatchResult matchResultB = Regex.b(r, str); matchResultB != null; matchResultB = matchResultB.next()) {
            MatchGroup matchGroupC = matchResultB.getC().c(1);
            matchGroupC.getClass();
            arrayList.add(matchGroupC.a);
            if (matchResultB.c().f > i) {
                String strQuote = Pattern.quote(str.substring(i, matchResultB.c().f));
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = u.f.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i = matchResultB.c().g + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(str.substring(i));
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static void e(Bundle bundle, String str, String str2, NavArgument navArgument) {
        if (navArgument == null) {
            str.getClass();
            bundle.putString(str, str2);
        } else {
            NavType navType = navArgument.a;
            str.getClass();
            navType.e(bundle, str, navType.g(str2));
        }
    }

    public static String f(String str) {
        if (StringsKt.m(str, "\\Q", false) && StringsKt.m(str, "\\E", false)) {
            return StringsKt.M(str, ".*", "\\E.*\\Q");
        }
        return StringsKt.m(str, "\\.\\*", false) ? StringsKt.M(str, "\\.\\*", ".*") : str;
    }

    public final ArrayList b() {
        Collection collectionValues = ((Map) this.h.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt.i(arrayList, ((ParamQuery) it.next()).b);
        }
        return CollectionsKt.P(CollectionsKt.P(this.d, arrayList), (List) this.k.getValue());
    }

    public final boolean c(MatchResult matchResult, Bundle bundle, Map map) {
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String strDecode = null;
            if (i < 0) {
                CollectionsKt.e0();
                throw null;
            }
            String str = (String) obj;
            MatchGroup matchGroupC = matchResult.getC().c(i3);
            if (matchGroupC != null) {
                strDecode = Uri.decode(matchGroupC.a);
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                e(bundle, str, strDecode, (NavArgument) map.get(str));
                arrayList2.add(Unit.a);
                i = i3;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public final boolean d(Uri uri, Bundle bundle, Map map) {
        Object objValueOf;
        boolean z;
        String query;
        NavDeepLink navDeepLink = this;
        for (Map.Entry entry : ((Map) navDeepLink.h.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            ParamQuery paramQuery = (ParamQuery) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (navDeepLink.i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = CollectionsKt.G(query);
            }
            Unit unit = Unit.a;
            boolean z2 = false;
            Bundle bundleA = BundleKt.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            ArrayList arrayList = paramQuery.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str2 = (String) obj;
                NavArgument navArgument = (NavArgument) map.get(str2);
                NavType navType = navArgument != null ? navArgument.a : null;
                if ((navType instanceof CollectionNavType) && !navArgument.c) {
                    CollectionNavType collectionNavType = (CollectionNavType) navType;
                    collectionNavType.e(bundleA, str2, collectionNavType.g());
                }
            }
            for (String str3 : queryParameters) {
                String str4 = paramQuery.a;
                MatchResult matchResultE = str4 != null ? new Regex(str4).e(str3) : null;
                if (matchResultE == null) {
                    return z2;
                }
                ArrayList arrayList2 = paramQuery.b;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList2, 10));
                int size2 = arrayList2.size();
                boolean z3 = z2;
                int i2 = z3 ? 1 : 0;
                ?? r14 = z3;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    int i3 = r14 + 1;
                    if (r14 < 0) {
                        CollectionsKt.e0();
                        throw null;
                    }
                    String str5 = (String) obj2;
                    MatchGroup matchGroupC = matchResultE.getC().c(i3);
                    String str6 = matchGroupC != null ? matchGroupC.a : null;
                    if (str6 == null) {
                        str6 = "";
                    }
                    NavArgument navArgument2 = (NavArgument) map.get(str5);
                    try {
                        str5.getClass();
                        if (bundleA.containsKey(str5)) {
                            if (bundleA.containsKey(str5)) {
                                if (navArgument2 != null) {
                                    NavType navType2 = navArgument2.a;
                                    Object objA = navType2.a(str5, bundleA);
                                    if (!bundleA.containsKey(str5)) {
                                        throw new IllegalArgumentException("There is no previous value in this savedState.");
                                    }
                                    navType2.e(bundleA, str5, navType2.c(objA, str6));
                                    objValueOf = unit;
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            e(bundleA, str5, str6, navArgument2);
                            objValueOf = unit;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    arrayList3.add(objValueOf);
                    map = map;
                    r14 = i3;
                    z2 = false;
                }
                map = map;
            }
            bundle.putAll(bundleA);
            navDeepLink = this;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof NavDeepLink)) {
            NavDeepLink navDeepLink = (NavDeepLink) obj;
            if (Intrinsics.a(this.a, navDeepLink.a) && Intrinsics.a(this.b, navDeepLink.b) && Intrinsics.a(this.c, navDeepLink.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
