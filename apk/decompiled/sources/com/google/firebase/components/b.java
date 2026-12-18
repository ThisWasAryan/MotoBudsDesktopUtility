package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import defpackage.h9;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Provider g;
    public final /* synthetic */ Provider h;

    public /* synthetic */ b(Provider provider, Provider provider2, int i) {
        this.f = i;
        this.h = provider;
        this.g = provider2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h9 h9Var;
        switch (this.f) {
            case 0:
                OptionalProvider optionalProvider = (OptionalProvider) this.h;
                Provider provider = this.g;
                if (optionalProvider.b != OptionalProvider.d) {
                    j.m("provide() can be called only once.");
                    return;
                }
                synchronized (optionalProvider) {
                    h9Var = optionalProvider.a;
                    optionalProvider.a = null;
                    optionalProvider.b = provider;
                    break;
                }
                h9Var.getClass();
                return;
            default:
                LazySet lazySet = (LazySet) this.h;
                Provider provider2 = this.g;
                synchronized (lazySet) {
                    try {
                        if (lazySet.b == null) {
                            lazySet.a.add(provider2);
                        } else {
                            lazySet.b.add(provider2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
