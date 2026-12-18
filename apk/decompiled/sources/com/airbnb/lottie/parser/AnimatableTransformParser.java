package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class AnimatableTransformParser {
    public static final JsonReader.Options a = JsonReader.Options.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final JsonReader.Options b = JsonReader.Options.a("k");

    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    public static AnimatableTransform a(JsonReader jsonReader, LottieComposition lottieComposition) {
        AnimatableScaleValue animatableScaleValue;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z = jsonReader.H() == JsonReader.Token.h;
        if (z) {
            jsonReader.c();
        }
        AnimatableFloatValue animatableFloatValue = null;
        AnimatablePathValue animatablePathValueA = null;
        AnimatableValue animatableValueB = null;
        AnimatableScaleValue animatableScaleValue2 = null;
        AnimatableFloatValue animatableFloatValueB = null;
        AnimatableFloatValue animatableFloatValueB2 = null;
        AnimatableIntegerValue animatableIntegerValueC = null;
        AnimatableFloatValue animatableFloatValueB3 = null;
        AnimatableFloatValue animatableFloatValueB4 = null;
        while (jsonReader.f()) {
            switch (jsonReader.O(a)) {
                case 0:
                    jsonReader.c();
                    while (jsonReader.f()) {
                        if (jsonReader.O(b) != 0) {
                            jsonReader.R();
                            jsonReader.T();
                        } else {
                            animatablePathValueA = AnimatablePathValueParser.a(jsonReader, lottieComposition);
                        }
                    }
                    jsonReader.e();
                    continue;
                case 1:
                    animatableValueB = AnimatablePathValueParser.b(jsonReader, lottieComposition);
                    continue;
                case 2:
                    animatableScaleValue2 = new AnimatableScaleValue(KeyframesParser.a(jsonReader, lottieComposition, 1.0f, ScaleXYParser.a, false));
                    continue;
                case 3:
                    lottieComposition.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    animatableIntegerValueC = AnimatableValueParser.c(jsonReader, lottieComposition);
                    continue;
                case 6:
                    animatableFloatValueB3 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    continue;
                case 7:
                    animatableFloatValueB4 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    continue;
                case 8:
                    animatableFloatValueB = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    continue;
                case 9:
                    animatableFloatValueB2 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    continue;
                default:
                    jsonReader.R();
                    jsonReader.T();
                    continue;
            }
            AnimatableFloatValue animatableFloatValueB5 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
            if (animatableFloatValueB5.b().isEmpty()) {
                animatableFloatValueB5.b().add(new Keyframe(lottieComposition, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(lottieComposition.l)));
            } else if (((Keyframe) animatableFloatValueB5.b().get(0)).b == null) {
                animatableFloatValueB5.b().set(0, new Keyframe(lottieComposition, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(lottieComposition.l)));
            }
            animatableFloatValue = animatableFloatValueB5;
        }
        if (z) {
            jsonReader.e();
        }
        AnimatablePathValue animatablePathValue = (animatablePathValueA == null || (animatablePathValueA.c() && ((PointF) ((Keyframe) animatablePathValueA.a.get(0)).b).equals(0.0f, 0.0f))) ? null : animatablePathValueA;
        if (animatableValueB == null || (!(animatableValueB instanceof AnimatableSplitDimensionPathValue) && animatableValueB.c() && ((PointF) ((Keyframe) animatableValueB.b().get(0)).b).equals(0.0f, 0.0f))) {
            animatableValueB = null;
        }
        AnimatableFloatValue animatableFloatValue2 = (animatableFloatValue == null || (animatableFloatValue.c() && ((Float) ((Keyframe) animatableFloatValue.b().get(0)).b).floatValue() == 0.0f)) ? null : animatableFloatValue;
        if (animatableScaleValue2 == null) {
            animatableScaleValue = null;
        } else {
            if (animatableScaleValue2.c()) {
                ScaleXY scaleXY = (ScaleXY) ((Keyframe) animatableScaleValue2.b().get(0)).b;
                if (scaleXY.a == 1.0f && scaleXY.b == 1.0f) {
                    animatableScaleValue = null;
                }
            }
            animatableScaleValue = animatableScaleValue2;
        }
        return new AnimatableTransform(animatablePathValue, animatableValueB, animatableScaleValue, animatableFloatValue2, animatableIntegerValueC, animatableFloatValueB3, animatableFloatValueB4, (animatableFloatValueB == null || (animatableFloatValueB.c() && ((Float) ((Keyframe) animatableFloatValueB.b().get(0)).b).floatValue() == 0.0f)) ? null : animatableFloatValueB, (animatableFloatValueB2 == null || (animatableFloatValueB2.c() && ((Float) ((Keyframe) animatableFloatValueB2.b().get(0)).b).floatValue() == 0.0f)) ? null : animatableFloatValueB2);
    }
}
