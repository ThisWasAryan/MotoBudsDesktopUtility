package kotlin.ranges;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/ranges/LongProgressionIterator;", "Lkotlin/collections/LongIterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LongProgressionIterator extends LongIterator {
    public final long f;
    public final long g;
    public boolean h;
    public long i;

    public LongProgressionIterator(long j, long j2, long j3) {
        this.f = j3;
        this.g = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.h = z;
        this.i = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h;
    }

    @Override // kotlin.collections.LongIterator
    public final long nextLong() {
        long j = this.i;
        if (j != this.g) {
            this.i = this.f + j;
            return j;
        }
        if (this.h) {
            this.h = false;
            return j;
        }
        y5.n();
        return 0L;
    }
}
