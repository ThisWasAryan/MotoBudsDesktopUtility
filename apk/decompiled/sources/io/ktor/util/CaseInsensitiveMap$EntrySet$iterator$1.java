package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00020\u0001¨\u0006\u0004"}, d2 = {"io/ktor/util/CaseInsensitiveMap$EntrySet$iterator$1", "", "", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CaseInsensitiveMap$EntrySet$iterator$1 implements Iterator<Map.Entry<String, Object>>, KMutableIterator {
    public int f;
    public String g;
    public final /* synthetic */ CaseInsensitiveMap h;

    public CaseInsensitiveMap$EntrySet$iterator$1(CaseInsensitiveMap caseInsensitiveMap) {
        this.h = caseInsensitiveMap;
        while (true) {
            int i = this.f;
            CaseInsensitiveMap caseInsensitiveMap2 = this.h;
            if (i >= caseInsensitiveMap2.j) {
                return;
            }
            int i2 = caseInsensitiveMap2.i[i];
            if (i2 >= 0 && caseInsensitiveMap2.f[i2] != null) {
                return;
            } else {
                this.f = i + 1;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.h.j;
    }

    @Override // java.util.Iterator
    public final Map.Entry<String, Object> next() {
        int i;
        if (!hasNext()) {
            y5.n();
            return null;
        }
        CaseInsensitiveMap caseInsensitiveMap = this.h;
        int i2 = caseInsensitiveMap.i[this.f];
        String str = caseInsensitiveMap.f[i2];
        str.getClass();
        this.g = str;
        Object obj = caseInsensitiveMap.g[i2];
        obj.getClass();
        CaseInsensitiveMap.MapEntry mapEntry = new CaseInsensitiveMap.MapEntry(str, obj);
        this.f++;
        while (true) {
            int i3 = this.f;
            if (i3 >= caseInsensitiveMap.j || ((i = caseInsensitiveMap.i[i3]) >= 0 && caseInsensitiveMap.f[i] != null)) {
                break;
            }
            this.f = i3 + 1;
        }
        return mapEntry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        String str = this.g;
        if (str == null) {
            j.m("next() must be called before remove()");
        } else {
            this.h.remove(str);
            this.g = null;
        }
    }
}
