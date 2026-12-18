package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    public Object h;

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    public final Object next() {
        boolean zHasNext = hasNext();
        int i = this.g;
        if (!zHasNext) {
            StringBuilder sb = new StringBuilder(46);
            sb.append("Cannot advance the iterator beyond ");
            sb.append(i);
            throw new NoSuchElementException(sb.toString());
        }
        int i2 = i + 1;
        this.g = i2;
        if (i2 != 0) {
            if (i2 < 0) {
                throw new IllegalStateException();
            }
            throw null;
        }
        Object obj = this.f.get(0);
        Preconditions.f(obj);
        this.h = obj;
        if (obj instanceof DataBufferRef) {
            return obj;
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 44);
        sb2.append("DataBuffer reference of type ");
        sb2.append(strValueOf);
        sb2.append(" is not movable");
        throw new IllegalStateException(sb2.toString());
    }
}
