package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/PeekSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PeekSource implements Source {
    public final BufferedSource f;
    public final Buffer g;
    public Segment h;
    public int i;
    public boolean j;
    public long k;

    public PeekSource(BufferedSource bufferedSource) {
        this.f = bufferedSource;
        Buffer g = bufferedSource.getG();
        this.g = g;
        Segment segment = g.f;
        this.h = segment;
        this.i = segment != null ? segment.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long p1(okio.Buffer r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.j
            if (r3 != 0) goto L5f
            okio.Segment r3 = r8.h
            okio.Buffer r4 = r8.g
            if (r3 == 0) goto L27
            okio.Segment r5 = r4.f
            if (r3 != r5) goto L21
            int r3 = r8.i
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.j.m(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.k
            r2 = 1
            long r0 = r0 + r2
            okio.BufferedSource r2 = r8.f
            boolean r0 = r2.t(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            okio.Segment r0 = r8.h
            if (r0 != 0) goto L48
            okio.Segment r0 = r4.f
            if (r0 == 0) goto L48
            r8.h = r0
            int r0 = r0.b
            r8.i = r0
        L48:
            long r0 = r4.g
            long r2 = r8.k
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            okio.Buffer r2 = r8.g
            long r4 = r8.k
            r3 = r9
            r2.d(r3, r4, r6)
            long r9 = r8.k
            long r9 = r9 + r6
            r8.k = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            defpackage.j.m(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = defpackage.e3.f(r10, r8)
            defpackage.j.v(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.p1(okio.Buffer, long):long");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.getG();
    }
}
