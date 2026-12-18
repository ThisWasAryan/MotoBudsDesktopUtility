package okhttp3.internal.authenticator;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.EOFException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/authenticator/JavaNetAuthenticator;", "Lokhttp3/Authenticator;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class JavaNetAuthenticator implements Authenticator {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static InetAddress b(Proxy proxy, HttpUrl httpUrl, Dns dns) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : WhenMappings.a[type.ordinal()]) == 1) {
            return (InetAddress) CollectionsKt.w(dns.a(httpUrl.d));
        }
        SocketAddress socketAddressAddress = proxy.address();
        socketAddressAddress.getClass();
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        address.getClass();
        return address;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x006a A[SYNTHETIC] */
    @Override // okhttp3.Authenticator
    public final Request a(Route route, Response response) {
        String str;
        List list;
        Request request;
        HttpUrl httpUrl;
        boolean z;
        Proxy proxy;
        Iterator it;
        Dns dns;
        Challenge challenge;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        String str2;
        String str3;
        Charset charsetForName;
        Dns dns2;
        Headers headers = response.k;
        int i = response.i;
        if (i != 401) {
            if (i != 407) {
                list = EmptyList.f;
            } else {
                str = "Proxy-Authenticate";
            }
            request = response.f;
            httpUrl = request.a;
            z = response.i == 407;
            if (route != null) {
                proxy = route.b;
            } else {
                proxy = Proxy.NO_PROXY;
            }
            it = list.iterator();
            while (true) {
                dns = null;
                if (it.hasNext()) {
                    return null;
                }
                challenge = (Challenge) it.next();
                if ("Basic".equalsIgnoreCase(challenge.a)) {
                    if (route != null && (dns2 = route.a.a) != null) {
                        dns = dns2;
                    }
                    if (z) {
                        SocketAddress socketAddressAddress = proxy.address();
                        socketAddressAddress.getClass();
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        try {
                            passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), b(proxy, httpUrl, dns), inetSocketAddress.getPort(), httpUrl.a, (String) challenge.b.get("realm"), challenge.a, new URL(httpUrl.h), java.net.Authenticator.RequestorType.PROXY);
                        } catch (MalformedURLException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        String str4 = httpUrl.d;
                        proxy.getClass();
                        try {
                            passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str4, b(proxy, httpUrl, dns), httpUrl.e, httpUrl.a, (String) challenge.b.get("realm"), challenge.a, new URL(httpUrl.h), java.net.Authenticator.RequestorType.SERVER);
                        } catch (MalformedURLException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                    if (passwordAuthenticationRequestPasswordAuthentication != null) {
                        if (z) {
                            str2 = "Proxy-Authorization";
                        } else {
                            str2 = "Authorization";
                        }
                        String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                        userName.getClass();
                        char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                        password.getClass();
                        String str5 = new String(password);
                        str3 = (String) challenge.b.get("charset");
                        if (str3 != null) {
                            try {
                                charsetForName = Charset.forName(str3);
                                charsetForName.getClass();
                            } catch (Exception unused) {
                                charsetForName = Charsets.d;
                            }
                        } else {
                            charsetForName = Charsets.d;
                        }
                        charsetForName.getClass();
                        byte[] bytes = (userName + ':' + str5).getBytes(charsetForName);
                        bytes.getClass();
                        String strConcat = "Basic ".concat(new ByteString(bytes).a());
                        Request.Builder builderA = request.a();
                        builderA.a(str2, strConcat);
                        return new Request(builderA);
                    }
                }
            }
        } else {
            str = "WWW-Authenticate";
        }
        String str6 = str;
        ByteString byteString = HttpHeaders.a;
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (str6.equalsIgnoreCase(headers.c(i2))) {
                Buffer buffer = new Buffer();
                buffer.E0(headers.g(i2));
                try {
                    HttpHeaders.b(buffer, arrayList);
                } catch (EOFException e3) {
                    Android10Platform android10Platform = Platform.a;
                    Platform.a.getClass();
                    Log.w("OkHttp", "Unable to parse challenge", e3);
                }
            }
        }
        list = arrayList;
        request = response.f;
        httpUrl = request.a;
        if (response.i == 407) {
        }
        if (route != null) {
            proxy = route.b;
        } else {
            proxy = Proxy.NO_PROXY;
        }
        it = list.iterator();
        while (true) {
            dns = null;
            if (it.hasNext()) {
                return null;
            }
            challenge = (Challenge) it.next();
            if ("Basic".equalsIgnoreCase(challenge.a)) {
                if (route != null) {
                    dns = dns2;
                }
                if (z) {
                    SocketAddress socketAddressAddress2 = proxy.address();
                    socketAddressAddress2.getClass();
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) socketAddressAddress2;
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress2.getHostName(), b(proxy, httpUrl, dns), inetSocketAddress2.getPort(), httpUrl.a, (String) challenge.b.get("realm"), challenge.a, new URL(httpUrl.h), java.net.Authenticator.RequestorType.PROXY);
                } else {
                    String str7 = httpUrl.d;
                    proxy.getClass();
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str7, b(proxy, httpUrl, dns), httpUrl.e, httpUrl.a, (String) challenge.b.get("realm"), challenge.a, new URL(httpUrl.h), java.net.Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    if (z) {
                        str2 = "Proxy-Authorization";
                    } else {
                        str2 = "Authorization";
                    }
                    String userName2 = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    userName2.getClass();
                    char[] password2 = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    password2.getClass();
                    String str8 = new String(password2);
                    str3 = (String) challenge.b.get("charset");
                    if (str3 != null) {
                        charsetForName = Charset.forName(str3);
                        charsetForName.getClass();
                    } else {
                        charsetForName = Charsets.d;
                    }
                    charsetForName.getClass();
                    byte[] bytes2 = (userName2 + ':' + str8).getBytes(charsetForName);
                    bytes2.getClass();
                    String strConcat2 = "Basic ".concat(new ByteString(bytes2).a());
                    Request.Builder builderA2 = request.a();
                    builderA2.a(str2, strConcat2);
                    return new Request(builderA2);
                }
            }
        }
    }
}
