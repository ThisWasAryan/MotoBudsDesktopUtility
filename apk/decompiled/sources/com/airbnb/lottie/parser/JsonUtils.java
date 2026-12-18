package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import defpackage.y5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class JsonUtils {
    public static final JsonReader.Options a = JsonReader.Options.a("x", "y");

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.JsonUtils$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            a = iArr;
            try {
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static int a(JsonReader jsonReader) {
        jsonReader.a();
        int i = (int) (jsonReader.i() * 255.0d);
        int i2 = (int) (jsonReader.i() * 255.0d);
        int i3 = (int) (jsonReader.i() * 255.0d);
        while (jsonReader.f()) {
            jsonReader.T();
        }
        jsonReader.d();
        return Color.argb(255, i, i2, i3);
    }

    public static PointF b(JsonReader jsonReader, float f) {
        int iOrdinal = jsonReader.H().ordinal();
        if (iOrdinal == 0) {
            jsonReader.a();
            float fI = (float) jsonReader.i();
            float fI2 = (float) jsonReader.i();
            while (jsonReader.H() != JsonReader.Token.g) {
                jsonReader.T();
            }
            jsonReader.d();
            return new PointF(fI * f, fI2 * f);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 6) {
                y5.r(jsonReader.H(), "Unknown point starts with ");
                return null;
            }
            float fI3 = (float) jsonReader.i();
            float fI4 = (float) jsonReader.i();
            while (jsonReader.f()) {
                jsonReader.T();
            }
            return new PointF(fI3 * f, fI4 * f);
        }
        jsonReader.c();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (jsonReader.f()) {
            int iO = jsonReader.O(a);
            if (iO == 0) {
                fD = d(jsonReader);
            } else if (iO != 1) {
                jsonReader.R();
                jsonReader.T();
            } else {
                fD2 = d(jsonReader);
            }
        }
        jsonReader.e();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(JsonReader jsonReader, float f) {
        ArrayList arrayList = new ArrayList();
        jsonReader.a();
        while (jsonReader.H() == JsonReader.Token.f) {
            jsonReader.a();
            arrayList.add(b(jsonReader, f));
            jsonReader.d();
        }
        jsonReader.d();
        return arrayList;
    }

    public static float d(JsonReader jsonReader) {
        JsonReader.Token tokenH = jsonReader.H();
        int iOrdinal = tokenH.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6) {
                return (float) jsonReader.i();
            }
            y5.p(tokenH, "Unknown value for token of type ");
            return 0.0f;
        }
        jsonReader.a();
        float fI = (float) jsonReader.i();
        while (jsonReader.f()) {
            jsonReader.T();
        }
        jsonReader.d();
        return fI;
    }
}
