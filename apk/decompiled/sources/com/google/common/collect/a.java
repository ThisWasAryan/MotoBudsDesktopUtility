package com.google.common.collect;

import com.google.common.base.Function;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function, Maps.EntryTransformer {
    public final /* synthetic */ Object f;

    public /* synthetic */ a(Object obj) {
        this.f = obj;
    }

    @Override // com.google.common.collect.Maps.EntryTransformer
    public Object a(Object obj, Object obj2) {
        return ((Multimaps.TransformedEntriesMultimap) this.f).g(obj, (Collection) obj2);
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        return Multimaps.AsMap.this.i.get(obj);
    }
}
