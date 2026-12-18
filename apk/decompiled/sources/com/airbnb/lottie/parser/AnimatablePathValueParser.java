package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class AnimatablePathValueParser {
    public static final JsonReader.Options a = JsonReader.Options.a("k", "x", "y");

    public static AnimatablePathValue a(JsonReader jsonReader, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.H() == JsonReader.Token.f) {
            jsonReader.a();
            while (jsonReader.f()) {
                JsonReader jsonReader2 = jsonReader;
                LottieComposition lottieComposition2 = lottieComposition;
                arrayList.add(new PathKeyframe(lottieComposition2, KeyframeParser.b(jsonReader2, lottieComposition2, Utils.c(), PathParser.a, jsonReader.H() == JsonReader.Token.h, false)));
                jsonReader = jsonReader2;
                lottieComposition = lottieComposition2;
            }
            jsonReader.d();
            KeyframesParser.b(arrayList);
        } else {
            arrayList.add(new Keyframe(JsonUtils.b(jsonReader, Utils.c())));
        }
        return new AnimatablePathValue(arrayList);
    }

    public static AnimatableValue b(JsonReader jsonReader, LottieComposition lottieComposition) {
        jsonReader.c();
        AnimatablePathValue animatablePathValueA = null;
        AnimatableFloatValue animatableFloatValueB = null;
        boolean z = false;
        AnimatableFloatValue animatableFloatValueB2 = null;
        while (jsonReader.H() != JsonReader.Token.i) {
            int iO = jsonReader.O(a);
            if (iO != 0) {
                JsonReader.Token token = JsonReader.Token.k;
                if (iO != 1) {
                    if (iO != 2) {
                        jsonReader.R();
                        jsonReader.T();
                    } else if (jsonReader.H() == token) {
                        jsonReader.T();
                        z = true;
                    } else {
                        animatableFloatValueB = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                    }
                } else if (jsonReader.H() == token) {
                    jsonReader.T();
                    z = true;
                } else {
                    animatableFloatValueB2 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                }
            } else {
                animatablePathValueA = a(jsonReader, lottieComposition);
            }
        }
        jsonReader.e();
        if (z) {
            lottieComposition.a("Lottie doesn't support expressions.");
        }
        return animatablePathValueA != null ? animatablePathValueA : new AnimatableSplitDimensionPathValue(animatableFloatValueB2, animatableFloatValueB);
    }
}
