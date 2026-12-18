package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/PeekSource;", "Lkotlinx/io/RawSource;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PeekSource implements RawSource {
    public final Source f;
    public final Buffer g;
    public Segment h;
    public int i;
    public boolean j;
    public long k;

    public PeekSource(Source source) {
        this.f = source;
        Buffer h = source.getH();
        this.g = h;
        Segment segment = h.f;
        this.h = segment;
        this.i = segment != null ? segment.b : -1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.j = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // kotlinx.io.RawSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long w0(kotlinx.io.Buffer r12, long r13) {
        /*
            r11 = this;
            boolean r0 = r11.j
            r1 = 0
            if (r0 != 0) goto Lc0
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb4
            kotlinx.io.Segment r3 = r11.h
            kotlinx.io.Buffer r4 = r11.g
            if (r3 == 0) goto L24
            kotlinx.io.Segment r5 = r4.f
            if (r3 != r5) goto L1e
            int r3 = r11.i
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L1e
            goto L24
        L1e:
            java.lang.String r11 = "Peek source is invalid because upstream source was used"
            defpackage.j.m(r11)
            return r1
        L24:
            if (r0 != 0) goto L27
            return r1
        L27:
            long r5 = r11.k
            r7 = 1
            long r5 = r5 + r7
            kotlinx.io.Source r0 = r11.f
            boolean r0 = r0.t(r5)
            if (r0 != 0) goto L37
            r11 = -1
            return r11
        L37:
            kotlinx.io.Segment r0 = r11.h
            if (r0 != 0) goto L45
            kotlinx.io.Segment r0 = r4.f
            if (r0 == 0) goto L45
            r11.h = r0
            int r0 = r0.b
            r11.i = r0
        L45:
            long r5 = r4.h
            long r7 = r11.k
            long r5 = r5 - r7
            long r13 = java.lang.Math.min(r13, r5)
            long r7 = r11.k
            long r9 = r7 + r13
            long r5 = r4.h
            kotlinx.io._UtilKt.a(r5, r7, r9)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L5c
            goto Lae
        L5c:
            long r9 = r9 - r7
            long r5 = r12.h
            long r5 = r5 + r9
            r12.h = r5
            kotlinx.io.Segment r0 = r4.f
        L64:
            r0.getClass()
            int r3 = r0.c
            int r4 = r0.b
            int r3 = r3 - r4
            long r3 = (long) r3
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 < 0) goto L75
            long r7 = r7 - r3
            kotlinx.io.Segment r0 = r0.f
            goto L64
        L75:
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 <= 0) goto Lae
            r0.getClass()
            kotlinx.io.Segment r3 = r0.f()
            int r4 = r3.b
            int r5 = (int) r7
            int r4 = r4 + r5
            r3.b = r4
            int r5 = (int) r9
            int r4 = r4 + r5
            int r5 = r3.c
            int r4 = java.lang.Math.min(r4, r5)
            r3.c = r4
            kotlinx.io.Segment r4 = r12.f
            if (r4 != 0) goto L99
            r12.f = r3
            r12.g = r3
            goto La3
        L99:
            kotlinx.io.Segment r4 = r12.g
            r4.getClass()
            r4.e(r3)
            r12.g = r3
        La3:
            int r4 = r3.c
            int r3 = r3.b
            int r4 = r4 - r3
            long r3 = (long) r4
            long r9 = r9 - r3
            kotlinx.io.Segment r0 = r0.f
            r7 = r1
            goto L75
        Lae:
            long r0 = r11.k
            long r0 = r0 + r13
            r11.k = r0
            return r13
        Lb4:
            java.lang.String r11 = "byteCount ("
            java.lang.String r12 = ") < 0"
            java.lang.String r11 = defpackage.wa.f(r13, r11, r12)
            defpackage.j.v(r11)
            return r1
        Lc0:
            java.lang.String r11 = "Source is closed."
            defpackage.j.m(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.io.PeekSource.w0(kotlinx.io.Buffer, long):long");
    }
}
