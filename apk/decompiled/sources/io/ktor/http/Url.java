package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.ic;
import defpackage.j;
import defpackage.u0;
import defpackage.wa;
import io.ktor.http.Url;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00032\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/Url;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "Companion", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable(with = UrlSerializer.class)
@SourceDebugExtension
public final class Url implements java.io.Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public final String f;
    public final int g;
    public final Parameters h;
    public final String i;
    public final String j;
    public final boolean k;
    public final String l;
    public final Lazy m;
    public final URLProtocol n;
    public final URLProtocol o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/http/Url$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lio/ktor/http/Url;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<Url> serializer() {
            return UrlSerializer.a;
        }
    }

    public Url(URLProtocol uRLProtocol, String str, int i, ArrayList arrayList, Parameters parameters, String str2, String str3, String str4, boolean z, String str5) {
        str.getClass();
        parameters.getClass();
        str2.getClass();
        this.f = str;
        this.g = i;
        this.h = parameters;
        this.i = str3;
        this.j = str4;
        this.k = z;
        this.l = str5;
        if (i < 0 || i >= 65536) {
            j.v(wa.e(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        final int i2 = 1;
        this.m = LazyKt.b(new ic(arrayList, i2));
        this.n = uRLProtocol;
        this.o = uRLProtocol == null ? URLProtocol.h : uRLProtocol;
        this.p = LazyKt.b(new u0(arrayList, 14, this));
        final int i3 = 0;
        this.q = LazyKt.b(new Function0(this) { // from class: nd
            public final /* synthetic */ Url g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                Url url = this.g;
                switch (i4) {
                    case 0:
                        String str6 = url.l;
                        int iY = StringsKt.y(str6, '?', 0, 6) + 1;
                        if (iY == 0) {
                            return "";
                        }
                        int iY2 = StringsKt.y(str6, '#', iY, 4);
                        return iY2 == -1 ? str6.substring(iY) : str6.substring(iY, iY2);
                    case 1:
                        String str7 = url.l;
                        int iY3 = StringsKt.y(str7, '/', url.o.f.length() + 3, 4);
                        if (iY3 == -1) {
                            return "";
                        }
                        int iY4 = StringsKt.y(str7, '#', iY3, 4);
                        return iY4 == -1 ? str7.substring(iY3) : str7.substring(iY3, iY4);
                    case 2:
                        String str8 = url.l;
                        String str9 = url.i;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.o.f.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.e(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.l;
                        String str11 = url.j;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.y(str10, ':', url.o.f.length() + 3, 4) + 1, StringsKt.y(str10, '@', 0, 6));
                    default:
                        String str12 = url.l;
                        int iY5 = StringsKt.y(str12, '#', 0, 6) + 1;
                        return iY5 == 0 ? "" : str12.substring(iY5);
                }
            }
        });
        this.r = LazyKt.b(new Function0(this) { // from class: nd
            public final /* synthetic */ Url g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                Url url = this.g;
                switch (i4) {
                    case 0:
                        String str6 = url.l;
                        int iY = StringsKt.y(str6, '?', 0, 6) + 1;
                        if (iY == 0) {
                            return "";
                        }
                        int iY2 = StringsKt.y(str6, '#', iY, 4);
                        return iY2 == -1 ? str6.substring(iY) : str6.substring(iY, iY2);
                    case 1:
                        String str7 = url.l;
                        int iY3 = StringsKt.y(str7, '/', url.o.f.length() + 3, 4);
                        if (iY3 == -1) {
                            return "";
                        }
                        int iY4 = StringsKt.y(str7, '#', iY3, 4);
                        return iY4 == -1 ? str7.substring(iY3) : str7.substring(iY3, iY4);
                    case 2:
                        String str8 = url.l;
                        String str9 = url.i;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.o.f.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.e(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.l;
                        String str11 = url.j;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.y(str10, ':', url.o.f.length() + 3, 4) + 1, StringsKt.y(str10, '@', 0, 6));
                    default:
                        String str12 = url.l;
                        int iY5 = StringsKt.y(str12, '#', 0, 6) + 1;
                        return iY5 == 0 ? "" : str12.substring(iY5);
                }
            }
        });
        final int i4 = 2;
        this.s = LazyKt.b(new Function0(this) { // from class: nd
            public final /* synthetic */ Url g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                Url url = this.g;
                switch (i5) {
                    case 0:
                        String str6 = url.l;
                        int iY = StringsKt.y(str6, '?', 0, 6) + 1;
                        if (iY == 0) {
                            return "";
                        }
                        int iY2 = StringsKt.y(str6, '#', iY, 4);
                        return iY2 == -1 ? str6.substring(iY) : str6.substring(iY, iY2);
                    case 1:
                        String str7 = url.l;
                        int iY3 = StringsKt.y(str7, '/', url.o.f.length() + 3, 4);
                        if (iY3 == -1) {
                            return "";
                        }
                        int iY4 = StringsKt.y(str7, '#', iY3, 4);
                        return iY4 == -1 ? str7.substring(iY3) : str7.substring(iY3, iY4);
                    case 2:
                        String str8 = url.l;
                        String str9 = url.i;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.o.f.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.e(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.l;
                        String str11 = url.j;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.y(str10, ':', url.o.f.length() + 3, 4) + 1, StringsKt.y(str10, '@', 0, 6));
                    default:
                        String str12 = url.l;
                        int iY5 = StringsKt.y(str12, '#', 0, 6) + 1;
                        return iY5 == 0 ? "" : str12.substring(iY5);
                }
            }
        });
        final int i5 = 3;
        this.t = LazyKt.b(new Function0(this) { // from class: nd
            public final /* synthetic */ Url g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                Url url = this.g;
                switch (i6) {
                    case 0:
                        String str6 = url.l;
                        int iY = StringsKt.y(str6, '?', 0, 6) + 1;
                        if (iY == 0) {
                            return "";
                        }
                        int iY2 = StringsKt.y(str6, '#', iY, 4);
                        return iY2 == -1 ? str6.substring(iY) : str6.substring(iY, iY2);
                    case 1:
                        String str7 = url.l;
                        int iY3 = StringsKt.y(str7, '/', url.o.f.length() + 3, 4);
                        if (iY3 == -1) {
                            return "";
                        }
                        int iY4 = StringsKt.y(str7, '#', iY3, 4);
                        return iY4 == -1 ? str7.substring(iY3) : str7.substring(iY3, iY4);
                    case 2:
                        String str8 = url.l;
                        String str9 = url.i;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.o.f.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.e(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.l;
                        String str11 = url.j;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.y(str10, ':', url.o.f.length() + 3, 4) + 1, StringsKt.y(str10, '@', 0, 6));
                    default:
                        String str12 = url.l;
                        int iY5 = StringsKt.y(str12, '#', 0, 6) + 1;
                        return iY5 == 0 ? "" : str12.substring(iY5);
                }
            }
        });
        final int i6 = 4;
        this.u = LazyKt.b(new Function0(this) { // from class: nd
            public final /* synthetic */ Url g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                Url url = this.g;
                switch (i7) {
                    case 0:
                        String str6 = url.l;
                        int iY = StringsKt.y(str6, '?', 0, 6) + 1;
                        if (iY == 0) {
                            return "";
                        }
                        int iY2 = StringsKt.y(str6, '#', iY, 4);
                        return iY2 == -1 ? str6.substring(iY) : str6.substring(iY, iY2);
                    case 1:
                        String str7 = url.l;
                        int iY3 = StringsKt.y(str7, '/', url.o.f.length() + 3, 4);
                        if (iY3 == -1) {
                            return "";
                        }
                        int iY4 = StringsKt.y(str7, '#', iY3, 4);
                        return iY4 == -1 ? str7.substring(iY3) : str7.substring(iY3, iY4);
                    case 2:
                        String str8 = url.l;
                        String str9 = url.i;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        int length = url.o.f.length() + 3;
                        return str8.substring(length, StringsKt__StringsKt.e(str8, new char[]{':', '@'}, length, false));
                    case 3:
                        String str10 = url.l;
                        String str11 = url.j;
                        if (str11 == null) {
                            return null;
                        }
                        return str11.length() == 0 ? "" : str10.substring(StringsKt.y(str10, ':', url.o.f.length() + 3, 4) + 1, StringsKt.y(str10, '@', 0, 6));
                    default:
                        String str12 = url.l;
                        int iY5 = StringsKt.y(str12, '#', 0, 6) + 1;
                        return iY5 == 0 ? "" : str12.substring(iY5);
                }
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Url.class != obj.getClass()) {
            return false;
        }
        return this.l.equals(((Url) obj).l);
    }

    public final int hashCode() {
        return this.l.hashCode();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getL() {
        return this.l;
    }
}
