package org.slf4j.helpers;

import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.event.Level;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractLogger implements Logger, Serializable {
    @Override // org.slf4j.Logger
    public final void g(String str, Throwable th) {
        k(Level.j);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return null;
    }

    @Override // org.slf4j.Logger
    public final void h(String str) {
        k(Level.i);
    }

    @Override // org.slf4j.Logger
    public final void i(String str) {
        k(Level.h);
    }

    @Override // org.slf4j.Logger
    public final void j(String str) {
        k(Level.k);
    }

    public abstract void k(Level level);
}
