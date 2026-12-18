package coil3.svg;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.decode.Decoder;
import coil3.decode.ImageSource;
import coil3.request.Options;
import defpackage.qa;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterruptibleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/svg/SvgDecoder;", "Lcoil3/decode/Decoder;", "Factory", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SvgDecoder implements Decoder {
    public final ImageSource a;
    public final Options b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/svg/SvgDecoder$Factory;", "Lcoil3/decode/Decoder$Factory;", "coil-svg_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Factory implements Decoder.Factory {
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
        
            if (r2 != (-1)) goto L23;
         */
        @Override // coil3.decode.Decoder.Factory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final coil3.decode.Decoder a(coil3.fetch.SourceFetchResult r12, coil3.request.Options r13) {
            /*
                r11 = this;
                java.lang.String r11 = r12.b
                coil3.decode.ImageSource r12 = r12.a
                java.lang.String r0 = "image/svg+xml"
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r0)
                if (r11 != 0) goto L54
                okio.BufferedSource r0 = r12.I1()
                okio.ByteString r11 = coil3.svg.DecodeUtilsKt.b
                r1 = 0
                boolean r11 = r0.P0(r1, r11)
                r6 = 0
                if (r11 == 0) goto L53
                okio.ByteString r11 = coil3.svg.DecodeUtilsKt.a
                byte[] r3 = r11.f
                int r4 = r3.length
                if (r4 <= 0) goto L4e
                r4 = 0
                r4 = r3[r4]
                int r3 = r3.length
                long r7 = (long) r3
                r9 = 1024(0x400, double:5.06E-321)
                long r9 = r9 - r7
                r2 = r1
            L2b:
                int r1 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                r7 = -1
                if (r1 >= 0) goto L48
                r1 = r4
                r4 = r9
                long r2 = r0.o0(r1, r2, r4)
                int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r9 == 0) goto L49
                boolean r9 = r0.P0(r2, r11)
                if (r9 == 0) goto L42
                goto L49
            L42:
                r7 = 1
                long r2 = r2 + r7
                r9 = r4
                r4 = r1
                goto L2b
            L48:
                r2 = r7
            L49:
                int r11 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r11 == 0) goto L53
                goto L54
            L4e:
                java.lang.String r11 = "bytes is empty"
                defpackage.j.x(r11)
            L53:
                return r6
            L54:
                coil3.svg.SvgDecoder r11 = new coil3.svg.SvgDecoder
                r11.<init>(r12, r13)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: coil3.svg.SvgDecoder.Factory.a(coil3.fetch.SourceFetchResult, coil3.request.Options):coil3.decode.Decoder");
        }
    }

    public SvgDecoder(ImageSource imageSource, Options options) {
        this.a = imageSource;
        this.b = options;
    }

    @Override // coil3.decode.Decoder
    public final Object a(Continuation continuation) {
        return InterruptibleKt.a(EmptyCoroutineContext.f, new qa(15, this), (ContinuationImpl) continuation);
    }
}
