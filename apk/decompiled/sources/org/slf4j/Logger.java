package org.slf4j;

import defpackage.y5;
import org.slf4j.event.Level;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public interface Logger {
    boolean a();

    boolean b();

    boolean c();

    boolean d();

    boolean e();

    default boolean f(Level level) {
        int i = level.f;
        if (i == 0) {
            return e();
        }
        if (i == 10) {
            return b();
        }
        if (i == 20) {
            return d();
        }
        if (i == 30) {
            return a();
        }
        if (i == 40) {
            return c();
        }
        y5.o(level, "] not recognized.", "Level [");
        return false;
    }

    void g(String str, Throwable th);

    String getName();

    void h(String str);

    void i(String str);

    void j(String str);
}
