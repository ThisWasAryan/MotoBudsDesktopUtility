package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lio/ktor/http/ContentType;", "Lio/ktor/http/HeaderValueWithParameters;", "Companion", "Application", "Audio", "Image", "Message", "MultiPart", "Text", "Video", "Font", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentType extends HeaderValueWithParameters {
    public static final ContentType e = new ContentType("*", EmptyList.f, "*");
    public final String c;
    public final String d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Application;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Application {
        public static final ContentType a;
        public static final ContentType b;

        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("application", emptyList, "*");
            new ContentType("application", emptyList, "atom+xml");
            new ContentType("application", emptyList, "cbor");
            a = new ContentType("application", emptyList, "json");
            new ContentType("application", emptyList, "hal+json");
            new ContentType("application", emptyList, "javascript");
            b = new ContentType("application", emptyList, "octet-stream");
            new ContentType("application", emptyList, "rss+xml");
            new ContentType("application", emptyList, "soap+xml");
            new ContentType("application", emptyList, "xml");
            new ContentType("application", emptyList, "xml-dtd");
            new ContentType("application", emptyList, "yaml");
            new ContentType("application", emptyList, "zip");
            new ContentType("application", emptyList, "gzip");
            new ContentType("application", emptyList, "x-www-form-urlencoded");
            new ContentType("application", emptyList, "pdf");
            new ContentType("application", emptyList, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            new ContentType("application", emptyList, "vnd.openxmlformats-officedocument.wordprocessingml.document");
            new ContentType("application", emptyList, "vnd.openxmlformats-officedocument.presentationml.presentation");
            new ContentType("application", emptyList, "protobuf");
            new ContentType("application", emptyList, "wasm");
            new ContentType("application", emptyList, "problem+json");
            new ContentType("application", emptyList, "problem+xml");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Audio;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Audio {
        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("audio", emptyList, "*");
            new ContentType("audio", emptyList, "mp4");
            new ContentType("audio", emptyList, "mpeg");
            new ContentType("audio", emptyList, "ogg");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Companion;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static ContentType a(String str) throws BadContentTypeFormatException {
            str.getClass();
            if (StringsKt.B(str)) {
                return ContentType.e;
            }
            HeaderValue headerValue = (HeaderValue) CollectionsKt.E(HttpHeaderValueParserKt.a(str));
            String str2 = headerValue.a;
            List list = headerValue.b;
            int iY = StringsKt.y(str2, '/', 0, 6);
            if (iY == -1) {
                if (Intrinsics.a(StringsKt.f0(str2).toString(), "*")) {
                    return ContentType.e;
                }
                throw new BadContentTypeFormatException(str);
            }
            String string = StringsKt.f0(StringsKt.a0(iY, str2)).toString();
            if (string.length() == 0) {
                throw new BadContentTypeFormatException(str);
            }
            String string2 = StringsKt.f0(str2.substring(iY + 1)).toString();
            if (StringsKt.n(string, ' ') || StringsKt.n(string2, ' ')) {
                throw new BadContentTypeFormatException(str);
            }
            if (string2.length() == 0 || StringsKt.n(string2, '/')) {
                throw new BadContentTypeFormatException(str);
            }
            return new ContentType(string, list, string2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Font;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Font {
        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("font", emptyList, "*");
            new ContentType("font", emptyList, "collection");
            new ContentType("font", emptyList, "otf");
            new ContentType("font", emptyList, "sfnt");
            new ContentType("font", emptyList, "ttf");
            new ContentType("font", emptyList, "woff");
            new ContentType("font", emptyList, "woff2");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Image;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Image {
        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("image", emptyList, "*");
            new ContentType("image", emptyList, "apng");
            new ContentType("image", emptyList, "avif");
            new ContentType("image", emptyList, "bmp");
            new ContentType("image", emptyList, "gif");
            new ContentType("image", emptyList, "heic");
            new ContentType("image", emptyList, "heif");
            new ContentType("image", emptyList, "jpeg");
            new ContentType("image", emptyList, "jxl");
            new ContentType("image", emptyList, "png");
            new ContentType("image", emptyList, "svg+xml");
            new ContentType("image", emptyList, "tiff");
            new ContentType("image", emptyList, "webp");
            new ContentType("image", emptyList, "x-icon");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Message;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Message {
        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("message", emptyList, "*");
            new ContentType("message", emptyList, "http");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$MultiPart;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class MultiPart {
        public static final ContentType a;

        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("multipart", emptyList, "*");
            new ContentType("multipart", emptyList, "mixed");
            new ContentType("multipart", emptyList, "alternative");
            new ContentType("multipart", emptyList, "related");
            a = new ContentType("multipart", emptyList, "form-data");
            new ContentType("multipart", emptyList, "signed");
            new ContentType("multipart", emptyList, "encrypted");
            new ContentType("multipart", emptyList, "byteranges");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Text;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Text {
        public static final ContentType a;
        public static final ContentType b;

        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("text", emptyList, "*");
            a = new ContentType("text", emptyList, "plain");
            new ContentType("text", emptyList, "css");
            new ContentType("text", emptyList, "csv");
            new ContentType("text", emptyList, "html");
            new ContentType("text", emptyList, "javascript");
            new ContentType("text", emptyList, "vcard");
            new ContentType("text", emptyList, "xml");
            b = new ContentType("text", emptyList, "event-stream");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/ContentType$Video;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Video {
        static {
            EmptyList emptyList = EmptyList.f;
            new ContentType("video", emptyList, "*");
            new ContentType("video", emptyList, "mpeg");
            new ContentType("video", emptyList, "mp4");
            new ContentType("video", emptyList, "ogg");
            new ContentType("video", emptyList, "quicktime");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentType(String str, List list, String str2) {
        super(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.c = str;
        this.d = str2;
    }

    public final boolean b(ContentType contentType) {
        boolean zW;
        contentType.getClass();
        String str = contentType.d;
        String str2 = contentType.c;
        if (!Intrinsics.a(str2, "*") && !StringsKt.w(str2, this.c, true)) {
            return false;
        }
        if (!Intrinsics.a(str, "*") && !StringsKt.w(str, this.d, true)) {
            return false;
        }
        for (HeaderValueParam headerValueParam : contentType.b) {
            String str3 = headerValueParam.a;
            String str4 = headerValueParam.b;
            if (!Intrinsics.a(str3, "*")) {
                String strA = a(str3);
                zW = Intrinsics.a(str4, "*") ? strA != null : StringsKt.w(strA, str4, true);
            } else if (!Intrinsics.a(str4, "*")) {
                List list = this.b;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.w(((HeaderValueParam) it.next()).b, str4, true)) {
                            }
                        }
                    }
                }
            }
            if (!zW) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (kotlin.text.StringsKt.w(r1.b, r7, true) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.ktor.http.ContentType c(java.lang.String r7) {
        /*
            r6 = this;
            java.util.List r0 = r6.b
            int r1 = r0.size()
            java.lang.String r2 = "charset"
            if (r1 == 0) goto L4d
            r3 = 1
            if (r1 == r3) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            goto L4d
        L14:
            java.util.Iterator r1 = r0.iterator()
        L18:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r1.next()
            io.ktor.http.HeaderValueParam r4 = (io.ktor.http.HeaderValueParam) r4
            java.lang.String r5 = r4.a
            boolean r5 = kotlin.text.StringsKt.w(r5, r2, r3)
            if (r5 == 0) goto L18
            java.lang.String r4 = r4.b
            boolean r4 = kotlin.text.StringsKt.w(r4, r7, r3)
            if (r4 == 0) goto L18
            goto L4c
        L35:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            io.ktor.http.HeaderValueParam r1 = (io.ktor.http.HeaderValueParam) r1
            java.lang.String r4 = r1.a
            boolean r4 = kotlin.text.StringsKt.w(r4, r2, r3)
            if (r4 == 0) goto L4d
            java.lang.String r1 = r1.b
            boolean r1 = kotlin.text.StringsKt.w(r1, r7, r3)
            if (r1 == 0) goto L4d
        L4c:
            return r6
        L4d:
            io.ktor.http.ContentType r1 = new io.ktor.http.ContentType
            io.ktor.http.HeaderValueParam r3 = new io.ktor.http.HeaderValueParam
            r3.<init>(r2, r7)
            java.util.ArrayList r7 = kotlin.collections.CollectionsKt.O(r3, r0)
            java.lang.String r0 = r6.c
            java.lang.String r2 = r6.d
            java.lang.String r6 = r6.a
            r1.<init>(r0, r2, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.ContentType.c(java.lang.String):io.ktor.http.ContentType");
    }

    public final ContentType d() {
        if (this.b.isEmpty()) {
            return this;
        }
        String str = this.d;
        return new ContentType(this.c, EmptyList.f, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ContentType)) {
            return false;
        }
        ContentType contentType = (ContentType) obj;
        return StringsKt.w(this.c, contentType.c, true) && StringsKt.w(this.d, contentType.d, true) && Intrinsics.a(this.b, contentType.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    public ContentType(String str, String str2, String str3, ArrayList arrayList) {
        super(str3, arrayList);
        this.c = str;
        this.d = str2;
    }
}
