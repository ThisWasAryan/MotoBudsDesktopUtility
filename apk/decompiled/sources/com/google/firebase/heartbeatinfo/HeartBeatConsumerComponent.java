package com.google.firebase.heartbeatinfo;

import com.google.firebase.components.Component;
import defpackage.f4;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class HeartBeatConsumerComponent {

    /* JADX INFO: renamed from: com.google.firebase.heartbeatinfo.HeartBeatConsumerComponent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements HeartBeatConsumer {
    }

    public static Component a() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        Component.Builder builder = new Component.Builder(HeartBeatConsumer.class, new Class[0]);
        builder.e = 1;
        builder.f = new f4(0, anonymousClass1);
        return builder.b();
    }
}
