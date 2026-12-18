package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.view.animation.Interpolator;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LayerParser {
    public static final JsonReader.Options a = JsonReader.Options.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");
    public static final JsonReader.Options b = JsonReader.Options.a("d", "a");
    public static final JsonReader.Options c = JsonReader.Options.a("ty", "nm");

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.LayerParser$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:230:0x0420. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0067. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.airbnb.lottie.model.content.Mask$MaskMode] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.airbnb.lottie.model.animatable.AnimatableShapeValue] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.airbnb.lottie.model.animatable.AnimatableShapeValue] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static Layer a(JsonReader jsonReader, LottieComposition lottieComposition) {
        Float f;
        String str;
        long j;
        boolean z;
        byte b2;
        Mask.MaskMode maskMode;
        Float f2;
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        ?? r2;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.c();
        boolean z2 = false;
        float fI = 1.0f;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        int iC3 = 0;
        int iC4 = 0;
        boolean zG = false;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        Layer.MatteType matteType = Layer.MatteType.f;
        Layer.LayerType layerType = null;
        String strF = null;
        BlurEffect blurEffect = null;
        DropShadowEffect dropShadowEffect = null;
        AnimatableTransform animatableTransformA = null;
        AnimatableTextFrame animatableTextFrame = null;
        AnimatableTextProperties animatableTextProperties = null;
        AnimatableFloatValue animatableFloatValueB = null;
        float fI4 = 0.0f;
        String strF2 = "UNSET";
        String strF3 = null;
        long jK = 0;
        long jK2 = -1;
        while (jsonReader.f()) {
            boolean z3 = true;
            switch (jsonReader.O(a)) {
                case 0:
                    strF2 = jsonReader.F();
                    jK2 = jK2;
                    break;
                case 1:
                    jK = jsonReader.k();
                    jK2 = jK2;
                    break;
                case 2:
                    strF = jsonReader.F();
                    jK2 = jK2;
                    break;
                case 3:
                    f = fValueOf2;
                    str = strF3;
                    j = jK2;
                    z = z2;
                    int iK = jsonReader.k();
                    layerType = iK < 6 ? Layer.LayerType.values()[iK] : Layer.LayerType.h;
                    z2 = z;
                    jK2 = j;
                    fValueOf2 = f;
                    strF3 = str;
                    break;
                case 4:
                    fValueOf2 = fValueOf2;
                    jK2 = jsonReader.k();
                    fValueOf2 = fValueOf2;
                    break;
                case 5:
                    iC = (int) (Utils.c() * jsonReader.k());
                    jK2 = jK2;
                    fValueOf2 = fValueOf2;
                    break;
                case 6:
                    iC2 = (int) (Utils.c() * jsonReader.k());
                    jK2 = jK2;
                    fValueOf2 = fValueOf2;
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.F());
                    jK2 = jK2;
                    break;
                case 8:
                    animatableTransformA = AnimatableTransformParser.a(jsonReader, lottieComposition);
                    jK2 = jK2;
                    break;
                case 9:
                    f = fValueOf2;
                    str = strF3;
                    j = jK2;
                    z = z2;
                    int iK2 = jsonReader.k();
                    if (iK2 >= Layer.MatteType.values().length) {
                        lottieComposition.a("Unsupported matte type: " + iK2);
                    } else {
                        matteType = Layer.MatteType.values()[iK2];
                        int iOrdinal = matteType.ordinal();
                        if (iOrdinal == 3) {
                            lottieComposition.a("Unsupported matte type: Luma");
                        } else if (iOrdinal == 4) {
                            lottieComposition.a("Unsupported matte type: Luma Inverted");
                        }
                        lottieComposition.n++;
                    }
                    z2 = z;
                    jK2 = j;
                    fValueOf2 = f;
                    strF3 = str;
                    break;
                case 10:
                    f = fValueOf2;
                    j = jK2;
                    AnimatableIntegerValue animatableIntegerValue = null;
                    jsonReader.a();
                    while (jsonReader.f()) {
                        jsonReader.c();
                        AnimatableIntegerValue animatableIntegerValueC = animatableIntegerValue;
                        AnimatableIntegerValue animatableIntegerValue2 = animatableIntegerValueC;
                        ?? animatableShapeValue = animatableIntegerValue2;
                        boolean zG2 = false;
                        ?? r6 = animatableIntegerValue2;
                        while (jsonReader.f()) {
                            String strS = jsonReader.s();
                            strS.getClass();
                            switch (strS) {
                                case "o":
                                    strF3 = strF3;
                                    animatableIntegerValueC = AnimatableValueParser.c(jsonReader, lottieComposition);
                                    break;
                                case "pt":
                                    strF3 = strF3;
                                    animatableShapeValue = new AnimatableShapeValue(KeyframesParser.a(jsonReader, lottieComposition, Utils.c(), ShapeDataParser.a, false));
                                    break;
                                case "inv":
                                    strF3 = strF3;
                                    zG2 = jsonReader.g();
                                    r6 = r6;
                                    break;
                                case "mode":
                                    String strF4 = jsonReader.F();
                                    strF4.getClass();
                                    switch (strF4) {
                                        case "a":
                                            b2 = 0;
                                            break;
                                        case "i":
                                            b2 = 1;
                                            break;
                                        case "n":
                                            b2 = 2;
                                            break;
                                        case "s":
                                            b2 = 3;
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    Mask.MaskMode maskMode2 = Mask.MaskMode.f;
                                    switch (b2) {
                                        case 0:
                                            r6 = maskMode2;
                                            break;
                                        case 1:
                                            lottieComposition.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            maskMode = Mask.MaskMode.h;
                                            r6 = maskMode;
                                            break;
                                        case 2:
                                            maskMode = Mask.MaskMode.i;
                                            r6 = maskMode;
                                            break;
                                        case 3:
                                            maskMode = Mask.MaskMode.g;
                                            r6 = maskMode;
                                            break;
                                        default:
                                            Logger.b("Unknown mask mode " + strS + ". Defaulting to Add.");
                                            r6 = maskMode2;
                                            break;
                                    }
                                    break;
                                default:
                                    jsonReader.T();
                                    strF3 = strF3;
                                    r6 = r6;
                                    break;
                            }
                            strF3 = strF3;
                            r6 = r6;
                            animatableShapeValue = animatableShapeValue;
                        }
                        jsonReader.e();
                        arrayList.add(new Mask(r6, animatableShapeValue, animatableIntegerValueC, zG2));
                        animatableIntegerValue = null;
                    }
                    str = strF3;
                    z = false;
                    lottieComposition.n += arrayList.size();
                    jsonReader.d();
                    z2 = z;
                    jK2 = j;
                    fValueOf2 = f;
                    strF3 = str;
                    break;
                case 11:
                    f = fValueOf2;
                    j = jK2;
                    jsonReader.a();
                    while (jsonReader.f()) {
                        ContentModel contentModelA = ContentModelParser.a(jsonReader, lottieComposition);
                        if (contentModelA != null) {
                            arrayList2.add(contentModelA);
                        }
                    }
                    jsonReader.d();
                    str = strF3;
                    z = false;
                    z2 = z;
                    jK2 = j;
                    fValueOf2 = f;
                    strF3 = str;
                    break;
                case 12:
                    long j2 = jK2;
                    jsonReader.c();
                    while (jsonReader.f()) {
                        int iO = jsonReader.O(b);
                        if (iO == 0) {
                            f2 = fValueOf2;
                            animatableTextFrame = new AnimatableTextFrame(KeyframesParser.a(jsonReader, lottieComposition, 1.0f, DocumentDataParser.a, false));
                        } else if (iO != 1) {
                            jsonReader.R();
                            jsonReader.T();
                        } else {
                            jsonReader.a();
                            if (jsonReader.f()) {
                                JsonReader.Options options = AnimatableTextPropertiesParser.a;
                                jsonReader.c();
                                AnimatableTextProperties animatableTextProperties2 = null;
                                while (jsonReader.f()) {
                                    if (jsonReader.O(AnimatableTextPropertiesParser.a) != 0) {
                                        jsonReader.R();
                                        jsonReader.T();
                                    } else {
                                        jsonReader.c();
                                        AnimatableColorValue animatableColorValueA = null;
                                        AnimatableColorValue animatableColorValueA2 = null;
                                        AnimatableFloatValue animatableFloatValueB2 = null;
                                        AnimatableFloatValue animatableFloatValueB3 = null;
                                        while (jsonReader.f()) {
                                            int iO2 = jsonReader.O(AnimatableTextPropertiesParser.b);
                                            if (iO2 != 0) {
                                                Float f3 = fValueOf2;
                                                if (iO2 == 1) {
                                                    animatableColorValueA2 = AnimatableValueParser.a(jsonReader, lottieComposition);
                                                } else if (iO2 == 2) {
                                                    animatableFloatValueB2 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                                                } else if (iO2 != 3) {
                                                    jsonReader.R();
                                                    jsonReader.T();
                                                } else {
                                                    animatableFloatValueB3 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                                                }
                                                fValueOf2 = f3;
                                            } else {
                                                animatableColorValueA = AnimatableValueParser.a(jsonReader, lottieComposition);
                                            }
                                        }
                                        jsonReader.e();
                                        animatableTextProperties2 = new AnimatableTextProperties(animatableColorValueA, animatableColorValueA2, animatableFloatValueB2, animatableFloatValueB3);
                                        fValueOf2 = fValueOf2;
                                    }
                                }
                                f2 = fValueOf2;
                                jsonReader.e();
                                if (animatableTextProperties2 == null) {
                                    animatableTextProperties2 = new AnimatableTextProperties(null, null, null, null);
                                }
                                animatableTextProperties = animatableTextProperties2;
                            } else {
                                f2 = fValueOf2;
                            }
                            while (jsonReader.f()) {
                                jsonReader.T();
                            }
                            jsonReader.d();
                        }
                        fValueOf2 = f2;
                    }
                    jsonReader.e();
                    jK2 = j2;
                    fValueOf2 = fValueOf2;
                    z2 = false;
                    break;
                case 13:
                    jsonReader.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.f()) {
                        jsonReader.c();
                        while (jsonReader.f()) {
                            int iO3 = jsonReader.O(c);
                            if (iO3 == 0) {
                                int iK3 = jsonReader.k();
                                if (iK3 == 29) {
                                    JsonReader.Options options2 = BlurEffectParser.a;
                                    blurEffect = null;
                                    while (jsonReader.f()) {
                                        if (jsonReader.O(BlurEffectParser.a) != 0) {
                                            jsonReader.R();
                                            jsonReader.T();
                                        } else {
                                            jsonReader.a();
                                            while (jsonReader.f()) {
                                                jsonReader.c();
                                                boolean z4 = false;
                                                BlurEffect blurEffect2 = null;
                                                while (jsonReader.f()) {
                                                    int iO4 = jsonReader.O(BlurEffectParser.b);
                                                    if (iO4 == 0) {
                                                        z4 = jsonReader.k() == 0 ? z3 : false;
                                                    } else if (iO4 != z3) {
                                                        jsonReader.R();
                                                        jsonReader.T();
                                                    } else if (z4) {
                                                        blurEffect2 = new BlurEffect(AnimatableValueParser.b(jsonReader, lottieComposition, z3));
                                                    } else {
                                                        jsonReader.T();
                                                    }
                                                }
                                                jsonReader.e();
                                                if (blurEffect2 != null) {
                                                    blurEffect = blurEffect2;
                                                }
                                            }
                                            jsonReader.d();
                                        }
                                    }
                                } else if (iK3 == 25) {
                                    DropShadowEffectParser dropShadowEffectParser = new DropShadowEffectParser();
                                    while (jsonReader.f()) {
                                        if (jsonReader.O(DropShadowEffectParser.f) != 0) {
                                            jsonReader.R();
                                            jsonReader.T();
                                        } else {
                                            jsonReader.a();
                                            while (jsonReader.f()) {
                                                jsonReader.c();
                                                String strF5 = "";
                                                while (jsonReader.f()) {
                                                    int iO5 = jsonReader.O(DropShadowEffectParser.g);
                                                    if (iO5 == 0) {
                                                        strF5 = jsonReader.F();
                                                    } else if (iO5 == z3) {
                                                        strF5.getClass();
                                                        switch (strF5.hashCode()) {
                                                            case 353103893:
                                                                r2 = !strF5.equals("Distance") ? -1 : 0;
                                                                break;
                                                            case 397447147:
                                                                r2 = !strF5.equals("Opacity") ? -1 : z3;
                                                                break;
                                                            case 1041377119:
                                                                r2 = !strF5.equals("Direction") ? -1 : 2;
                                                                break;
                                                            case 1379387491:
                                                                r2 = !strF5.equals("Shadow Color") ? -1 : 3;
                                                                break;
                                                            case 1383710113:
                                                                r2 = !strF5.equals("Softness") ? -1 : 4;
                                                                break;
                                                            default:
                                                                r2 = -1;
                                                                break;
                                                        }
                                                        switch (r2) {
                                                            case 0:
                                                                dropShadowEffectParser.d = AnimatableValueParser.b(jsonReader, lottieComposition, z3);
                                                                break;
                                                            case 1:
                                                                dropShadowEffectParser.b = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                                                                break;
                                                            case 2:
                                                                dropShadowEffectParser.c = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                                                                break;
                                                            case 3:
                                                                dropShadowEffectParser.a = AnimatableValueParser.a(jsonReader, lottieComposition);
                                                                break;
                                                            case 4:
                                                                dropShadowEffectParser.e = AnimatableValueParser.b(jsonReader, lottieComposition, z3);
                                                                break;
                                                            default:
                                                                jsonReader.T();
                                                                break;
                                                        }
                                                    } else {
                                                        jsonReader.R();
                                                        jsonReader.T();
                                                    }
                                                    z3 = true;
                                                }
                                                jsonReader.e();
                                                z3 = true;
                                            }
                                            jsonReader.d();
                                            z3 = true;
                                        }
                                    }
                                    AnimatableColorValue animatableColorValue = dropShadowEffectParser.a;
                                    dropShadowEffect = (animatableColorValue == null || (animatableFloatValue = dropShadowEffectParser.b) == null || (animatableFloatValue2 = dropShadowEffectParser.c) == null || (animatableFloatValue3 = dropShadowEffectParser.d) == null || (animatableFloatValue4 = dropShadowEffectParser.e) == null) ? null : new DropShadowEffect(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
                                }
                            } else if (iO3 != z3) {
                                jsonReader.R();
                                jsonReader.T();
                            } else {
                                arrayList3.add(jsonReader.F());
                            }
                            z3 = true;
                        }
                        jsonReader.e();
                        z3 = true;
                    }
                    jsonReader.d();
                    lottieComposition.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    jK2 = jK2;
                    z2 = false;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    fI = (float) jsonReader.i();
                    z2 = false;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    fI3 = (float) jsonReader.i();
                    z2 = false;
                    break;
                case 16:
                    iC3 = (int) (Utils.c() * jsonReader.k());
                    z2 = false;
                    break;
                case 17:
                    iC4 = (int) (Utils.c() * jsonReader.k());
                    z2 = false;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    fI4 = (float) jsonReader.i();
                    z2 = false;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    fI2 = (float) jsonReader.i();
                    jK2 = jK2;
                    z2 = false;
                    break;
                case 20:
                    animatableFloatValueB = AnimatableValueParser.b(jsonReader, lottieComposition, z2);
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    strF3 = jsonReader.F();
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    zG = jsonReader.g();
                    break;
                default:
                    jsonReader.R();
                    jsonReader.T();
                    f = fValueOf2;
                    str = strF3;
                    j = jK2;
                    z = z2;
                    z2 = z;
                    jK2 = j;
                    fValueOf2 = f;
                    strF3 = str;
                    break;
            }
        }
        Float f4 = fValueOf2;
        String str2 = strF3;
        long j3 = jK2;
        jsonReader.e();
        ArrayList arrayList4 = new ArrayList();
        if (fI4 > 0.0f) {
            arrayList4.add(new Keyframe(lottieComposition, f4, f4, (Interpolator) null, 0.0f, Float.valueOf(fI4)));
        }
        if (fI2 <= 0.0f) {
            fI2 = lottieComposition.l;
        }
        arrayList4.add(new Keyframe(lottieComposition, fValueOf, fValueOf, (Interpolator) null, fI4, Float.valueOf(fI2)));
        arrayList4.add(new Keyframe(lottieComposition, f4, f4, (Interpolator) null, fI2, Float.valueOf(Float.MAX_VALUE)));
        if (strF2.endsWith(".ai") || "ai".equals(str2)) {
            lottieComposition.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, lottieComposition, strF2, jK, layerType, j3, strF, arrayList, animatableTransformA, iC, iC2, color, fI, fI3, iC3, iC4, animatableTextFrame, animatableTextProperties, arrayList4, matteType, animatableFloatValueB, zG, blurEffect, dropShadowEffect);
    }
}
