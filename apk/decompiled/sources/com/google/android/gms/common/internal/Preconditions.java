package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public final class Preconditions {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        j.x(str);
    }

    public static void b(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            j.m(e3.m("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
        }
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            j.x("Given String is empty or null");
        }
    }

    public static void d(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            j.x(str2);
        }
    }

    public static void e() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            String name = looperMyLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                j.m("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static void f(Object obj) {
        if (obj != null) {
            return;
        }
        h9.l("null reference");
    }

    public static void g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        h9.l(str);
    }

    public static void h(String str, boolean z) {
        if (z) {
            return;
        }
        j.m(str);
    }
}
