package org.slf4j.helpers;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.Logger;
import org.slf4j.event.EventRecordingLogger;
import org.slf4j.event.Level;
import org.slf4j.event.LoggingEvent;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class SubstituteLogger implements Logger {
    public final String f;
    public volatile Logger g;
    public Boolean h;
    public Method i;
    public EventRecordingLogger j;
    public final Queue k;
    public final boolean l;

    public SubstituteLogger(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.f = str;
        this.k = linkedBlockingQueue;
        this.l = z;
    }

    @Override // org.slf4j.Logger
    public final boolean a() {
        return k().a();
    }

    @Override // org.slf4j.Logger
    public final boolean b() {
        return k().b();
    }

    @Override // org.slf4j.Logger
    public final boolean c() {
        return k().c();
    }

    @Override // org.slf4j.Logger
    public final boolean d() {
        return k().d();
    }

    @Override // org.slf4j.Logger
    public final boolean e() {
        return k().e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f.equals(((SubstituteLogger) obj).f);
    }

    @Override // org.slf4j.Logger
    public final boolean f(Level level) {
        return k().f(level);
    }

    @Override // org.slf4j.Logger
    public final void g(String str, Throwable th) {
        k().g(str, th);
    }

    @Override // org.slf4j.Logger
    public final String getName() {
        return this.f;
    }

    @Override // org.slf4j.Logger
    public final void h(String str) {
        k().h(str);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // org.slf4j.Logger
    public final void i(String str) {
        k().i(str);
    }

    @Override // org.slf4j.Logger
    public final void j(String str) {
        k().j(str);
    }

    public final Logger k() {
        if (this.g != null) {
            return this.g;
        }
        if (this.l) {
            return NOPLogger.f;
        }
        if (this.j == null) {
            Queue queue = this.k;
            EventRecordingLogger eventRecordingLogger = new EventRecordingLogger();
            eventRecordingLogger.g = this;
            eventRecordingLogger.f = this.f;
            eventRecordingLogger.h = queue;
            this.j = eventRecordingLogger;
        }
        return this.j;
    }

    public final boolean l() {
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.i = this.g.getClass().getMethod("log", LoggingEvent.class);
            this.h = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.h = Boolean.FALSE;
        }
        return this.h.booleanValue();
    }
}
