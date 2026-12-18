package com.motorola.otalib.main.checkUpdate.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.common.metaData.builder.MetaDataBuilder;
import com.motorola.otalib.platform.OTALogger;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.StringOpsKt;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"shared-1.03.035_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CheckResponseBuilderKt {
    public static final Boolean a(JsonElement jsonElement) {
        Integer numD0;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
            Boolean boolB = StringOpsKt.b(jsonPrimitive.getH());
            if (boolB != null) {
                return boolB;
            }
            boolean z = jsonPrimitive instanceof JsonNull;
            String h = z ? null : jsonPrimitive.getH();
            Boolean boolValueOf = h != null ? Boolean.valueOf(h.equalsIgnoreCase("true")) : null;
            if (boolValueOf != null) {
                return boolValueOf;
            }
            String h2 = z ? null : jsonPrimitive.getH();
            if (h2 != null && (numD0 = StringsKt.d0(h2)) != null) {
                return Boolean.valueOf(numD0.intValue() != 0);
            }
        }
        return null;
    }

    public static final String b(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        return jsonPrimitive.getF() ? jsonPrimitive.getH() : StringsKt.g0(jsonPrimitive.toString(), '\"');
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bf A[PHI: r12
  0x01bf: PHI (r12v21 java.lang.Long) = (r12v9 java.lang.Long), (r12v17 java.lang.Long) binds: [B:109:0x01bd, B:128:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:161:0x024b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0269  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0184  */
    /* JADX WARN: Code duplicated, block: B:91:0x0187  */
    public static final MetaData c(CheckResponse checkResponse) {
        MetaData metaData;
        Object next;
        Object next2;
        String url;
        String url2;
        String md5;
        String version;
        Long lE0;
        long jLongValue;
        String url3;
        String url4;
        String md6;
        Json json = MetaDataBuilder.a;
        JsonObject content = checkResponse.getContent();
        if (content == null) {
            metaData = null;
        } else {
            try {
                Json json2 = MetaDataBuilder.a;
                json2.getClass();
                KSerializer<MetaData> kSerializerSerializer = MetaData.INSTANCE.serializer();
                kSerializerSerializer.getClass();
                metaData = (MetaData) TreeJsonDecoderKt.a(json2, content, kSerializerSerializer);
            } catch (Exception e) {
                OTALogger.b("MetaDataBuilder", "MetaDataBuilder parse(Object) error: " + e);
                metaData = null;
            }
        }
        if (metaData == null) {
            metaData = new MetaData();
        }
        List contentResources = checkResponse.getContentResources();
        if (contentResources == null) {
            contentResources = EmptyList.f;
        }
        Iterator it = contentResources.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List tags = ((ContentResource) next).getTags();
            if (tags != null && !tags.isEmpty()) {
                Iterator it2 = tags.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.w((String) it2.next(), "WIFI", true)) {
                        break loop0;
                    }
                }
            }
        }
        ContentResource contentResource = (ContentResource) next;
        Iterator it3 = contentResources.iterator();
        loop2: while (true) {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            List tags2 = ((ContentResource) next2).getTags();
            if (tags2 != null && !tags2.isEmpty()) {
                Iterator it4 = tags2.iterator();
                while (it4.hasNext()) {
                    if (StringsKt.w((String) it4.next(), "CELL", true)) {
                        break loop2;
                    }
                }
            }
        }
        ContentResource contentResource2 = (ContentResource) next2;
        ContentResource contentResource3 = (ContentResource) CollectionsKt.y(contentResources);
        JsonObject content2 = checkResponse.getContent();
        Boolean boolA = a(content2 != null ? (JsonElement) content2.get("wifionly") : null);
        boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
        JsonObject content3 = checkResponse.getContent();
        Boolean boolA2 = a(content3 != null ? (JsonElement) content3.get("forceOnCellular") : null);
        boolean zBooleanValue2 = boolA2 != null ? boolA2.booleanValue() : false;
        JsonObject content4 = checkResponse.getContent();
        String strB = b(content4 != null ? (JsonElement) content4.get("md5_checksum") : null);
        JsonObject content5 = checkResponse.getContent();
        String strB2 = b(content5 != null ? (JsonElement) content5.get("displayVersion") : null);
        JsonObject content6 = checkResponse.getContent();
        String strB3 = b(content6 != null ? (JsonElement) content6.get("sourceSha1") : null);
        JsonObject content7 = checkResponse.getContent();
        String strB4 = b(content7 != null ? (JsonElement) content7.get("targetSha1") : null);
        String str = "";
        long size = 0;
        if (checkResponse.getContent() == null) {
            if (contentResource == null || (url = contentResource.getUrl()) == null) {
                url = contentResource3 != null ? contentResource3.getUrl() : null;
            }
            if (contentResource2 == null || (url2 = contentResource2.getUrl()) == null) {
                url2 = contentResource3 != null ? contentResource3.getUrl() : null;
            }
            String str2 = (zBooleanValue || url2 == null) ? url : url2;
            if (str2 == null) {
                str2 = "";
            }
            metaData.E(str2);
            metaData.H(url);
            metaData.w(url2);
            metaData.B(contentResource3 != null ? contentResource3.getSize() : 0L);
            metaData.x(contentResource3 != null ? contentResource3.getSize() : 0L);
            if (contentResource3 != null && (version = contentResource3.getVersion()) != null) {
                str = version;
            }
            metaData.F(str);
            metaData.G(zBooleanValue);
            metaData.z(zBooleanValue2);
            if (strB == null) {
                md5 = contentResource3 != null ? contentResource3.getMd5() : null;
            } else {
                md5 = strB;
            }
            metaData.A(md5);
            metaData.y(strB2);
            metaData.C(strB3);
            metaData.D(strB4);
            return metaData;
        }
        String strB5 = b((JsonElement) checkResponse.getContent().get("version"));
        if (strB5 == null) {
            strB5 = b((JsonElement) checkResponse.getContent().get("displayVersion"));
            if (strB5 != null || StringsKt.B(strB5)) {
                strB5 = null;
            }
            if (strB5 == null) {
                strB5 = "";
            }
        } else {
            if (StringsKt.B(strB5)) {
                strB5 = null;
            }
            if (strB5 == null) {
                strB5 = b((JsonElement) checkResponse.getContent().get("displayVersion"));
                if (strB5 != null) {
                    strB5 = null;
                } else {
                    strB5 = null;
                }
                if (strB5 == null) {
                    strB5 = "";
                }
            }
        }
        JsonElement jsonElement = (JsonElement) checkResponse.getContent().get("abMaxChunkSize");
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            lE0 = null;
        } else {
            try {
                lE0 = Long.valueOf(JsonElementKt.h(jsonPrimitive));
            } catch (JsonDecodingException unused) {
                lE0 = null;
            }
            if (lE0 == null) {
                String h = jsonPrimitive instanceof JsonNull ? null : jsonPrimitive.getH();
                if (h != null) {
                    lE0 = StringsKt.e0(h);
                } else {
                    lE0 = null;
                }
            }
        }
        if (lE0 != null) {
            jLongValue = lE0.longValue();
        } else {
            JsonElement jsonElement2 = (JsonElement) checkResponse.getContent().get("size");
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive2 == null) {
                lE0 = null;
            } else {
                try {
                    lE0 = Long.valueOf(JsonElementKt.h(jsonPrimitive2));
                } catch (JsonDecodingException unused2) {
                    lE0 = null;
                }
                if (lE0 == null) {
                    String h2 = jsonPrimitive2 instanceof JsonNull ? null : jsonPrimitive2.getH();
                    if (h2 != null) {
                        lE0 = StringsKt.e0(h2);
                    } else {
                        lE0 = null;
                    }
                }
            }
            if (lE0 != null) {
                jLongValue = lE0.longValue();
            } else {
                jLongValue = 0;
            }
        }
        String strB6 = b((JsonElement) checkResponse.getContent().get("url"));
        if (strB6 == null || StringsKt.B(strB6)) {
            strB6 = null;
        }
        if (contentResource == null || (url3 = contentResource.getUrl()) == null) {
            url3 = contentResource3 != null ? contentResource3.getUrl() : null;
            if (url3 == null) {
                url3 = strB6;
            }
        }
        if (contentResource2 == null || (url4 = contentResource2.getUrl()) == null) {
            url4 = contentResource3 != null ? contentResource3.getUrl() : null;
            if (url4 == null) {
                url4 = strB6;
            }
        }
        if (zBooleanValue) {
            strB6 = url3;
        } else if (zBooleanValue2) {
            strB6 = url4;
        } else if (url3 != null) {
            strB6 = url3;
        } else if (url4 != null) {
            strB6 = url4;
        }
        str = strB6 != null ? strB6 : "";
        if (StringsKt.B(strB5)) {
            if (contentResource3 == null || (strB5 = contentResource3.getVersion()) == null) {
                strB5 = "unknown-version";
            } else {
                if (StringsKt.B(strB5)) {
                    strB5 = null;
                }
                if (strB5 == null) {
                    strB5 = "unknown-version";
                }
            }
        }
        if (jLongValue > 0) {
            size = jLongValue;
        } else if (contentResource3 != null) {
            size = contentResource3.getSize();
        }
        metaData.E(str);
        metaData.H(url3);
        metaData.w(url4);
        metaData.F(strB5);
        metaData.B(size);
        metaData.x(size);
        metaData.G(zBooleanValue);
        metaData.z(zBooleanValue2);
        if (strB == null) {
            md6 = contentResource3 != null ? contentResource3.getMd5() : null;
        } else {
            md6 = strB;
        }
        metaData.A(md6);
        metaData.y(strB2);
        metaData.C(strB3);
        metaData.D(strB4);
        return metaData;
    }
}
