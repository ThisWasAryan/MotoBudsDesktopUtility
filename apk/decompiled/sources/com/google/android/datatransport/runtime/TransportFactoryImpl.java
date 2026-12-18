package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import defpackage.h9;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class TransportFactoryImpl implements TransportFactory {
    public final Set a;
    public final TransportContext b;
    public final TransportRuntime c;

    public TransportFactoryImpl(Set set, TransportContext transportContext, TransportRuntime transportRuntime) {
        this.a = set;
        this.b = transportContext;
        this.c = transportRuntime;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public final Transport a(Encoding encoding, h9 h9Var) {
        Set set = this.a;
        if (set.contains(encoding)) {
            return new TransportImpl(this.b, encoding, h9Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", encoding, set));
    }
}
