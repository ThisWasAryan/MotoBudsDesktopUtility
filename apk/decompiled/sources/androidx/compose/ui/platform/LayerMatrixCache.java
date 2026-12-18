package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/LayerMatrixCache;", "T", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayerMatrixCache<T> {
    public final Function2 a;
    public Matrix b;
    public Matrix c;
    public float[] d;
    public float[] e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public LayerMatrixCache(Function2 function2) {
        this.a = function2;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.e;
        if (fArrA == null) {
            fArrA = androidx.compose.ui.graphics.Matrix.a();
            this.e = fArrA;
        }
        if (this.g) {
            this.h = InvertMatrixKt.a(b(obj), fArrA);
            this.g = false;
        }
        if (this.h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.d;
        if (fArrA == null) {
            fArrA = androidx.compose.ui.graphics.Matrix.a();
            this.d = fArrA;
        }
        if (!this.f) {
            return fArrA;
        }
        Matrix matrix = this.b;
        if (matrix == null) {
            matrix = new Matrix();
            this.b = matrix;
        }
        this.a.invoke(obj, matrix);
        Matrix matrix2 = this.c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AndroidMatrixConversions_androidKt.b(matrix, fArrA);
            this.b = matrix2;
            this.c = matrix;
        }
        this.f = false;
        return fArrA;
    }

    public final void c() {
        this.f = true;
        this.g = true;
    }
}
