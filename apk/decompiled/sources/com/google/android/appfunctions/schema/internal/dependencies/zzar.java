package com.google.android.appfunctions.schema.internal.dependencies;

import com.google.android.appfunctions.schema.internal.dependencies.zzar;
import com.google.android.appfunctions.schema.internal.dependencies.zzax;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class zzar<MessageType extends zzax<MessageType, BuilderType>, BuilderType extends zzar<MessageType, BuilderType>> extends zzb<MessageType, BuilderType> {
    public final zzax f;
    public zzax g;

    public zzar(zzax zzaxVar) {
        this.f = zzaxVar;
        if (zzaxVar.k()) {
            j.x("Default instance must be immutable.");
            throw null;
        }
        this.g = (zzax) zzaxVar.g(zzaw.g);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzb
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzar clone() {
        zzar zzarVar = (zzar) this.f.g(zzaw.h);
        boolean zK = this.g.k();
        zzax zzaxVar = this.g;
        if (zK) {
            zzaxVar.getClass();
            zzco.c.a(zzaxVar.getClass()).b(zzaxVar);
            zzaxVar.l();
            zzaxVar = this.g;
        }
        zzarVar.g = zzaxVar;
        return zzarVar;
    }
}
