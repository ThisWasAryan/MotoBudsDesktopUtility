package com.motorola.metrics.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g8;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/common/JsonCodec;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JsonCodec {
    public static final Json a = JsonKt.a(new g8(11));

    public static Object a(String str, KSerializer kSerializer) {
        kSerializer.getClass();
        return a.a(kSerializer, str);
    }

    public static String b(KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        return a.b(kSerializer, obj);
    }
}
