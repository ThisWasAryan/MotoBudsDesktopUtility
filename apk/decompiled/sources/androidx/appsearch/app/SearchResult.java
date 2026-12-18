package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.OptIn;
import androidx.appsearch.flags.FlaggedApi;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.GenericDocumentParcel;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.appsearch.util.BundleUtil;
import androidx.collection.ArrayMap;
import defpackage.j;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class SearchResult extends AbstractSafeParcelable {
    public final GenericDocumentParcel f;
    public final List g;
    public final String h;
    public final String i;
    public final double j;
    public final List k;
    public final List l;
    public final Bundle m;
    public GenericDocument n;
    public List o;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalAppSearchApi
    @FlaggedApi
    @SafeParcelable.Class
    public static final class EmbeddingMatchInfo extends AbstractSafeParcelable {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class MatchRange {
        public final int a;
        public final int b;

        public MatchRange(int i, int i2) {
            if (i > i2) {
                j.x("Start point must be less than or equal to end point");
                throw null;
            }
            this.b = i;
            this.a = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MatchRange)) {
                return false;
            }
            MatchRange matchRange = (MatchRange) obj;
            return this.b == matchRange.b && this.a == matchRange.a;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.b), Integer.valueOf(this.a));
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MatchRange { start: ");
            sb.append(this.b);
            sb.append(" , end: ");
            return wa.g(sb, this.a, "}");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ExperimentalAppSearchApi
    @FlaggedApi
    @SafeParcelable.Class
    public static final class TextMatchInfo extends AbstractSafeParcelable {
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public MatchRange j;
        public MatchRange k;

        public TextMatchInfo(int i, int i2, int i3, int i4) {
            this.f = i;
            this.g = i2;
            this.h = i3;
            this.i = i4;
        }
    }

    public SearchResult(GenericDocumentParcel genericDocumentParcel, ArrayList arrayList, String str, String str2, double d, ArrayList arrayList2, ArrayList arrayList3, Bundle bundle) {
        genericDocumentParcel.getClass();
        this.f = genericDocumentParcel;
        arrayList.getClass();
        this.g = arrayList;
        str.getClass();
        this.h = str;
        str2.getClass();
        this.i = str2;
        this.j = d;
        arrayList2.getClass();
        this.k = Collections.unmodifiableList(arrayList2);
        if (arrayList3 != null) {
            this.l = Collections.unmodifiableList(arrayList3);
        } else {
            this.l = Collections.EMPTY_LIST;
        }
        if (bundle != null) {
            this.m = bundle;
        } else {
            this.m = Bundle.EMPTY;
        }
    }

    public final GenericDocument a() {
        if (this.n == null) {
            this.n = new GenericDocument(this.f);
        }
        return this.n;
    }

    public final List c() {
        if (this.o == null) {
            List list = this.g;
            this.o = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                MatchInfo matchInfo = (MatchInfo) list.get(i);
                GenericDocument genericDocumentA = a();
                matchInfo.getClass();
                genericDocumentA.getClass();
                matchInfo.j = genericDocumentA;
                TextMatchInfo textMatchInfo = matchInfo.i;
                if (textMatchInfo != null) {
                    String str = matchInfo.f;
                    textMatchInfo.getClass();
                    str.getClass();
                }
                List list2 = this.o;
                if (list2 != null) {
                    list2.add(matchInfo);
                }
            }
            this.o = Collections.unmodifiableList(this.o);
        }
        List list3 = this.o;
        list3.getClass();
        return list3;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @OptIn
    @SafeParcelable.Class
    public static final class MatchInfo extends AbstractSafeParcelable {
        public final String f;
        public final int g;
        public final int h;
        public final TextMatchInfo i;
        public GenericDocument j = null;

        public MatchInfo(String str, int i, int i2, int i3, int i4, int i5, int i6, TextMatchInfo textMatchInfo) {
            str.getClass();
            this.f = str;
            this.g = i3;
            this.h = i4;
            this.i = textMatchInfo == null ? new TextMatchInfo(i, i2, i5, i6) : textMatchInfo;
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder {
            public final String a;
            public MatchRange b;
            public MatchRange c;
            public MatchRange d;

            public Builder(MatchInfo matchInfo) {
                MatchRange matchRange;
                MatchRange matchRange2;
                this.b = new MatchRange(0, 0);
                this.c = new MatchRange(-1, -1);
                this.d = new MatchRange(0, 0);
                matchInfo.getClass();
                this.a = matchInfo.f;
                TextMatchInfo textMatchInfo = matchInfo.i;
                if (textMatchInfo == null) {
                    matchRange = new MatchRange(0, 0);
                } else {
                    if (textMatchInfo.j == null) {
                        textMatchInfo.j = new MatchRange(textMatchInfo.f, textMatchInfo.g);
                    }
                    matchRange = textMatchInfo.j;
                }
                this.b = matchRange;
                this.c = new MatchRange(matchInfo.g, matchInfo.h);
                if (textMatchInfo == null) {
                    matchRange2 = new MatchRange(0, 0);
                } else {
                    if (textMatchInfo.k == null) {
                        textMatchInfo.k = new MatchRange(textMatchInfo.h, textMatchInfo.i);
                    }
                    matchRange2 = textMatchInfo.k;
                }
                this.d = matchRange2;
            }

            public final MatchInfo a() {
                MatchRange matchRange = this.b;
                int i = matchRange.b;
                int i2 = matchRange.a;
                int i3 = this.c.b;
                MatchRange matchRange2 = this.d;
                TextMatchInfo textMatchInfo = new TextMatchInfo(i, i2, matchRange2.b, matchRange2.a);
                this.a.getClass();
                MatchRange matchRange3 = this.b;
                int i4 = matchRange3.b;
                int i5 = matchRange3.a;
                MatchRange matchRange4 = this.c;
                int i6 = matchRange4.b;
                int i7 = matchRange4.a;
                MatchRange matchRange5 = this.d;
                return new MatchInfo(this.a, i4, i5, i6, i7, matchRange5.b, matchRange5.a, textMatchInfo);
            }

            public Builder(String str) {
                this.b = new MatchRange(0, 0);
                this.c = new MatchRange(-1, -1);
                this.d = new MatchRange(0, 0);
                str.getClass();
                this.a = str;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public final String a;
        public final String b;
        public ArrayList c;
        public GenericDocument d;
        public double e;
        public ArrayList f;
        public Bundle g;
        public ArrayList h;
        public boolean i;

        public Builder(SearchResult searchResult) {
            this.c = new ArrayList();
            this.f = new ArrayList();
            this.g = new Bundle();
            this.h = new ArrayList();
            this.i = false;
            this.a = searchResult.h;
            this.b = searchResult.i;
            this.d = searchResult.a();
            this.e = searchResult.j;
            this.f = new ArrayList(searchResult.l);
            Bundle bundle = searchResult.m;
            Set<String> setKeySet = bundle.keySet();
            ArrayMap arrayMap = new ArrayMap(setKeySet.size());
            for (String str : setKeySet) {
                ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
                if (stringArrayList != null) {
                    arrayMap.put(str, stringArrayList);
                }
            }
            c(arrayMap);
            List listC = searchResult.c();
            for (int i = 0; i < listC.size(); i++) {
                a(new MatchInfo.Builder((MatchInfo) listC.get(i)).a());
            }
            List list = searchResult.k;
            for (int i2 = 0; i2 < list.size(); i2++) {
                SearchResult searchResult2 = (SearchResult) list.get(i2);
                b();
                this.h.add(searchResult2);
            }
        }

        public final void a(MatchInfo matchInfo) {
            if (!(matchInfo.j == null)) {
                j.m("This MatchInfo is already associated with a SearchResult and can't be reassigned");
            } else {
                b();
                this.c.add(matchInfo);
            }
        }

        public final void b() {
            if (this.i) {
                this.c = new ArrayList(this.c);
                this.h = new ArrayList(this.h);
                this.f = new ArrayList(this.f);
                this.g = BundleUtil.a(this.g);
                this.i = false;
            }
        }

        public final void c(Map map) {
            map.getClass();
            b();
            this.g.clear();
            for (Map.Entry entry : map.entrySet()) {
                ((String) entry.getKey()).getClass();
                ((List) entry.getValue()).getClass();
                ArrayList<String> arrayList = new ArrayList<>(((List) entry.getValue()).size());
                for (int i = 0; i < ((List) entry.getValue()).size(); i++) {
                    String str = (String) ((List) entry.getValue()).get(i);
                    str.getClass();
                    arrayList.add(str);
                }
                this.g.putStringArrayList((String) entry.getKey(), arrayList);
            }
        }

        public Builder(String str, String str2) {
            this.c = new ArrayList();
            this.f = new ArrayList();
            this.g = new Bundle();
            this.h = new ArrayList();
            this.i = false;
            str.getClass();
            this.a = str;
            str2.getClass();
            this.b = str2;
        }
    }
}
