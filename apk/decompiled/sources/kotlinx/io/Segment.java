package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.yb;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/io/Segment;", "", "Companion", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Segment {
    public final byte[] a;
    public int b;
    public int c;
    public SegmentCopyTracker d;
    public boolean e;
    public Segment f;
    public Segment g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlinx/io/Segment$Companion;", "", "", "SIZE", "I", "SHARE_MINIMUM", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public Segment() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i) {
        return this.a[this.b + i];
    }

    public final Segment d() {
        Segment segment = this.f;
        Segment segment2 = this.g;
        if (segment2 != null) {
            segment2.getClass();
            segment2.f = this.f;
        }
        Segment segment3 = this.f;
        if (segment3 != null) {
            segment3.getClass();
            segment3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return segment;
    }

    public final void e(Segment segment) {
        segment.getClass();
        segment.g = this;
        segment.f = this.f;
        Segment segment2 = this.f;
        if (segment2 != null) {
            segment2.g = segment;
        }
        this.f = segment;
    }

    public final Segment f() {
        SegmentCopyTracker refCountingCopyTracker = this.d;
        if (refCountingCopyTracker == null) {
            Segment segment = SegmentPool.a;
            refCountingCopyTracker = new RefCountingCopyTracker();
            this.d = refCountingCopyTracker;
        }
        int i = this.b;
        int i2 = this.c;
        refCountingCopyTracker.a();
        return new Segment(this.a, i, i2, refCountingCopyTracker);
    }

    public final void g(Segment segment, int i) {
        segment.getClass();
        byte[] bArr = segment.a;
        if (!segment.e) {
            j.m("only owner can write");
            return;
        }
        if (segment.c + i > 8192) {
            SegmentCopyTracker segmentCopyTracker = segment.d;
            if (segmentCopyTracker != null ? segmentCopyTracker.b() : false) {
                yb.g();
                return;
            }
            int i2 = segment.c;
            int i3 = segment.b;
            if ((i2 + i) - i3 > 8192) {
                yb.g();
                return;
            } else {
                ArraysKt.q(bArr, bArr, 0, i3, i2, 2);
                segment.c -= segment.b;
                segment.b = 0;
            }
        }
        int i4 = segment.c;
        int i5 = this.b;
        ArraysKt.k(i4, i5, i5 + i, this.a, bArr);
        segment.c += i;
        this.b += i;
    }

    public Segment(byte[] bArr, int i, int i2, SegmentCopyTracker segmentCopyTracker) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = segmentCopyTracker;
        this.e = false;
    }
}
