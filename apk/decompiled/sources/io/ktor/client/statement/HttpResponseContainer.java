package io.ktor.client.statement;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/statement/HttpResponseContainer;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class HttpResponseContainer {
    public final TypeInfo a;
    public final Object b;

    public HttpResponseContainer(TypeInfo typeInfo, Object obj) {
        typeInfo.getClass();
        obj.getClass();
        this.a = typeInfo;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponseContainer)) {
            return false;
        }
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) obj;
        return Intrinsics.a(this.a, httpResponseContainer.a) && Intrinsics.a(this.b, httpResponseContainer.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.a + ", response=" + this.b + ')';
    }
}
