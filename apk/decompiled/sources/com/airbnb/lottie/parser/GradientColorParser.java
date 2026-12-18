package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class GradientColorParser implements ValueParser<GradientColor> {
    public int a;

    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object a(JsonReader jsonReader, float f) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        boolean z = jsonReader.H() == JsonReader.Token.f;
        if (z) {
            jsonReader.a();
        }
        while (jsonReader.f()) {
            arrayList.add(Float.valueOf((float) jsonReader.i()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.a = 2;
        }
        if (z) {
            jsonReader.d();
        }
        if (this.a == -1) {
            this.a = arrayList.size() / 4;
        }
        int i4 = this.a;
        float[] fArr = new float[i4];
        int[] iArr = new int[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.a * 4;
            if (i5 >= i) {
                break;
            }
            int i8 = i5 / 4;
            double dFloatValue = ((Float) arrayList.get(i5)).floatValue();
            int i9 = i5 % 4;
            if (i9 != 0) {
                if (i9 == i3) {
                    i6 = (int) (dFloatValue * 255.0d);
                } else if (i9 == 2) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i9 == 3) {
                    iArr[i8] = Color.argb(255, i6, i7, (int) (dFloatValue * 255.0d));
                }
            } else if (i8 > 0) {
                float f2 = (float) dFloatValue;
                if (fArr[i8 - 1] >= f2) {
                    fArr[i8] = f2 + 0.01f;
                } else {
                    fArr[i8] = (float) dFloatValue;
                }
            } else {
                fArr[i8] = (float) dFloatValue;
            }
            i5++;
            i3 = 1;
        }
        GradientColor gradientColor = new GradientColor(fArr, iArr);
        if (arrayList.size() > i) {
            int size = (arrayList.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i10 = 0;
            while (i < arrayList.size()) {
                if (i % 2 == 0) {
                    dArr[i10] = ((Float) arrayList.get(i)).floatValue();
                } else {
                    dArr2[i10] = ((Float) arrayList.get(i)).floatValue();
                    i10++;
                }
                i++;
            }
            for (int i11 = 0; i11 < i4; i11++) {
                int i12 = iArr[i11];
                double d = gradientColor.a[i11];
                int i13 = 1;
                while (true) {
                    if (i13 >= size) {
                        i2 = (int) (dArr2[size - 1] * 255.0d);
                        break;
                    }
                    int i14 = i13 - 1;
                    double d2 = dArr[i14];
                    double d3 = dArr[i13];
                    if (d3 >= d) {
                        double d4 = (d - d2) / (d3 - d2);
                        PointF pointF = MiscUtils.a;
                        double dMax = Math.max(0.0d, Math.min(1.0d, d4));
                        double d5 = dArr2[i14];
                        i2 = (int) ((((dArr2[i13] - d5) * dMax) + d5) * 255.0d);
                        break;
                    }
                    i13++;
                }
                iArr[i11] = Color.argb(i2, Color.red(i12), Color.green(i12), Color.blue(i12));
            }
        }
        return gradientColor;
    }
}
