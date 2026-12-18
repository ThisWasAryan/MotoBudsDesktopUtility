package kotlin.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lkotlin/text/DelimitedRangesSequence;", "Lkotlin/sequences/Sequence;", "Lkotlin/ranges/IntRange;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class DelimitedRangesSequence implements Sequence<IntRange> {
    public final CharSequence a;
    public final int b;
    public final Function2 c;

    /* JADX INFO: renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"kotlin/text/DelimitedRangesSequence$iterator$1", "", "Lkotlin/ranges/IntRange;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 implements Iterator<IntRange>, KMappedMarker {
        public int f = -1;
        public int g;
        public int h;
        public IntRange i;
        public int j;

        public AnonymousClass1() {
            int iC = RangesKt.c(0, 0, DelimitedRangesSequence.this.a.length());
            this.g = iC;
            this.h = iC;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001c  */
        /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x006f  */
        public final void a() {
            Pair pair;
            DelimitedRangesSequence delimitedRangesSequence = DelimitedRangesSequence.this;
            CharSequence charSequence = delimitedRangesSequence.a;
            int i = this.h;
            if (i < 0) {
                this.f = 0;
                this.i = null;
                return;
            }
            int i2 = delimitedRangesSequence.b;
            if (i2 > 0) {
                int i3 = this.j + 1;
                this.j = i3;
                if (i3 >= i2) {
                    this.i = new IntRange(this.g, StringsKt.x(charSequence), 1);
                    this.h = -1;
                } else if (i > charSequence.length() && (pair = (Pair) delimitedRangesSequence.c.invoke(charSequence, Integer.valueOf(this.h))) != null) {
                    int iIntValue = ((Number) pair.f).intValue();
                    int iIntValue2 = ((Number) pair.g).intValue();
                    this.i = RangesKt.i(this.g, iIntValue);
                    int i4 = iIntValue + iIntValue2;
                    this.g = i4;
                    this.h = i4 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.i = new IntRange(this.g, StringsKt.x(charSequence), 1);
                    this.h = -1;
                }
            } else if (i > charSequence.length()) {
                this.i = new IntRange(this.g, StringsKt.x(charSequence), 1);
                this.h = -1;
            } else {
                int iIntValue3 = ((Number) pair.f).intValue();
                int iIntValue4 = ((Number) pair.g).intValue();
                this.i = RangesKt.i(this.g, iIntValue3);
                int i5 = iIntValue3 + iIntValue4;
                this.g = i5;
                this.h = i5 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f == -1) {
                a();
            }
            return this.f == 1;
        }

        @Override // java.util.Iterator
        public final IntRange next() {
            if (this.f == -1) {
                a();
            }
            if (this.f == 0) {
                y5.n();
                return null;
            }
            IntRange intRange = this.i;
            intRange.getClass();
            this.i = null;
            this.f = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public DelimitedRangesSequence(CharSequence charSequence, int i, Function2 function2) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = function2;
    }

    @Override // kotlin.sequences.Sequence
    /* JADX INFO: renamed from: iterator */
    public final Iterator getA() {
        return new AnonymousClass1();
    }
}
