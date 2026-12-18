package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieCompositionMoshiParser {
    public static final JsonReader.Options a = JsonReader.Options.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final JsonReader.Options b = JsonReader.Options.a("id", "layers", "w", "h", "p", "u");
    public static final JsonReader.Options c = JsonReader.Options.a("list");
    public static final JsonReader.Options d = JsonReader.Options.a("cm", "tm", "dr");

    public static LottieComposition a(JsonReader jsonReader) {
        float f;
        HashMap map;
        ArrayList arrayList;
        SparseArrayCompat sparseArrayCompat;
        int i;
        float f2;
        String str;
        float f3;
        float f4;
        float fC = Utils.c();
        LongSparseArray longSparseArray = new LongSparseArray((Object) null);
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat sparseArrayCompat2 = new SparseArrayCompat(0);
        LottieComposition lottieComposition = new LottieComposition();
        jsonReader.c();
        int iK = 0;
        int iK2 = 0;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        while (jsonReader.f()) {
            switch (jsonReader.O(a)) {
                case 0:
                    iK = jsonReader.k();
                    break;
                case 1:
                    iK2 = jsonReader.k();
                    break;
                case 2:
                    map4 = map4;
                    arrayList3 = arrayList3;
                    fI2 = (float) jsonReader.i();
                    arrayList3 = arrayList3;
                    map4 = map4;
                    break;
                case 3:
                    fI = ((float) jsonReader.i()) - 0.01f;
                    fC = fC;
                    arrayList3 = arrayList3;
                    map4 = map4;
                    break;
                case 4:
                    fI3 = (float) jsonReader.i();
                    fC = fC;
                    arrayList3 = arrayList3;
                    map4 = map4;
                    break;
                case 5:
                    f = fC;
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    i = iK2;
                    f2 = fI2;
                    String[] strArrSplit = jsonReader.F().split("\\.");
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    int i4 = Integer.parseInt(strArrSplit[2]);
                    if (i2 < 4 || (i2 <= 4 && (i3 < 4 || (i3 <= 4 && i4 < 0)))) {
                        lottieComposition.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                case 6:
                    f = fC;
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    i = iK2;
                    f2 = fI2;
                    jsonReader.a();
                    int i5 = 0;
                    while (jsonReader.f()) {
                        Layer layerA = LayerParser.a(jsonReader, lottieComposition);
                        if (layerA.e == Layer.LayerType.g) {
                            i5++;
                        }
                        arrayList2.add(layerA);
                        longSparseArray.j(layerA.d, layerA);
                        if (i5 > 4) {
                            Logger.b("You have " + i5 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    jsonReader.d();
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                case 7:
                    f = fC;
                    i = iK2;
                    f2 = fI2;
                    jsonReader.a();
                    while (jsonReader.f()) {
                        ArrayList arrayList4 = new ArrayList();
                        String strF = null;
                        LongSparseArray longSparseArray2 = new LongSparseArray((Object) null);
                        jsonReader.c();
                        ArrayList arrayList5 = arrayList3;
                        String strF2 = null;
                        int iK3 = 0;
                        int iK4 = 0;
                        while (jsonReader.f()) {
                            map4 = map4;
                            int iO = jsonReader.O(b);
                            if (iO != 0) {
                                SparseArrayCompat sparseArrayCompat3 = sparseArrayCompat2;
                                if (iO != 1) {
                                    if (iO == 2) {
                                        iK3 = jsonReader.k();
                                    } else if (iO == 3) {
                                        iK4 = jsonReader.k();
                                    } else if (iO == 4) {
                                        strF = jsonReader.F();
                                    } else if (iO != 5) {
                                        jsonReader.R();
                                        jsonReader.T();
                                        str = strF;
                                    } else {
                                        jsonReader.F();
                                    }
                                    sparseArrayCompat2 = sparseArrayCompat3;
                                } else {
                                    jsonReader.a();
                                    while (jsonReader.f()) {
                                        Layer layerA2 = LayerParser.a(jsonReader, lottieComposition);
                                        longSparseArray2.j(layerA2.d, layerA2);
                                        arrayList4.add(layerA2);
                                        strF = strF;
                                    }
                                    str = strF;
                                    jsonReader.d();
                                }
                                sparseArrayCompat2 = sparseArrayCompat3;
                                strF = str;
                            } else {
                                strF2 = jsonReader.F();
                            }
                        }
                        HashMap map5 = map4;
                        SparseArrayCompat sparseArrayCompat4 = sparseArrayCompat2;
                        String str2 = strF;
                        jsonReader.e();
                        if (str2 != null) {
                            map3.put(strF2, new LottieImageAsset(iK3, iK4, strF2, str2));
                        } else {
                            map2.put(strF2, arrayList4);
                        }
                        arrayList3 = arrayList5;
                        map4 = map5;
                        sparseArrayCompat2 = sparseArrayCompat4;
                    }
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    jsonReader.d();
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                case 8:
                    f = fC;
                    i = iK2;
                    float f5 = fI2;
                    jsonReader.c();
                    while (jsonReader.f()) {
                        if (jsonReader.O(c) != 0) {
                            jsonReader.R();
                            jsonReader.T();
                        } else {
                            jsonReader.a();
                            while (jsonReader.f()) {
                                JsonReader.Options options = FontParser.a;
                                jsonReader.c();
                                String strF3 = null;
                                String strF4 = null;
                                String strF5 = null;
                                while (jsonReader.f()) {
                                    int iO2 = jsonReader.O(FontParser.a);
                                    if (iO2 != 0) {
                                        float f6 = f5;
                                        if (iO2 == 1) {
                                            strF4 = jsonReader.F();
                                        } else if (iO2 == 2) {
                                            strF5 = jsonReader.F();
                                        } else if (iO2 != 3) {
                                            jsonReader.R();
                                            jsonReader.T();
                                        } else {
                                            jsonReader.i();
                                        }
                                        f5 = f6;
                                    } else {
                                        strF3 = jsonReader.F();
                                    }
                                }
                                jsonReader.e();
                                map4.put(strF4, new Font(strF3, strF4, strF5));
                                f5 = f5;
                            }
                            jsonReader.d();
                        }
                    }
                    f2 = f5;
                    jsonReader.e();
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                case 9:
                    f = fC;
                    i = iK2;
                    f3 = fI2;
                    jsonReader.a();
                    while (jsonReader.f()) {
                        JsonReader.Options options2 = FontCharacterParser.a;
                        ArrayList arrayList6 = new ArrayList();
                        jsonReader.c();
                        double dI = 0.0d;
                        char cCharAt = 0;
                        String strF6 = null;
                        String strF7 = null;
                        while (jsonReader.f()) {
                            int iO3 = jsonReader.O(FontCharacterParser.a);
                            if (iO3 == 0) {
                                cCharAt = jsonReader.F().charAt(0);
                            } else if (iO3 == 1) {
                                jsonReader.i();
                            } else if (iO3 == 2) {
                                dI = jsonReader.i();
                            } else if (iO3 == 3) {
                                strF6 = jsonReader.F();
                            } else if (iO3 == 4) {
                                strF7 = jsonReader.F();
                            } else if (iO3 != 5) {
                                jsonReader.R();
                                jsonReader.T();
                            } else {
                                jsonReader.c();
                                while (jsonReader.f()) {
                                    if (jsonReader.O(FontCharacterParser.b) != 0) {
                                        jsonReader.R();
                                        jsonReader.T();
                                    } else {
                                        jsonReader.a();
                                        while (jsonReader.f()) {
                                            arrayList6.add((ShapeGroup) ContentModelParser.a(jsonReader, lottieComposition));
                                        }
                                        jsonReader.d();
                                    }
                                }
                                jsonReader.e();
                            }
                        }
                        jsonReader.e();
                        FontCharacter fontCharacter = new FontCharacter(arrayList6, cCharAt, dI, strF6, strF7);
                        sparseArrayCompat2.d(fontCharacter.hashCode(), fontCharacter);
                    }
                    jsonReader.d();
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    f2 = f3;
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                case 10:
                    jsonReader.a();
                    while (jsonReader.f()) {
                        jsonReader.c();
                        String strF8 = null;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        while (jsonReader.f()) {
                            int iO4 = jsonReader.O(d);
                            if (iO4 != 0) {
                                f4 = fC;
                                if (iO4 == 1) {
                                    fI2 = fI2;
                                    fI4 = (float) jsonReader.i();
                                } else if (iO4 != 2) {
                                    jsonReader.R();
                                    jsonReader.T();
                                } else {
                                    fI2 = fI2;
                                    fI5 = (float) jsonReader.i();
                                }
                                iK2 = iK2;
                            } else {
                                f4 = fC;
                                strF8 = jsonReader.F();
                            }
                            fC = f4;
                        }
                        jsonReader.e();
                        arrayList3.add(new Marker(strF8, fI4, fI5));
                        fI2 = fI2;
                        iK2 = iK2;
                        fC = fC;
                    }
                    f = fC;
                    i = iK2;
                    f3 = fI2;
                    jsonReader.d();
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    f2 = f3;
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
                default:
                    jsonReader.R();
                    jsonReader.T();
                    f = fC;
                    map = map4;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    i = iK2;
                    f2 = fI2;
                    iK2 = i;
                    fI2 = f2;
                    fC = f;
                    arrayList3 = arrayList;
                    map4 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    break;
            }
        }
        float f7 = fC;
        lottieComposition.j = new Rect(0, 0, (int) (iK * f7), (int) (iK2 * f7));
        lottieComposition.k = fI2;
        lottieComposition.l = fI;
        lottieComposition.m = fI3;
        lottieComposition.i = arrayList2;
        lottieComposition.h = longSparseArray;
        lottieComposition.c = map2;
        lottieComposition.d = map3;
        lottieComposition.g = sparseArrayCompat2;
        lottieComposition.e = map4;
        lottieComposition.f = arrayList3;
        return lottieComposition;
    }
}
