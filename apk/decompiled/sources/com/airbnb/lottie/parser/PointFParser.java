package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PointFParser implements ValueParser<PointF> {
    public static final PointFParser a = new PointFParser();

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object a(JsonReader jsonReader, float f) {
        JsonReader.Token tokenH = jsonReader.H();
        if (tokenH == JsonReader.Token.f) {
            return JsonUtils.b(jsonReader, f);
        }
        if (tokenH == JsonReader.Token.h) {
            return JsonUtils.b(jsonReader, f);
        }
        if (tokenH != JsonReader.Token.l) {
            y5.p(tokenH, "Cannot convert json to point. Next token is ");
            return null;
        }
        PointF pointF = new PointF(((float) jsonReader.i()) * f, ((float) jsonReader.i()) * f);
        while (jsonReader.f()) {
            jsonReader.T();
        }
        return pointF;
    }
}
