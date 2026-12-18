package com.airbnb.lottie.parser.moshi;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static /* synthetic */ void a(Object obj, StringBuilder sb) {
        sb.append(" at path ");
        sb.append(obj);
        throw new JsonDataException(sb.toString());
    }
}
