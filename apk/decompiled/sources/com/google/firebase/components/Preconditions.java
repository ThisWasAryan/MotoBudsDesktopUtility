package com.google.firebase.components;

import defpackage.h9;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class Preconditions {
    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        h9.l(str);
    }
}
