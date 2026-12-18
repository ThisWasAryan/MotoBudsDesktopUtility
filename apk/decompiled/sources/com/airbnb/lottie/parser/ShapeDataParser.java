package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import defpackage.j;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {
    public static final ShapeDataParser a = new ShapeDataParser();
    public static final JsonReader.Options b = JsonReader.Options.a("c", "v", "i", "o");

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object a(JsonReader jsonReader, float f) {
        if (jsonReader.H() == JsonReader.Token.f) {
            jsonReader.a();
        }
        jsonReader.c();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zG = false;
        while (jsonReader.f()) {
            int iO = jsonReader.O(b);
            if (iO == 0) {
                zG = jsonReader.g();
            } else if (iO == 1) {
                arrayListC = JsonUtils.c(jsonReader, f);
            } else if (iO == 2) {
                arrayListC2 = JsonUtils.c(jsonReader, f);
            } else if (iO != 3) {
                jsonReader.R();
                jsonReader.T();
            } else {
                arrayListC3 = JsonUtils.c(jsonReader, f);
            }
        }
        jsonReader.e();
        if (jsonReader.H() == JsonReader.Token.g) {
            jsonReader.d();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            j.x("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new CubicCurveData(MiscUtils.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), MiscUtils.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (zG) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new CubicCurveData(MiscUtils.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), MiscUtils.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zG, arrayList);
    }
}
