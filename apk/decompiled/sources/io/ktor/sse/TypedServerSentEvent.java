package io.ktor.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/sse/TypedServerSentEvent;", "T", "Lio/ktor/sse/ServerSentEventMetadata;", "ktor-sse"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class TypedServerSentEvent<T> implements ServerSentEventMetadata<T> {
    public final Object a;
    public final String b;
    public final String c;
    public final Long d;
    public final String e;

    public TypedServerSentEvent(String str, String str2, String str3, Long l, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypedServerSentEvent)) {
            return false;
        }
        TypedServerSentEvent typedServerSentEvent = (TypedServerSentEvent) obj;
        return Intrinsics.a(this.a, typedServerSentEvent.a) && Intrinsics.a(this.b, typedServerSentEvent.b) && Intrinsics.a(this.c, typedServerSentEvent.c) && Intrinsics.a(this.d, typedServerSentEvent.d) && Intrinsics.a(this.e, typedServerSentEvent.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypedServerSentEvent(data=");
        sb.append(this.a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append(", id=");
        sb.append(this.c);
        sb.append(", retry=");
        sb.append(this.d);
        sb.append(", comments=");
        return l.o(sb, this.e, ')');
    }
}
