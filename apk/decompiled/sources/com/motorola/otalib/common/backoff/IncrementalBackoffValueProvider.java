package com.motorola.otalib.common.backoff;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/backoff/IncrementalBackoffValueProvider;", "Lcom/motorola/otalib/common/backoff/BackoffValueProvider;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class IncrementalBackoffValueProvider implements BackoffValueProvider {
    public final ArrayList a;
    public Iterator b;

    public IncrementalBackoffValueProvider(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt.N(str, new String[]{","}, 6).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Long.valueOf(Long.parseLong(StringsKt.f0((String) it.next()).toString())));
            } catch (NumberFormatException unused) {
            }
        }
        this.a = arrayList;
        this.b = arrayList.iterator();
    }

    public final long a() {
        if (!this.b.hasNext()) {
            this.b = this.a.iterator();
        }
        if (this.b.hasNext()) {
            return ((Number) this.b.next()).longValue();
        }
        return 0L;
    }
}
