package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.t3;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00032\u00060\u0001j\u0002`\u0002:\u0002\u0004\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/http/Cookie;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "Companion", "$serializer", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class Cookie implements java.io.Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] p;
    public final String f;
    public final String g;
    public final CookieEncoding h;
    public final Integer i;
    public final GMTDate j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final Map o;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/http/Cookie$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/http/Cookie;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<Cookie> serializer() {
            return Cookie$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        p = new Lazy[]{null, null, LazyKt.a(lazyThreadSafetyMode, new t3(17)), null, null, null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new t3(18))};
    }

    public /* synthetic */ Cookie(int i, String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, Cookie$$serializer.a.getB());
            throw null;
        }
        this.f = str;
        this.g = str2;
        if ((i & 4) == 0) {
            this.h = CookieEncoding.g;
        } else {
            this.h = cookieEncoding;
        }
        if ((i & 8) == 0) {
            this.i = null;
        } else {
            this.i = num;
        }
        if ((i & 16) == 0) {
            this.j = null;
        } else {
            this.j = gMTDate;
        }
        if ((i & 32) == 0) {
            this.k = null;
        } else {
            this.k = str3;
        }
        if ((i & 64) == 0) {
            this.l = null;
        } else {
            this.l = str4;
        }
        if ((i & 128) == 0) {
            this.m = false;
        } else {
            this.m = z;
        }
        if ((i & 256) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i & 512) == 0) {
            this.o = EmptyMap.f;
        } else {
            this.o = map;
        }
    }

    public static Cookie a(Cookie cookie, String str, String str2, int i) {
        String str3 = cookie.f;
        String str4 = cookie.g;
        CookieEncoding cookieEncoding = cookie.h;
        Integer num = cookie.i;
        GMTDate gMTDate = cookie.j;
        if ((i & 32) != 0) {
            str = cookie.k;
        }
        String str5 = str;
        if ((i & 64) != 0) {
            str2 = cookie.l;
        }
        boolean z = cookie.m;
        boolean z2 = cookie.n;
        Map map = cookie.o;
        str3.getClass();
        str4.getClass();
        cookieEncoding.getClass();
        map.getClass();
        return new Cookie(str3, str4, cookieEncoding, num, gMTDate, str5, str2, z, z2, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return Intrinsics.a(this.f, cookie.f) && Intrinsics.a(this.g, cookie.g) && this.h == cookie.h && Intrinsics.a(this.i, cookie.i) && Intrinsics.a(this.j, cookie.j) && Intrinsics.a(this.k, cookie.k) && Intrinsics.a(this.l, cookie.l) && this.m == cookie.m && this.n == cookie.n && Intrinsics.a(this.o, cookie.o);
    }

    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + l.e(this.g, this.f.hashCode() * 31, 31)) * 31;
        Integer num = this.i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        GMTDate gMTDate = this.j;
        int iHashCode3 = (iHashCode2 + (gMTDate == null ? 0 : gMTDate.hashCode())) * 31;
        String str = this.k;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.l;
        return this.o.hashCode() + l.c(l.c((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.m), 31, this.n);
    }

    public final String toString() {
        return "Cookie(name=" + this.f + ", value=" + this.g + ", encoding=" + this.h + ", maxAge=" + this.i + ", expires=" + this.j + ", domain=" + this.k + ", path=" + this.l + ", secure=" + this.m + ", httpOnly=" + this.n + ", extensions=" + this.o + ')';
    }

    public Cookie(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map) {
        str.getClass();
        str2.getClass();
        cookieEncoding.getClass();
        this.f = str;
        this.g = str2;
        this.h = cookieEncoding;
        this.i = num;
        this.j = gMTDate;
        this.k = str3;
        this.l = str4;
        this.m = z;
        this.n = z2;
        this.o = map;
    }
}
