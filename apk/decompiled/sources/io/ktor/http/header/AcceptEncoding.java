package io.ktor.http.header;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HeaderValueWithParameters;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/header/AcceptEncoding;", "Lio/ktor/http/HeaderValueWithParameters;", "Companion", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AcceptEncoding extends HeaderValueWithParameters {
    public final String c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/header/AcceptEncoding$Companion;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        new AcceptEncoding("gzip");
        new AcceptEncoding("compress");
        new AcceptEncoding("deflate");
        new AcceptEncoding("br");
        new AcceptEncoding("zstd");
        new AcceptEncoding("identity");
        new AcceptEncoding("*");
    }

    public AcceptEncoding(String str) {
        super(str, EmptyList.f);
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AcceptEncoding)) {
            return false;
        }
        AcceptEncoding acceptEncoding = (AcceptEncoding) obj;
        return StringsKt.w(this.c, acceptEncoding.c, true) && Intrinsics.a(this.b, acceptEncoding.b);
    }

    public final int hashCode() {
        String lowerCase = this.c.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return (this.b.hashCode() * 31) + lowerCase.hashCode();
    }
}
