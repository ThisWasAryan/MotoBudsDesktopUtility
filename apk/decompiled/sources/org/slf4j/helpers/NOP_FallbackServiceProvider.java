package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class NOP_FallbackServiceProvider implements SLF4JServiceProvider {
    public final NOPLoggerFactory a = new NOPLoggerFactory();
    public final NOPMDCAdapter b;

    public NOP_FallbackServiceProvider() {
        new BasicMarkerFactory();
        this.b = new NOPMDCAdapter();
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
        return "2.0.99";
    }
}
