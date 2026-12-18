package org.slf4j;

import java.io.Closeable;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.SubstituteServiceProvider;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class MDC {
    public static MDCAdapter a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class MDCCloseable implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
    }

    public static MDCAdapter a() {
        MDCAdapter nOPMDCAdapter;
        if (a == null) {
            SLF4JServiceProvider sLF4JServiceProviderC = LoggerFactory.c();
            if (sLF4JServiceProviderC != null) {
                nOPMDCAdapter = sLF4JServiceProviderC.a();
                if (sLF4JServiceProviderC instanceof SubstituteServiceProvider) {
                    Reporter.e("Temporary mdcAdapter given by SubstituteServiceProvider.");
                    Reporter.e("This mdcAdapter will be replaced after backend initialization has completed.");
                }
            } else {
                Reporter.b("Failed to find provider.");
                Reporter.b("Defaulting to no-operation MDCAdapter implementation.");
                nOPMDCAdapter = new NOPMDCAdapter();
            }
            a = nOPMDCAdapter;
        }
        return a;
    }
}
