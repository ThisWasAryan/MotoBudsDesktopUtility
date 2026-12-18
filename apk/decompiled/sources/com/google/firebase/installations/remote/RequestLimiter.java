package com.google.firebase.installations.remote;

import com.google.firebase.installations.Utils;
import com.google.firebase.installations.time.SystemClock;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class RequestLimiter {
    public final Utils a;
    public long b;
    public int c;

    public RequestLimiter() {
        if (SystemClock.a == null) {
            Pattern pattern = Utils.b;
            SystemClock.a = new SystemClock();
        }
        SystemClock systemClock = SystemClock.a;
        if (Utils.c == null) {
            Utils.c = new Utils(systemClock);
        }
        this.a = Utils.c;
    }

    public final synchronized boolean a() {
        return this.c == 0 || this.a.a.a() > this.b;
    }

    public final synchronized void b(int i) {
        long jMin;
        try {
            if ((i >= 200 && i < 300) || i == 401 || i == 404) {
                synchronized (this) {
                    this.c = 0;
                }
                return;
            }
            this.c++;
            synchronized (this) {
                if (i == 429 || (i >= 500 && i < 600)) {
                    double dPow = Math.pow(2.0d, this.c);
                    this.a.getClass();
                    jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
                } else {
                    jMin = 86400000;
                }
                this.b = this.a.a.a() + jMin;
            }
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }
}
