package com.google.common.graph;

import com.google.common.base.Function;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function {
    public final /* synthetic */ int f;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f) {
            case 0:
                int i = AbstractBaseGraph.AnonymousClass2.f;
                return new EndpointPair.Ordered(obj, null);
            case 1:
                int i2 = AbstractBaseGraph.AnonymousClass2.f;
                new EndpointPair.Ordered(null, obj);
                throw null;
            default:
                int i3 = AbstractBaseGraph.AnonymousClass2.f;
                return new EndpointPair.Unordered(obj, null);
        }
    }
}
