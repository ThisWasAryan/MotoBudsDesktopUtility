package com.google.gson.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonToken {
    public static final JsonToken f;
    public static final JsonToken g;
    public static final JsonToken h;
    public static final JsonToken i;
    public static final JsonToken j;
    public static final JsonToken k;
    public static final JsonToken l;
    public static final JsonToken m;
    public static final JsonToken n;
    public static final JsonToken o;
    public static final /* synthetic */ JsonToken[] p;

    static {
        JsonToken jsonToken = new JsonToken("BEGIN_ARRAY", 0);
        f = jsonToken;
        JsonToken jsonToken2 = new JsonToken("END_ARRAY", 1);
        g = jsonToken2;
        JsonToken jsonToken3 = new JsonToken("BEGIN_OBJECT", 2);
        h = jsonToken3;
        JsonToken jsonToken4 = new JsonToken("END_OBJECT", 3);
        i = jsonToken4;
        JsonToken jsonToken5 = new JsonToken("NAME", 4);
        j = jsonToken5;
        JsonToken jsonToken6 = new JsonToken("STRING", 5);
        k = jsonToken6;
        JsonToken jsonToken7 = new JsonToken("NUMBER", 6);
        l = jsonToken7;
        JsonToken jsonToken8 = new JsonToken("BOOLEAN", 7);
        m = jsonToken8;
        JsonToken jsonToken9 = new JsonToken("NULL", 8);
        n = jsonToken9;
        JsonToken jsonToken10 = new JsonToken("END_DOCUMENT", 9);
        o = jsonToken10;
        p = new JsonToken[]{jsonToken, jsonToken2, jsonToken3, jsonToken4, jsonToken5, jsonToken6, jsonToken7, jsonToken8, jsonToken9, jsonToken10};
    }

    public static JsonToken valueOf(String str) {
        return (JsonToken) Enum.valueOf(JsonToken.class, str);
    }

    public static JsonToken[] values() {
        return (JsonToken[]) p.clone();
    }
}
