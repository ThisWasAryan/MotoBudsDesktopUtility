package androidx.appsearch.app;

import androidx.collection.ArrayMap;
import defpackage.j;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class AppSearchBatchResult<KeyType, ValueType> {
    public final Map a;
    public final Map b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder<KeyType, ValueType> {
        public ArrayMap a;
        public ArrayMap b;
        public ArrayMap c;
        public boolean d;

        public final void a() {
            if (this.d) {
                this.a = new ArrayMap(this.a);
                this.b = new ArrayMap(this.b);
                this.c = new ArrayMap(this.c);
                this.d = false;
            }
        }

        public final void b(Object obj, AppSearchResult appSearchResult) {
            obj.getClass();
            a();
            int i = appSearchResult.a;
            if (i == 0) {
                ArrayMap arrayMap = this.a;
                if (i != 0) {
                    j.k(appSearchResult, "AppSearchResult is a failure: ");
                    return;
                } else {
                    arrayMap.put(obj, appSearchResult.b);
                    this.b.remove(obj);
                }
            } else {
                this.b.put(obj, appSearchResult);
                this.a.remove(obj);
            }
            this.c.put(obj, appSearchResult);
        }
    }

    public AppSearchBatchResult(ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        arrayMap.getClass();
        this.a = arrayMap;
        arrayMap2.getClass();
        this.b = arrayMap2;
        arrayMap3.getClass();
    }

    public final String toString() {
        return "{\n  successes: " + this.a + "\n  failures: " + this.b + "\n}";
    }
}
