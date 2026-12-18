package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import defpackage.l;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public enum ToNumberPolicy implements ToNumberStrategy {
    f { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberStrategy
        public final Number a(JsonReader jsonReader) {
            return Double.valueOf(jsonReader.O());
        }
    },
    g { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberStrategy
        public final Number a(JsonReader jsonReader) {
            return new LazilyParsedNumber(jsonReader.n0());
        }
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF16 { // from class: com.google.gson.ToNumberPolicy.3
        @Override // com.google.gson.ToNumberStrategy
        public final Number a(JsonReader jsonReader) throws IOException {
            String strN0 = jsonReader.n0();
            try {
                try {
                    return Long.valueOf(Long.parseLong(strN0));
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strN0);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!jsonReader.g) {
                            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + jsonReader.s());
                        }
                    }
                    return dValueOf;
                }
            } catch (NumberFormatException e) {
                StringBuilder sbS = l.s("Cannot parse ", strN0, "; at path ");
                sbS.append(jsonReader.s());
                throw new JsonParseException(sbS.toString(), e);
            }
        }
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF21 { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberStrategy
        public final Number a(JsonReader jsonReader) throws IOException {
            String strN0 = jsonReader.n0();
            try {
                return new BigDecimal(strN0);
            } catch (NumberFormatException e) {
                StringBuilder sbS = l.s("Cannot parse ", strN0, "; at path ");
                sbS.append(jsonReader.s());
                throw new JsonParseException(sbS.toString(), e);
            }
        }
    }
}
