package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzcu extends zzcy {
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcy
    public final void a() {
        if (!this.i) {
            for (int i = 0; i < this.g; i++) {
                ((zzam) ((zzcv) b(i)).f).getClass();
            }
            Iterator it = c().iterator();
            while (it.hasNext()) {
                ((zzam) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.a();
    }
}
