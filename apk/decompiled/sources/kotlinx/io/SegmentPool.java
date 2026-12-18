package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/SegmentPool;", "", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SegmentPool {
    public static final Segment a = new Segment(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", Intrinsics.a(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numD0 = StringsKt.d0(property);
        if (numD0 != null && (iIntValue = numD0.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(Segment segment) {
        segment.getClass();
        if (segment.f != null || segment.g != null) {
            j.x("Failed requirement.");
            return;
        }
        SegmentCopyTracker segmentCopyTracker = segment.d;
        if (segmentCopyTracker != null && segmentCopyTracker.c()) {
            return;
        }
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        segment.b = 0;
        segment.e = true;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = f;
            Segment segment2 = (Segment) atomicReferenceArray.get(id);
            Segment segment3 = a;
            if (segment2 != segment3) {
                int i = segment2 != null ? segment2.c : 0;
                if (i < 65536) {
                    segment.f = segment2;
                    segment.c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, segment2, segment)) {
                        if (atomicReferenceArray.get(id) != segment2) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                segment.b = 0;
                segment.e = true;
                int i2 = c;
                int id2 = (int) (Thread.currentThread().getId() & (((long) i2) - 1));
                int i3 = 0;
                while (true) {
                    AtomicReferenceArray atomicReferenceArray2 = g;
                    Segment segment4 = (Segment) atomicReferenceArray2.get(id2);
                    if (segment4 != segment3) {
                        int i4 = (segment4 != null ? segment4.c : 0) + 8192;
                        if (i4 <= e) {
                            segment.f = segment4;
                            segment.c = i4;
                            while (!atomicReferenceArray2.compareAndSet(id2, segment4, segment)) {
                                if (atomicReferenceArray2.get(id2) != segment4) {
                                }
                            }
                            return;
                        }
                        if (i3 >= i2) {
                            return;
                        }
                        i3++;
                        id2 = (id2 + 1) & (i2 - 1);
                    }
                }
            }
        }
    }

    public static final Segment b() {
        AtomicReferenceArray atomicReferenceArray;
        Segment segment;
        Segment segment2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            segment = a;
            segment2 = (Segment) atomicReferenceArray.getAndSet(id, segment);
        } while (Intrinsics.a(segment2, segment));
        if (segment2 != null) {
            atomicReferenceArray.set(id, segment2.f);
            segment2.f = null;
            segment2.c = 0;
            return segment2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new Segment();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            Segment segment3 = (Segment) atomicReferenceArray2.getAndSet(id2, segment);
            if (!Intrinsics.a(segment3, segment)) {
                if (segment3 != null) {
                    atomicReferenceArray2.set(id2, segment3.f);
                    segment3.f = null;
                    segment3.c = 0;
                    return segment3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new Segment();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
