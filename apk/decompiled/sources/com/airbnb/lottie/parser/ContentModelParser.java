package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import defpackage.j;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class ContentModelParser {
    public static final JsonReader.Options a = JsonReader.Options.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:426:0x075a A[LOOP:1: B:424:0x0754->B:426:0x075a, LOOP_END] */
    public static ContentModel a(JsonReader jsonReader, LottieComposition lottieComposition) {
        String strF;
        byte b;
        ContentModel circleShape;
        ContentModel shapeFill;
        ContentModel shapeGroup;
        ContentModel gradientStroke;
        ShapeTrimPath.Type type;
        jsonReader.c();
        int iK = 2;
        while (true) {
            if (!jsonReader.f()) {
                strF = null;
                break;
            }
            int iO = jsonReader.O(a);
            if (iO == 0) {
                strF = jsonReader.F();
                break;
            }
            if (iO != 1) {
                jsonReader.R();
                jsonReader.T();
            } else {
                iK = jsonReader.k();
            }
        }
        if (strF == null) {
            return null;
        }
        boolean zG = false;
        switch (strF) {
            case "el":
                b = 0;
                break;
            case "fl":
                b = 1;
                break;
            case "gf":
                b = 2;
                break;
            case "gr":
                b = 3;
                break;
            case "gs":
                b = 4;
                break;
            case "mm":
                b = 5;
                break;
            case "rc":
                b = 6;
                break;
            case "rd":
                b = 7;
                break;
            case "rp":
                b = 8;
                break;
            case "sh":
                b = 9;
                break;
            case "sr":
                b = 10;
                break;
            case "st":
                b = 11;
                break;
            case "tm":
                b = 12;
                break;
            case "tr":
                b = 13;
                break;
            default:
                b = -1;
                break;
        }
        GradientType gradientType = GradientType.g;
        GradientType gradientType2 = GradientType.f;
        switch (b) {
            case 0:
                JsonReader.Options options = CircleShapeParser.a;
                boolean z = iK == 3;
                boolean zG2 = false;
                String strF2 = null;
                AnimatableValue animatableValueB = null;
                AnimatablePointValue animatablePointValueD = null;
                while (jsonReader.f()) {
                    int iO2 = jsonReader.O(CircleShapeParser.a);
                    if (iO2 == 0) {
                        strF2 = jsonReader.F();
                    } else if (iO2 == 1) {
                        animatableValueB = AnimatablePathValueParser.b(jsonReader, lottieComposition);
                    } else if (iO2 == 2) {
                        animatablePointValueD = AnimatableValueParser.d(jsonReader, lottieComposition);
                    } else if (iO2 == 3) {
                        zG2 = jsonReader.g();
                    } else if (iO2 != 4) {
                        jsonReader.R();
                        jsonReader.T();
                    } else {
                        z = jsonReader.k() == 3;
                    }
                }
                circleShape = new CircleShape(strF2, animatableValueB, animatablePointValueD, z, zG2);
                shapeFill = circleShape;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 1:
                JsonReader.Options options2 = ShapeFillParser.a;
                int iK2 = 1;
                boolean zG3 = false;
                boolean zG4 = false;
                AnimatableIntegerValue animatableIntegerValue = null;
                String strF3 = null;
                AnimatableColorValue animatableColorValueA = null;
                while (jsonReader.f()) {
                    int iO3 = jsonReader.O(ShapeFillParser.a);
                    if (iO3 == 0) {
                        strF3 = jsonReader.F();
                    } else if (iO3 == 1) {
                        animatableColorValueA = AnimatableValueParser.a(jsonReader, lottieComposition);
                    } else if (iO3 == 2) {
                        animatableIntegerValue = AnimatableValueParser.c(jsonReader, lottieComposition);
                    } else if (iO3 == 3) {
                        zG3 = jsonReader.g();
                    } else if (iO3 == 4) {
                        iK2 = jsonReader.k();
                    } else if (iO3 != 5) {
                        jsonReader.R();
                        jsonReader.T();
                    } else {
                        zG4 = jsonReader.g();
                    }
                }
                if (animatableIntegerValue == null) {
                    animatableIntegerValue = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
                }
                shapeFill = new ShapeFill(strF3, zG3, iK2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, animatableColorValueA, animatableIntegerValue, zG4);
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 2:
                JsonReader.Options options3 = GradientFillParser.a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zG5 = false;
                AnimatableIntegerValue animatableIntegerValue2 = null;
                String strF4 = null;
                GradientType gradientType3 = null;
                AnimatableGradientColorValue animatableGradientColorValue = null;
                AnimatablePointValue animatablePointValueD2 = null;
                AnimatablePointValue animatablePointValueD3 = null;
                while (jsonReader.f()) {
                    switch (jsonReader.O(GradientFillParser.a)) {
                        case 0:
                            strF4 = jsonReader.F();
                            break;
                        case 1:
                            jsonReader.c();
                            int iK3 = -1;
                            while (jsonReader.f()) {
                                int iO4 = jsonReader.O(GradientFillParser.b);
                                if (iO4 == 0) {
                                    iK3 = jsonReader.k();
                                } else if (iO4 != 1) {
                                    jsonReader.R();
                                    jsonReader.T();
                                } else {
                                    GradientColorParser gradientColorParser = new GradientColorParser();
                                    gradientColorParser.a = iK3;
                                    animatableGradientColorValue = new AnimatableGradientColorValue(KeyframesParser.a(jsonReader, lottieComposition, 1.0f, gradientColorParser, false));
                                }
                            }
                            jsonReader.e();
                            break;
                        case 2:
                            animatableIntegerValue2 = AnimatableValueParser.c(jsonReader, lottieComposition);
                            break;
                        case 3:
                            gradientType3 = jsonReader.k() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            animatablePointValueD2 = AnimatableValueParser.d(jsonReader, lottieComposition);
                            break;
                        case 5:
                            animatablePointValueD3 = AnimatableValueParser.d(jsonReader, lottieComposition);
                            break;
                        case 6:
                            fillType = jsonReader.k() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zG5 = jsonReader.g();
                            break;
                        default:
                            jsonReader.R();
                            jsonReader.T();
                            break;
                    }
                }
                if (animatableIntegerValue2 == null) {
                    animatableIntegerValue2 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
                }
                shapeFill = new GradientFill(strF4, gradientType3, fillType, animatableGradientColorValue, animatableIntegerValue2, animatablePointValueD2, animatablePointValueD3, zG5);
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 3:
                JsonReader.Options options4 = ShapeGroupParser.a;
                ArrayList arrayList = new ArrayList();
                String strF5 = null;
                while (jsonReader.f()) {
                    int iO5 = jsonReader.O(ShapeGroupParser.a);
                    if (iO5 == 0) {
                        strF5 = jsonReader.F();
                    } else if (iO5 == 1) {
                        zG = jsonReader.g();
                    } else if (iO5 != 2) {
                        jsonReader.T();
                    } else {
                        jsonReader.a();
                        while (jsonReader.f()) {
                            ContentModel contentModelA = a(jsonReader, lottieComposition);
                            if (contentModelA != null) {
                                arrayList.add(contentModelA);
                            }
                        }
                        jsonReader.d();
                    }
                }
                shapeGroup = new ShapeGroup(strF5, arrayList, zG);
                shapeFill = shapeGroup;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 4:
                JsonReader.Options options5 = GradientStrokeParser.a;
                ArrayList arrayList2 = new ArrayList();
                boolean zG6 = false;
                AnimatableIntegerValue animatableIntegerValue3 = null;
                String strF6 = null;
                GradientType gradientType4 = null;
                AnimatableGradientColorValue animatableGradientColorValue2 = null;
                AnimatablePointValue animatablePointValueD4 = null;
                AnimatablePointValue animatablePointValueD5 = null;
                AnimatableFloatValue animatableFloatValueB = null;
                ShapeStroke.LineCapType lineCapType = null;
                ShapeStroke.LineJoinType lineJoinType = null;
                AnimatableFloatValue animatableFloatValue = null;
                float fI = 0.0f;
                while (jsonReader.f()) {
                    switch (jsonReader.O(GradientStrokeParser.a)) {
                        case 0:
                            strF6 = jsonReader.F();
                            break;
                        case 1:
                            jsonReader.c();
                            int iK4 = -1;
                            while (jsonReader.f()) {
                                int iO6 = jsonReader.O(GradientStrokeParser.b);
                                if (iO6 == 0) {
                                    iK4 = jsonReader.k();
                                } else if (iO6 != 1) {
                                    jsonReader.R();
                                    jsonReader.T();
                                } else {
                                    GradientColorParser gradientColorParser2 = new GradientColorParser();
                                    gradientColorParser2.a = iK4;
                                    animatableGradientColorValue2 = new AnimatableGradientColorValue(KeyframesParser.a(jsonReader, lottieComposition, 1.0f, gradientColorParser2, false));
                                }
                            }
                            jsonReader.e();
                            break;
                        case 2:
                            animatableIntegerValue3 = AnimatableValueParser.c(jsonReader, lottieComposition);
                            break;
                        case 3:
                            gradientType4 = jsonReader.k() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            animatablePointValueD4 = AnimatableValueParser.d(jsonReader, lottieComposition);
                            break;
                        case 5:
                            animatablePointValueD5 = AnimatableValueParser.d(jsonReader, lottieComposition);
                            break;
                        case 6:
                            animatableFloatValueB = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                            break;
                        case 7:
                            lineCapType = ShapeStroke.LineCapType.values()[jsonReader.k() - 1];
                            break;
                        case 8:
                            lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.k() - 1];
                            break;
                        case 9:
                            fI = (float) jsonReader.i();
                            break;
                        case 10:
                            zG6 = jsonReader.g();
                            break;
                        case 11:
                            jsonReader.a();
                            while (jsonReader.f()) {
                                jsonReader.c();
                                String strF7 = null;
                                AnimatableFloatValue animatableFloatValueB2 = null;
                                while (jsonReader.f()) {
                                    int iO7 = jsonReader.O(GradientStrokeParser.c);
                                    if (iO7 == 0) {
                                        strF7 = jsonReader.F();
                                    } else if (iO7 != 1) {
                                        jsonReader.R();
                                        jsonReader.T();
                                    } else {
                                        animatableFloatValueB2 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                                    }
                                }
                                jsonReader.e();
                                if (strF7.equals("o")) {
                                    animatableFloatValue = animatableFloatValueB2;
                                } else if (strF7.equals("d") || strF7.equals("g")) {
                                    arrayList2.add(animatableFloatValueB2);
                                }
                            }
                            jsonReader.d();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((AnimatableFloatValue) arrayList2.get(0));
                            }
                            break;
                        default:
                            jsonReader.R();
                            jsonReader.T();
                            break;
                    }
                }
                if (animatableIntegerValue3 == null) {
                    animatableIntegerValue3 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
                }
                gradientStroke = new GradientStroke(strF6, gradientType4, animatableGradientColorValue2, animatableIntegerValue3, animatablePointValueD4, animatablePointValueD5, animatableFloatValueB, lineCapType, lineJoinType, fI, arrayList2, animatableFloatValue, zG6);
                shapeFill = gradientStroke;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 5:
                JsonReader.Options options6 = MergePathsParser.a;
                MergePaths.MergePathsMode mergePathsMode = null;
                String strF8 = null;
                while (jsonReader.f()) {
                    int iO8 = jsonReader.O(MergePathsParser.a);
                    if (iO8 == 0) {
                        strF8 = jsonReader.F();
                    } else if (iO8 == 1) {
                        int iK5 = jsonReader.k();
                        MergePaths.MergePathsMode mergePathsMode2 = MergePaths.MergePathsMode.f;
                        if (iK5 != 1) {
                            if (iK5 == 2) {
                                mergePathsMode = MergePaths.MergePathsMode.g;
                            } else if (iK5 == 3) {
                                mergePathsMode = MergePaths.MergePathsMode.h;
                            } else if (iK5 == 4) {
                                mergePathsMode = MergePaths.MergePathsMode.i;
                            } else if (iK5 == 5) {
                                mergePathsMode = MergePaths.MergePathsMode.j;
                            }
                        }
                        mergePathsMode = mergePathsMode2;
                    } else if (iO8 != 2) {
                        jsonReader.R();
                        jsonReader.T();
                    } else {
                        zG = jsonReader.g();
                    }
                }
                MergePaths mergePaths = new MergePaths(strF8, mergePathsMode, zG);
                lottieComposition.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                shapeFill = mergePaths;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 6:
                JsonReader.Options options7 = RectangleShapeParser.a;
                boolean zG7 = false;
                String strF9 = null;
                AnimatableValue animatableValueB2 = null;
                AnimatablePointValue animatablePointValueD6 = null;
                AnimatableFloatValue animatableFloatValueB3 = null;
                while (jsonReader.f()) {
                    int iO9 = jsonReader.O(RectangleShapeParser.a);
                    if (iO9 == 0) {
                        strF9 = jsonReader.F();
                    } else if (iO9 == 1) {
                        animatableValueB2 = AnimatablePathValueParser.b(jsonReader, lottieComposition);
                    } else if (iO9 == 2) {
                        animatablePointValueD6 = AnimatableValueParser.d(jsonReader, lottieComposition);
                    } else if (iO9 == 3) {
                        animatableFloatValueB3 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                    } else if (iO9 != 4) {
                        jsonReader.T();
                    } else {
                        zG7 = jsonReader.g();
                    }
                }
                circleShape = new RectangleShape(strF9, animatableValueB2, animatablePointValueD6, animatableFloatValueB3, zG7);
                shapeFill = circleShape;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 7:
                JsonReader.Options options8 = RoundedCornersParser.a;
                String strF10 = null;
                AnimatableFloatValue animatableFloatValueB4 = null;
                while (jsonReader.f()) {
                    int iO10 = jsonReader.O(RoundedCornersParser.a);
                    if (iO10 == 0) {
                        strF10 = jsonReader.F();
                    } else if (iO10 == 1) {
                        animatableFloatValueB4 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                    } else if (iO10 != 2) {
                        jsonReader.T();
                    } else {
                        zG = jsonReader.g();
                    }
                }
                shapeFill = zG ? null : new RoundedCorners(strF10, animatableFloatValueB4);
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 8:
                JsonReader.Options options9 = RepeaterParser.a;
                boolean zG8 = false;
                String strF11 = null;
                AnimatableFloatValue animatableFloatValueB5 = null;
                AnimatableFloatValue animatableFloatValueB6 = null;
                AnimatableTransform animatableTransformA = null;
                while (jsonReader.f()) {
                    int iO11 = jsonReader.O(RepeaterParser.a);
                    if (iO11 == 0) {
                        strF11 = jsonReader.F();
                    } else if (iO11 == 1) {
                        animatableFloatValueB5 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    } else if (iO11 == 2) {
                        animatableFloatValueB6 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    } else if (iO11 == 3) {
                        animatableTransformA = AnimatableTransformParser.a(jsonReader, lottieComposition);
                    } else if (iO11 != 4) {
                        jsonReader.T();
                    } else {
                        zG8 = jsonReader.g();
                    }
                }
                circleShape = new Repeater(strF11, animatableFloatValueB5, animatableFloatValueB6, animatableTransformA, zG8);
                shapeFill = circleShape;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 9:
                JsonReader.Options options10 = ShapePathParser.a;
                int iK6 = 0;
                boolean zG9 = false;
                AnimatableShapeValue animatableShapeValue = null;
                String strF12 = null;
                while (jsonReader.f()) {
                    int iO12 = jsonReader.O(ShapePathParser.a);
                    if (iO12 == 0) {
                        strF12 = jsonReader.F();
                    } else if (iO12 == 1) {
                        iK6 = jsonReader.k();
                    } else if (iO12 == 2) {
                        animatableShapeValue = new AnimatableShapeValue(KeyframesParser.a(jsonReader, lottieComposition, Utils.c(), ShapeDataParser.a, false));
                    } else if (iO12 != 3) {
                        jsonReader.T();
                    } else {
                        zG9 = jsonReader.g();
                    }
                }
                shapeGroup = new ShapePath(strF12, iK6, animatableShapeValue, zG9);
                shapeFill = shapeGroup;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 10:
                JsonReader.Options options11 = PolystarShapeParser.a;
                boolean z2 = iK == 3;
                boolean zG10 = false;
                String strF13 = null;
                PolystarShape.Type type2 = null;
                AnimatableFloatValue animatableFloatValueB7 = null;
                AnimatableValue animatableValueB3 = null;
                AnimatableFloatValue animatableFloatValueB8 = null;
                AnimatableFloatValue animatableFloatValueB9 = null;
                AnimatableFloatValue animatableFloatValueB10 = null;
                AnimatableFloatValue animatableFloatValueB11 = null;
                AnimatableFloatValue animatableFloatValueB12 = null;
                while (jsonReader.f()) {
                    switch (jsonReader.O(PolystarShapeParser.a)) {
                        case 0:
                            strF13 = jsonReader.F();
                            break;
                        case 1:
                            int iK7 = jsonReader.k();
                            PolystarShape.Type[] typeArrValues = PolystarShape.Type.values();
                            int length = typeArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    type2 = null;
                                }
                                PolystarShape.Type type3 = typeArrValues[i];
                                if (type3.f == iK7) {
                                    type2 = type3;
                                }
                                i++;
                                break;
                                break;
                            }
                            break;
                        case 2:
                            animatableFloatValueB7 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                            break;
                        case 3:
                            animatableValueB3 = AnimatablePathValueParser.b(jsonReader, lottieComposition);
                            break;
                        case 4:
                            animatableFloatValueB8 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                            break;
                        case 5:
                            animatableFloatValueB10 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                            break;
                        case 6:
                            animatableFloatValueB12 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                            break;
                        case 7:
                            animatableFloatValueB9 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                            break;
                        case 8:
                            animatableFloatValueB11 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                            break;
                        case 9:
                            zG10 = jsonReader.g();
                            break;
                        case 10:
                            z2 = jsonReader.k() == 3;
                            break;
                        default:
                            jsonReader.R();
                            jsonReader.T();
                            break;
                    }
                }
                circleShape = new PolystarShape(strF13, type2, animatableFloatValueB7, animatableValueB3, animatableFloatValueB8, animatableFloatValueB9, animatableFloatValueB10, animatableFloatValueB11, animatableFloatValueB12, zG10, z2);
                shapeFill = circleShape;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 11:
                JsonReader.Options options12 = ShapeStrokeParser.a;
                ArrayList arrayList3 = new ArrayList();
                boolean zG11 = false;
                AnimatableIntegerValue animatableIntegerValue4 = null;
                String strF14 = null;
                AnimatableFloatValue animatableFloatValue2 = null;
                AnimatableColorValue animatableColorValueA2 = null;
                AnimatableFloatValue animatableFloatValueB13 = null;
                ShapeStroke.LineCapType lineCapType2 = null;
                ShapeStroke.LineJoinType lineJoinType2 = null;
                float fI2 = 0.0f;
                while (jsonReader.f()) {
                    switch (jsonReader.O(ShapeStrokeParser.a)) {
                        case 0:
                            strF14 = jsonReader.F();
                            break;
                        case 1:
                            animatableColorValueA2 = AnimatableValueParser.a(jsonReader, lottieComposition);
                            break;
                        case 2:
                            animatableFloatValueB13 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                            break;
                        case 3:
                            animatableIntegerValue4 = AnimatableValueParser.c(jsonReader, lottieComposition);
                            break;
                        case 4:
                            lineCapType2 = ShapeStroke.LineCapType.values()[jsonReader.k() - 1];
                            break;
                        case 5:
                            lineJoinType2 = ShapeStroke.LineJoinType.values()[jsonReader.k() - 1];
                            break;
                        case 6:
                            fI2 = (float) jsonReader.i();
                            break;
                        case 7:
                            zG11 = jsonReader.g();
                            break;
                        case 8:
                            jsonReader.a();
                            while (jsonReader.f()) {
                                jsonReader.c();
                                String strF15 = null;
                                AnimatableFloatValue animatableFloatValueB14 = null;
                                while (jsonReader.f()) {
                                    int iO13 = jsonReader.O(ShapeStrokeParser.b);
                                    if (iO13 == 0) {
                                        strF15 = jsonReader.F();
                                    } else if (iO13 != 1) {
                                        jsonReader.R();
                                        jsonReader.T();
                                    } else {
                                        animatableFloatValueB14 = AnimatableValueParser.b(jsonReader, lottieComposition, true);
                                    }
                                }
                                jsonReader.e();
                                strF15.getClass();
                                switch (strF15) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(animatableFloatValueB14);
                                        break;
                                    case "o":
                                        animatableFloatValue2 = animatableFloatValueB14;
                                        break;
                                }
                            }
                            jsonReader.d();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((AnimatableFloatValue) arrayList3.get(0));
                            }
                            break;
                        default:
                            jsonReader.T();
                            break;
                    }
                }
                if (animatableIntegerValue4 == null) {
                    animatableIntegerValue4 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
                }
                gradientStroke = new ShapeStroke(strF14, animatableFloatValue2, arrayList3, animatableColorValueA2, animatableIntegerValue4, animatableFloatValueB13, lineCapType2, lineJoinType2, fI2, zG11);
                shapeFill = gradientStroke;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 12:
                JsonReader.Options options13 = ShapeTrimPathParser.a;
                boolean zG12 = false;
                String strF16 = null;
                ShapeTrimPath.Type type4 = null;
                AnimatableFloatValue animatableFloatValueB15 = null;
                AnimatableFloatValue animatableFloatValueB16 = null;
                AnimatableFloatValue animatableFloatValueB17 = null;
                while (jsonReader.f()) {
                    int iO14 = jsonReader.O(ShapeTrimPathParser.a);
                    if (iO14 == 0) {
                        animatableFloatValueB15 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    } else if (iO14 == 1) {
                        animatableFloatValueB16 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    } else if (iO14 == 2) {
                        animatableFloatValueB17 = AnimatableValueParser.b(jsonReader, lottieComposition, false);
                    } else if (iO14 == 3) {
                        strF16 = jsonReader.F();
                    } else if (iO14 == 4) {
                        int iK8 = jsonReader.k();
                        if (iK8 == 1) {
                            type = ShapeTrimPath.Type.f;
                        } else {
                            if (iK8 != 2) {
                                j.x(wa.e(iK8, "Unknown trim path type "));
                                return null;
                            }
                            type = ShapeTrimPath.Type.g;
                        }
                        type4 = type;
                    } else if (iO14 != 5) {
                        jsonReader.T();
                    } else {
                        zG12 = jsonReader.g();
                    }
                }
                circleShape = new ShapeTrimPath(strF16, type4, animatableFloatValueB15, animatableFloatValueB16, animatableFloatValueB17, zG12);
                shapeFill = circleShape;
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            case 13:
                shapeFill = AnimatableTransformParser.a(jsonReader, lottieComposition);
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
            default:
                Logger.b("Unknown shape type ".concat(strF));
                while (jsonReader.f()) {
                    jsonReader.T();
                }
                jsonReader.e();
                return shapeFill;
        }
    }
}
