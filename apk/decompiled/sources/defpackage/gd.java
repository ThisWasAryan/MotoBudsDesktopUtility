package defpackage;

import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Map g;

    public /* synthetic */ gd(Map map, int i) {
        this.f = i;
        this.g = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        boolean z = false;
        Map map = this.g;
        switch (i) {
            case 0:
                HttpCacheEntry httpCacheEntry = (HttpCacheEntry) obj;
                httpCacheEntry.getClass();
                int size = map.size();
                Map map2 = httpCacheEntry.a;
                if (size == map2.size()) {
                    if (map.isEmpty()) {
                        z = true;
                    } else {
                        for (Map.Entry entry : map.entrySet()) {
                            if (!Intrinsics.a(map2.get((String) entry.getKey()), (String) entry.getValue())) {
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                CachedResponseData cachedResponseData = (CachedResponseData) obj;
                cachedResponseData.getClass();
                int size2 = map.size();
                Map map3 = cachedResponseData.h;
                if (size2 == map3.size()) {
                    if (map.isEmpty()) {
                        z = true;
                    } else {
                        for (Map.Entry entry2 : map.entrySet()) {
                            if (!Intrinsics.a(map3.get((String) entry2.getKey()), (String) entry2.getValue())) {
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
