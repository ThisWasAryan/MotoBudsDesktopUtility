package com.motorola.otalib.common.metaData.builder;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.platform.OTALogger;
import defpackage.g8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/metaData/builder/MetaDataBuilder;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetaDataBuilder {
    public static final Json a = JsonKt.a(new g8(17));

    public static MetaData a(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            Json json = a;
            json.getClass();
            return (MetaData) json.a(MetaData.INSTANCE.serializer(), str);
        } catch (Exception e) {
            OTALogger.b("MetaDataBuilder", "MetaDataBuilder parse(String) error: " + e);
            return null;
        }
    }

    public static String b(MetaData metaData) {
        try {
            return a.b(MetaData.INSTANCE.serializer(), metaData);
        } catch (Exception e) {
            OTALogger.b("MetaDataBuilder", "MetaDataBuilder serialization error: " + e);
            return "{}";
        }
    }
}
