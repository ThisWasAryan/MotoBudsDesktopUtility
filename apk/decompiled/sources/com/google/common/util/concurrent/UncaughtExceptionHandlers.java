package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class UncaughtExceptionHandlers {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public static final class Exiter implements Thread.UncaughtExceptionHandler {
        public static final Logger a = Logger.getLogger(Exiter.class.getName());

        /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Thread.UncaughtExceptionHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void uncaughtException(java.lang.Thread r7, java.lang.Throwable r8) {
            /*
                r6 = this;
                r6 = 0
                java.util.logging.Logger r0 = com.google.common.util.concurrent.UncaughtExceptionHandlers.Exiter.a     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                java.util.logging.Level r1 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                java.util.Locale r2 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                java.lang.String r3 = "Caught an exception in %s.  Shutting down."
                r4 = 1
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                r5 = 0
                r4[r5] = r7     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                java.lang.String r7 = java.lang.String.format(r2, r3, r4)     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                r0.log(r1, r7, r8)     // Catch: java.lang.Throwable -> L17 java.lang.Throwable -> L2b
                throw r6
            L17:
                r7 = move-exception
                java.io.PrintStream r0 = java.lang.System.err     // Catch: java.lang.Throwable -> L2b
                java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2b
                r0.println(r8)     // Catch: java.lang.Throwable -> L2b
                java.io.PrintStream r8 = java.lang.System.err     // Catch: java.lang.Throwable -> L2b
                java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L2b
                r8.println(r7)     // Catch: java.lang.Throwable -> L2b
                throw r6
            L2b:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.UncaughtExceptionHandlers.Exiter.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
        }
    }
}
