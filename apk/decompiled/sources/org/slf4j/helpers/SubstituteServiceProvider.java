package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class SubstituteServiceProvider implements SLF4JServiceProvider {
    public final SubstituteLoggerFactory a = new SubstituteLoggerFactory();
    public final BasicMDCAdapter b;

    public SubstituteServiceProvider() {
        new BasicMarkerFactory();
        this.b = new BasicMDCAdapter();
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final MDCAdapter a() {
        return this.b;
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final ILoggerFactory b() {
        return this.a;
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final String c() {
        throw new UnsupportedOperationException();
    }
}
