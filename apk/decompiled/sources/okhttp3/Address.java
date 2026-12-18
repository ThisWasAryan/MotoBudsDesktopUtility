package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.EOFException;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/Address;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class Address {
    public final Dns a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final CertificatePinner e;
    public final Authenticator f;
    public final ProxySelector g;
    public final HttpUrl h;
    public final List i;
    public final List j;

    public Address(String str, int i, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, Authenticator authenticator, List list, List list2, ProxySelector proxySelector) throws EOFException {
        str.getClass();
        dns.getClass();
        socketFactory.getClass();
        authenticator.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = dns;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = certificatePinner;
        this.f = authenticator;
        this.g = proxySelector;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            builder.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                j.x("unexpected scheme: ".concat(str2));
                throw null;
            }
            builder.a = "https";
        }
        String strB = _HostnamesCommonKt.b(_UrlKt.c(str, 0, 0, 7));
        if (strB == null) {
            j.x("unexpected host: ".concat(str));
            throw null;
        }
        builder.d = strB;
        if (1 > i || i >= 65536) {
            j.v(wa.e(i, "unexpected port: "));
            throw null;
        }
        builder.e = i;
        this.h = builder.a();
        this.i = _UtilJvmKt.j(list);
        this.j = _UtilJvmKt.j(list2);
    }

    public final boolean a(Address address) {
        address.getClass();
        return Intrinsics.a(this.a, address.a) && Intrinsics.a(this.f, address.f) && Intrinsics.a(this.i, address.i) && Intrinsics.a(this.j, address.j) && Intrinsics.a(this.g, address.g) && Intrinsics.a(this.c, address.c) && Intrinsics.a(this.d, address.d) && Intrinsics.a(this.e, address.e) && this.h.e == address.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return Intrinsics.a(this.h, address.h) && a(address);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + l.f(this.j, l.f(this.i, (this.f.hashCode() + ((this.a.hashCode() + l.e(this.h.h, 527, 31)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        HttpUrl httpUrl = this.h;
        sb.append(httpUrl.d);
        sb.append(':');
        sb.append(httpUrl.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
