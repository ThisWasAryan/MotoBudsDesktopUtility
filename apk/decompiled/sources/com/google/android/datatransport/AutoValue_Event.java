package com.google.android.datatransport;

import com.google.firebase.messaging.reporting.MessagingClientEventExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class AutoValue_Event<T> extends Event<T> {
    public final MessagingClientEventExtension a;
    public final ProductData b;

    public AutoValue_Event(MessagingClientEventExtension messagingClientEventExtension, ProductData productData) {
        this.a = messagingClientEventExtension;
        this.b = productData;
    }

    @Override // com.google.android.datatransport.Event
    public final Integer a() {
        return null;
    }

    @Override // com.google.android.datatransport.Event
    public final Object b() {
        return this.a;
    }

    @Override // com.google.android.datatransport.Event
    public final Priority c() {
        return Priority.f;
    }

    @Override // com.google.android.datatransport.Event
    public final ProductData d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Event) {
            Event event = (Event) obj;
            if (event.a() == null && this.a == event.b() && Priority.f.equals(event.c()) && this.b.equals(event.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ (((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ Priority.f.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + Priority.f + ", productData=" + this.b + "}";
    }
}
