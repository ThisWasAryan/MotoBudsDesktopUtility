package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ColorParser implements ValueParser<Integer> {
    public static final ColorParser a = new ColorParser();

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object a(JsonReader jsonReader, float f) {
        boolean z = jsonReader.H() == JsonReader.Token.f;
        if (z) {
            jsonReader.a();
        }
        double dI = jsonReader.i();
        double dI2 = jsonReader.i();
        double dI3 = jsonReader.i();
        double dI4 = jsonReader.H() == JsonReader.Token.l ? jsonReader.i() : 1.0d;
        if (z) {
            jsonReader.d();
        }
        if (dI <= 1.0d && dI2 <= 1.0d && dI3 <= 1.0d) {
            dI *= 255.0d;
            dI2 *= 255.0d;
            dI3 *= 255.0d;
            if (dI4 <= 1.0d) {
                dI4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dI4, (int) dI, (int) dI2, (int) dI3));
    }
}
