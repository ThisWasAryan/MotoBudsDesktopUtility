package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.j;
import defpackage.wa;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/URLBuilder;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class URLBuilder {
    public static final Url k = URLUtilsKt.a("http://localhost").b();
    public String a;
    public boolean b;
    public int c;
    public URLProtocol d;
    public String e;
    public String f;
    public String g;
    public List h;
    public ParametersBuilder i;
    public UrlDecodedParametersBuilder j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/http/URLBuilder$Companion;", "", "Lio/ktor/http/Url;", "originUrl", "Lio/ktor/http/Url;", "", "INITIAL_CAPACITY", "I", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public URLBuilder() throws CharacterCodingException {
        Parameters.b.getClass();
        EmptyParameters emptyParameters = Parameters.Companion.b;
        emptyParameters.getClass();
        this.a = "";
        this.b = false;
        this.c = 0;
        this.d = null;
        this.e = null;
        this.f = null;
        Set set = CodecsKt.a;
        Charset charset = Charsets.a;
        charset.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = "".length();
        Buffer buffer = new Buffer();
        EncodingKt.b(charsetEncoderNewEncoder, buffer, "", 0, length);
        CodecsKt.f(buffer, new c(11, sb));
        this.g = sb.toString();
        EmptyList emptyList = EmptyList.f;
        this.h = new ArrayList(CollectionsKt.o(emptyList, 10));
        ParametersBuilderImpl parametersBuilderImpl = new ParametersBuilderImpl();
        for (String str : emptyParameters.names()) {
            List<String> listB = emptyParameters.b(str);
            listB = listB == null ? emptyList : listB;
            String strE = CodecsKt.e(str, false);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(listB, 10));
            for (String str2 : listB) {
                str2.getClass();
                arrayList.add(CodecsKt.e(str2, true));
            }
            parametersBuilderImpl.c(strE, arrayList);
        }
        this.i = parametersBuilderImpl;
        this.j = new UrlDecodedParametersBuilder(parametersBuilderImpl);
    }

    public final void a() {
        if (this.a.length() <= 0 && !d().f.equals("file")) {
            Url url = k;
            this.a = url.f;
            if (this.d == null) {
                this.d = url.n;
            }
            if (this.c == 0) {
                e(url.g);
            }
        }
    }

    public final Url b() {
        a();
        URLProtocol uRLProtocol = this.d;
        String str = this.a;
        int i = this.c;
        List list = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.c((String) it.next()));
        }
        Parameters parametersA = UrlDecodedParametersBuilderKt.a(this.j.a);
        String strD = CodecsKt.d(this.g, 0, 0, 15);
        String str2 = this.e;
        String strC = str2 != null ? CodecsKt.c(str2) : null;
        String str3 = this.f;
        return new Url(uRLProtocol, str, i, arrayList, parametersA, strD, strC, str3 != null ? CodecsKt.c(str3) : null, this.b, c());
    }

    public final String c() {
        a();
        StringBuilder sb = new StringBuilder(256);
        URLBuilderKt.a(this, sb);
        return sb.toString();
    }

    public final URLProtocol d() {
        URLProtocol uRLProtocol = this.d;
        if (uRLProtocol != null) {
            return uRLProtocol;
        }
        URLProtocol uRLProtocol2 = URLProtocol.h;
        return URLProtocol.h;
    }

    public final void e(int i) {
        if (i < 0 || i >= 65536) {
            j.v(wa.e(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
        } else {
            this.c = i;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        URLBuilderKt.a(this, sb);
        return sb.toString();
    }
}
