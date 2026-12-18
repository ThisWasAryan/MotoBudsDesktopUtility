package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ComponentContainer {
    default Object a(Class cls) {
        return f(Qualified.a(cls));
    }

    Provider b(Qualified qualified);

    default Provider c(Class cls) {
        return b(Qualified.a(cls));
    }

    default Set d(Qualified qualified) {
        return (Set) e(qualified).get();
    }

    Provider e(Qualified qualified);

    default Object f(Qualified qualified) {
        Provider providerB = b(qualified);
        if (providerB == null) {
            return null;
        }
        return providerB.get();
    }

    default Set g(Class cls) {
        return d(Qualified.a(cls));
    }
}
