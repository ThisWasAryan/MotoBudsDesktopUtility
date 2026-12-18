package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.appsearch.safeparcel.AbstractSafeParcelable;
import androidx.appsearch.safeparcel.SafeParcelable;
import androidx.appsearch.util.BundleUtil;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import defpackage.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class SearchSpec extends AbstractSafeParcelable {
    public final int f;
    public final List g;
    public final List h;
    public final Bundle i;
    public final List j;
    public final int k;
    public final int l;
    public final Bundle m;
    public final Bundle n;
    public final JoinSpec o;
    public final String p;
    public final List q;
    public final List r;
    public final int s;
    public final List t;
    public final List u;
    public final List v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public ArrayList a = new ArrayList();
        public ArrayList b = new ArrayList();
        public Bundle c = new Bundle();
        public ArrayList d = new ArrayList();
        public final ArraySet e = new ArraySet(0);
        public Bundle f = new Bundle();
        public Bundle g = new Bundle();
        public ArrayList h = new ArrayList();
        public ArrayList i = new ArrayList();
        public ArrayList j = new ArrayList();
        public final int k = 10;
        public final int l = 2;
        public final int m = 1;
        public final int n = 10000;
        public final String o = "";
        public ArrayList p = new ArrayList();
        public boolean q = false;

        public final void a(String... strArr) {
            e();
            List listAsList = Arrays.asList(strArr);
            listAsList.getClass();
            e();
            this.b.addAll(listAsList);
        }

        public final void b(String... strArr) {
            e();
            List listAsList = Arrays.asList(strArr);
            listAsList.getClass();
            e();
            this.d.addAll(listAsList);
        }

        public final SearchSpec c() {
            if (!this.g.isEmpty()) {
                j.x("Property weights are only compatible with the RANKING_STRATEGY_RELEVANCE_SCORE and RANKING_STRATEGY_ADVANCED_RANKING_EXPRESSION ranking strategies.");
                return null;
            }
            this.q = true;
            return new SearchSpec(this.l, this.a, this.b, this.c, this.d, this.k, this.n, this.f, this.g, null, this.o, new ArrayList(this.e), this.h, this.m, this.p, this.i, this.j);
        }

        public final void d(String str) {
            e();
            this.e.add(str);
        }

        public final void e() {
            if (this.q) {
                this.a = new ArrayList(this.a);
                this.c = BundleUtil.a(this.c);
                this.b = new ArrayList(this.b);
                this.d = new ArrayList(this.d);
                this.f = BundleUtil.a(this.f);
                this.g = BundleUtil.a(this.g);
                this.h = new ArrayList(this.h);
                this.p = new ArrayList(this.p);
                this.i = new ArrayList(this.i);
                this.j = new ArrayList(this.j);
                this.q = false;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EmbeddingSearchMetricType {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GroupingType {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Order {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RankingStrategy {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TermMatch {
    }

    public SearchSpec(int i, ArrayList arrayList, ArrayList arrayList2, Bundle bundle, ArrayList arrayList3, int i2, int i3, Bundle bundle2, Bundle bundle3, JoinSpec joinSpec, String str, ArrayList arrayList4, ArrayList arrayList5, int i4, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8) {
        this.f = i;
        arrayList.getClass();
        this.g = Collections.unmodifiableList(arrayList);
        arrayList2.getClass();
        this.h = Collections.unmodifiableList(arrayList2);
        bundle.getClass();
        this.i = bundle;
        arrayList3.getClass();
        this.j = Collections.unmodifiableList(arrayList3);
        this.k = i2;
        this.l = i3;
        bundle2.getClass();
        this.m = bundle2;
        bundle3.getClass();
        this.n = bundle3;
        this.o = joinSpec;
        str.getClass();
        this.p = str;
        this.q = Collections.unmodifiableList(arrayList4);
        if (arrayList5 != null) {
            this.r = Collections.unmodifiableList(arrayList5);
        } else {
            this.r = Collections.EMPTY_LIST;
        }
        this.s = i4;
        if (arrayList6 != null) {
            this.t = Collections.unmodifiableList(arrayList6);
        } else {
            this.t = Collections.EMPTY_LIST;
        }
        this.u = arrayList7 != null ? Collections.unmodifiableList(arrayList7) : Collections.EMPTY_LIST;
        this.v = arrayList8 != null ? Collections.unmodifiableList(arrayList8) : Collections.EMPTY_LIST;
    }

    public final ArrayMap a() {
        Bundle bundle = this.i;
        Set<String> setKeySet = bundle.keySet();
        ArrayMap arrayMap = new ArrayMap(setKeySet.size());
        for (String str : setKeySet) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            stringArrayList.getClass();
            arrayMap.put(str, stringArrayList);
        }
        return arrayMap;
    }

    public final Map c() {
        Bundle bundle = this.m;
        Set<String> setKeySet = bundle.keySet();
        ArrayMap arrayMap = new ArrayMap(setKeySet.size());
        for (String str : setKeySet) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            Objects.requireNonNull(stringArrayList);
            arrayMap.put(str, stringArrayList);
        }
        return arrayMap;
    }

    public final ArrayMap d() {
        Bundle bundle = this.n;
        Set<String> setKeySet = bundle.keySet();
        ArrayMap arrayMap = new ArrayMap(setKeySet.size());
        for (String str : setKeySet) {
            Bundle bundle2 = bundle.getBundle(str);
            if (bundle2 != null) {
                Set<String> setKeySet2 = bundle2.keySet();
                ArrayMap arrayMap2 = new ArrayMap(setKeySet2.size());
                for (String str2 : setKeySet2) {
                    arrayMap2.put(str2, Double.valueOf(bundle2.getDouble(str2)));
                }
                arrayMap.put(str, arrayMap2);
            }
        }
        return arrayMap;
    }
}
