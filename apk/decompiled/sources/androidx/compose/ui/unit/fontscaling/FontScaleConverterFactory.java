package androidx.compose.ui.unit.fontscaling;

import androidx.annotation.RestrictTo;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayCompatKt;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory;", "", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class FontScaleConverterFactory {
    public static volatile SparseArrayCompat a = new SparseArrayCompat(0);
    public static final Object[] b;
    public static final float c;

    static {
        Object[] objArr = new Object[0];
        b = objArr;
        c = 1.05f;
        synchronized (objArr) {
            a.d(115, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            a.d(130, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            a.d(150, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            a.d(180, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            a.d(200, new FontScaleConverterTable(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        float fC = (a.c(0) / 100.0f) - 0.02f;
        c = fC;
        if (fC > 1.0f) {
            return;
        }
        j.m("You should only apply non-linear scaling to font scales > 1");
    }

    public static FontScaleConverter a(float f) {
        if (f < c) {
            return null;
        }
        int i = (int) (f * 100.0f);
        FontScaleConverter fontScaleConverter = (FontScaleConverter) a.b(i);
        if (fontScaleConverter != null) {
            return fontScaleConverter;
        }
        SparseArrayCompat sparseArrayCompat = a;
        if (sparseArrayCompat.f) {
            SparseArrayCompatKt.a(sparseArrayCompat);
        }
        int iA = ContainerHelpersKt.a(sparseArrayCompat.i, i, sparseArrayCompat.g);
        if (iA >= 0) {
            return (FontScaleConverter) a.h(iA);
        }
        int i2 = -(iA + 1);
        int i3 = i2 - 1;
        if (i3 < 0 || i2 >= a.f()) {
            FontScaleConverterTable fontScaleConverterTable = new FontScaleConverterTable(new float[]{1.0f}, new float[]{f});
            b(f, fontScaleConverterTable);
            return fontScaleConverterTable;
        }
        float fC = a.c(i3) / 100.0f;
        float fC2 = a.c(i2) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, fC == fC2 ? 0.0f : (f - fC) / (fC2 - fC))) * 1.0f) + 0.0f;
        FontScaleConverter fontScaleConverter2 = (FontScaleConverter) a.h(i3);
        FontScaleConverter fontScaleConverter3 = (FontScaleConverter) a.h(i2);
        float[] fArr = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float fB = fontScaleConverter2.b(f2);
            fArr2[i4] = ((fontScaleConverter3.b(f2) - fB) * fMax) + fB;
        }
        FontScaleConverterTable fontScaleConverterTable2 = new FontScaleConverterTable(fArr, fArr2);
        b(f, fontScaleConverterTable2);
        return fontScaleConverterTable2;
    }

    public static void b(float f, FontScaleConverterTable fontScaleConverterTable) {
        synchronized (b) {
            SparseArrayCompat sparseArrayCompatClone = a.clone();
            sparseArrayCompatClone.d((int) (f * 100.0f), fontScaleConverterTable);
            a = sparseArrayCompatClone;
        }
    }
}
