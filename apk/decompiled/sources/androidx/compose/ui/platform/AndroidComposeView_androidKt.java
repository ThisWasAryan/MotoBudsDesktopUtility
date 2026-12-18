package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidComposeView_androidKt {
    public static final Function1 a = null;

    public static final void a(float[] fArr, float f, float f2, float[] fArr2) {
        Matrix.d(fArr2);
        Matrix.f(fArr2, f, f2);
        c(fArr, fArr2);
    }

    public static final float b(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final void c(float[] fArr, float[] fArr2) {
        float fB = b(fArr2, 0, fArr, 0);
        float fB2 = b(fArr2, 0, fArr, 1);
        float fB3 = b(fArr2, 0, fArr, 2);
        float fB4 = b(fArr2, 0, fArr, 3);
        float fB5 = b(fArr2, 1, fArr, 0);
        float fB6 = b(fArr2, 1, fArr, 1);
        float fB7 = b(fArr2, 1, fArr, 2);
        float fB8 = b(fArr2, 1, fArr, 3);
        float fB9 = b(fArr2, 2, fArr, 0);
        float fB10 = b(fArr2, 2, fArr, 1);
        float fB11 = b(fArr2, 2, fArr, 2);
        float fB12 = b(fArr2, 2, fArr, 3);
        float fB13 = b(fArr2, 3, fArr, 0);
        float fB14 = b(fArr2, 3, fArr, 1);
        float fB15 = b(fArr2, 3, fArr, 2);
        float fB16 = b(fArr2, 3, fArr, 3);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }
}
