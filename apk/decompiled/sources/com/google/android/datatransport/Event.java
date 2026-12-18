package com.google.android.datatransport;

import com.google.auto.value.AutoValue;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class Event<T> {
    public static Event e(MessagingClientEventExtension messagingClientEventExtension, ProductData productData) {
        return new AutoValue_Event(messagingClientEventExtension, productData);
    }

    public abstract Integer a();

    public abstract Object b();

    public abstract Priority c();

    public abstract ProductData d();
}
