package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.j;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzbm implements Map.Entry {
    public final Map.Entry f;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzbo zzboVar = (zzbo) this.f.getValue();
        if (zzboVar == null) {
            return null;
        }
        zzboVar.c(null);
        return zzboVar.a;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzce)) {
            j.x("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            return null;
        }
        zzbo zzboVar = (zzbo) this.f.getValue();
        zzce zzceVar = zzboVar.a;
        zzboVar.b = null;
        zzboVar.a = (zzce) obj;
        return zzceVar;
    }
}
