package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.FloatIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/jvm/internal/ArrayFloatIterator;", "Lkotlin/collections/FloatIterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class ArrayFloatIterator extends FloatIterator {
    public final float[] f;
    public int g;

    public ArrayFloatIterator(float[] fArr) {
        fArr.getClass();
        this.f = fArr;
    }

    @Override // kotlin.collections.FloatIterator
    public final float a() {
        try {
            float[] fArr = this.f;
            int i = this.g;
            this.g = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.g--;
            j.z(e.getMessage());
            return 0.0f;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f.length;
    }
}
