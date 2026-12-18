package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {
    public static final DocumentDataParser a = new DocumentDataParser();
    public static final JsonReader.Options b = JsonReader.Options.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object a(JsonReader jsonReader, float f) {
        jsonReader.c();
        String strF = null;
        DocumentData.Justification justification = DocumentData.Justification.f;
        float fI = 0.0f;
        float fI2 = 0.0f;
        DocumentData.Justification justification2 = justification;
        int iK = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zG = true;
        String strF2 = null;
        float fI3 = 0.0f;
        float fI4 = 0.0f;
        while (jsonReader.f()) {
            switch (jsonReader.O(b)) {
                case 0:
                    strF = jsonReader.F();
                    break;
                case 1:
                    strF2 = jsonReader.F();
                    break;
                case 2:
                    fI3 = (float) jsonReader.i();
                    break;
                case 3:
                    int iK2 = jsonReader.k();
                    justification2 = (iK2 <= 2 && iK2 >= 0) ? DocumentData.Justification.values()[iK2] : justification;
                    break;
                case 4:
                    iK = jsonReader.k();
                    break;
                case 5:
                    fI4 = (float) jsonReader.i();
                    break;
                case 6:
                    fI = (float) jsonReader.i();
                    break;
                case 7:
                    iA = JsonUtils.a(jsonReader);
                    break;
                case 8:
                    iA2 = JsonUtils.a(jsonReader);
                    break;
                case 9:
                    fI2 = (float) jsonReader.i();
                    break;
                case 10:
                    zG = jsonReader.g();
                    break;
                default:
                    jsonReader.R();
                    jsonReader.T();
                    break;
            }
        }
        jsonReader.e();
        DocumentData documentData = new DocumentData();
        documentData.a = strF;
        documentData.b = strF2;
        documentData.c = fI3;
        documentData.d = justification2;
        documentData.e = iK;
        documentData.f = fI4;
        documentData.g = fI;
        documentData.h = iA;
        documentData.i = iA2;
        documentData.j = fI2;
        documentData.k = zG;
        return documentData;
    }
}
