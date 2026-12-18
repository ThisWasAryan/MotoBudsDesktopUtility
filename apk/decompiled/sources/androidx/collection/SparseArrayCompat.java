package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/collection/SparseArrayCompat;", "E", "", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class SparseArrayCompat<E> implements Cloneable {
    public /* synthetic */ boolean f;
    public /* synthetic */ int[] g;
    public /* synthetic */ Object[] h;
    public /* synthetic */ int i;

    public SparseArrayCompat(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.g = new int[i5];
        this.h = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SparseArrayCompat clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) objClone;
        sparseArrayCompat.g = (int[]) this.g.clone();
        sparseArrayCompat.h = (Object[]) this.h.clone();
        return sparseArrayCompat;
    }

    public final Object b(int i) {
        Object obj;
        int iA = ContainerHelpersKt.a(this.i, i, this.g);
        if (iA < 0 || (obj = this.h[iA]) == SparseArrayCompatKt.a) {
            return null;
        }
        return obj;
    }

    public final int c(int i) {
        if (this.f) {
            SparseArrayCompatKt.a(this);
        }
        return this.g[i];
    }

    public final void d(int i, Object obj) {
        int iA = ContainerHelpersKt.a(this.i, i, this.g);
        if (iA >= 0) {
            this.h[iA] = obj;
            return;
        }
        int i2 = ~iA;
        int i3 = this.i;
        if (i2 < i3) {
            Object[] objArr = this.h;
            if (objArr[i2] == SparseArrayCompatKt.a) {
                this.g[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f && i3 >= this.g.length) {
            SparseArrayCompatKt.a(this);
            i2 = ~ContainerHelpersKt.a(this.i, i, this.g);
        }
        int i4 = this.i;
        if (i4 >= this.g.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.g = Arrays.copyOf(this.g, i8);
            this.h = Arrays.copyOf(this.h, i8);
        }
        int i9 = this.i;
        if (i9 - i2 != 0) {
            int[] iArr = this.g;
            int i10 = i2 + 1;
            ArraysKt.l(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.h;
            ArraysKt.m(i10, i2, this.i, objArr2, objArr2);
        }
        this.g[i2] = i;
        this.h[i2] = obj;
        this.i++;
    }

    public final int f() {
        if (this.f) {
            SparseArrayCompatKt.a(this);
        }
        return this.i;
    }

    public final Object h(int i) {
        if (this.f) {
            SparseArrayCompatKt.a(this);
        }
        Object[] objArr = this.h;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objH = h(i2);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
