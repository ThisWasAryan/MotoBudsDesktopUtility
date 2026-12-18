package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.os.serialization.serializers.SparseArraySerializer;
import androidx.sqlite.SQLiteStatement;
import com.motorola.metrics.network.RestApiClient;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.iotsdk.provider.SecurityVerification;
import com.motorola.otalib.cdsservice.requestdataobjects.builders.ResourcesRequestBuilder;
import com.motorola.otalib.cdsservice.requestdataobjects.builders.StateRequestBuilder;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.JsonContentTypeMatcher;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.LoggingConfig;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypeMatcher;
import io.ktor.serialization.kotlinx.KotlinxSerializationConverter;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SerializersCacheKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okio.internal.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xb implements Function1 {
    public final /* synthetic */ int f;

    public /* synthetic */ xb(TypeReference typeReference) {
        this.f = 15;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                JsonBuilder jsonBuilder = (JsonBuilder) obj;
                Json json = ResourcesRequestBuilder.a;
                jsonBuilder.getClass();
                jsonBuilder.a = true;
                jsonBuilder.b = true;
                return unit;
            case 1:
                ContentNegotiationConfig contentNegotiationConfig = (ContentNegotiationConfig) obj;
                Lazy lazy = RestApiClient.b;
                contentNegotiationConfig.getClass();
                Json jsonA = JsonKt.a(new xb(5));
                int i2 = JsonSupportKt.a;
                final ContentType contentType = ContentType.Application.a;
                contentType.getClass();
                contentNegotiationConfig.b.add(new ContentNegotiationConfig.ConverterRegistration(new KotlinxSerializationConverter(jsonA), contentType, contentType.b(contentType) ? JsonContentTypeMatcher.a : new ContentTypeMatcher() { // from class: io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig$defaultMatcher$1
                    @Override // io.ktor.http.ContentTypeMatcher
                    public final boolean a(ContentType contentType2) {
                        contentType2.getClass();
                        return contentType2.b(contentType);
                    }
                }));
                return unit;
            case 2:
                HttpRequestRetryConfig httpRequestRetryConfig = (HttpRequestRetryConfig) obj;
                Lazy lazy2 = RestApiClient.b;
                httpRequestRetryConfig.getClass();
                httpRequestRetryConfig.f = 3;
                httpRequestRetryConfig.a = new o4(6);
                httpRequestRetryConfig.c = new z(4, new f1(16));
                return unit;
            case 3:
                HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) obj;
                Lazy lazy3 = RestApiClient.b;
                httpTimeoutConfig.getClass();
                HttpTimeoutConfig.a(180000L);
                httpTimeoutConfig.a = 180000L;
                HttpTimeoutConfig.a(60000L);
                httpTimeoutConfig.b = 60000L;
                return unit;
            case 4:
                LoggingConfig loggingConfig = (LoggingConfig) obj;
                Lazy lazy4 = RestApiClient.b;
                loggingConfig.getClass();
                loggingConfig.d = LogLevel.INFO;
                return unit;
            case 5:
                JsonBuilder jsonBuilder2 = (JsonBuilder) obj;
                Lazy lazy5 = RestApiClient.b;
                jsonBuilder2.getClass();
                jsonBuilder2.b = true;
                jsonBuilder2.d = true;
                return unit;
            case 6:
                List list = (List) obj;
                list.getClass();
                return new SparseArraySerializer((KSerializer) CollectionsKt.w(list));
            case 7:
                Byte b = (Byte) obj;
                b.byteValue();
                Set set = SecurityVerification.a;
                return String.format("%02X", Arrays.copyOf(new Object[]{b}, 1));
            case 8:
                return Boolean.valueOf(obj == null);
            case 9:
                KType kType = (KType) obj;
                kType.getClass();
                KClassifier f = kType.getF();
                if (f instanceof KClass) {
                    return "'" + ((KClass) f).j() + '\'';
                }
                return "'" + kType + '\'';
            case 10:
                KClass kClass = (KClass) obj;
                SerializerCache serializerCache = SerializersCacheKt.a;
                kClass.getClass();
                KSerializer kSerializerC = SerializersKt.c(kClass);
                if (kSerializerC != null) {
                    return kSerializerC;
                }
                if (JvmClassMappingKt.a(kClass).isInterface()) {
                    return new PolymorphicSerializer(kClass);
                }
                return null;
            case 11:
                KClass kClass2 = (KClass) obj;
                SerializerCache serializerCache2 = SerializersCacheKt.a;
                kClass2.getClass();
                KSerializer kSerializerC2 = SerializersKt.c(kClass2);
                if (kSerializerC2 == null) {
                    kSerializerC2 = JvmClassMappingKt.a(kClass2).isInterface() ? new PolymorphicSerializer(kClass2) : null;
                }
                if (kSerializerC2 != null) {
                    return BuiltinSerializersKt.a(kSerializerC2);
                }
                return null;
            case 12:
                JsonBuilder jsonBuilder3 = (JsonBuilder) obj;
                Json json2 = StateRequestBuilder.a;
                jsonBuilder3.getClass();
                jsonBuilder3.a = true;
                jsonBuilder3.b = true;
                return unit;
            case 13:
                SQLiteStatement sQLiteStatement = (SQLiteStatement) obj;
                sQLiteStatement.getClass();
                return Boolean.valueOf(sQLiteStatement.J1());
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                SQLiteStatement sQLiteStatement2 = (SQLiteStatement) obj;
                sQLiteStatement2.getClass();
                SetBuilder setBuilder = new SetBuilder();
                while (sQLiteStatement2.J1()) {
                    setBuilder.add(Integer.valueOf((int) sQLiteStatement2.getLong(0)));
                }
                return SetsKt.a(setBuilder);
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                kTypeProjection.getClass();
                KVariance kVariance = kTypeProjection.a;
                if (kVariance == null) {
                    return "*";
                }
                KType kType2 = kTypeProjection.b;
                TypeReference typeReference = kType2 instanceof TypeReference ? (TypeReference) kType2 : null;
                String strD = typeReference != null ? typeReference.d(true) : String.valueOf(kType2);
                int iOrdinal = kVariance.ordinal();
                if (iOrdinal == 0) {
                    return strD;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strD);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strD);
                }
                y5.d();
                return null;
            case 16:
                Pair pair = (Pair) obj;
                pair.getClass();
                String str = (String) pair.f;
                Object obj2 = pair.g;
                if (obj2 == null) {
                    return str;
                }
                return str + '=' + String.valueOf(obj2);
            case 17:
                JsonBuilder jsonBuilder4 = (JsonBuilder) obj;
                UpdateSessionInfo.Companion companion = UpdateSessionInfo.Companion;
                jsonBuilder4.getClass();
                jsonBuilder4.b = true;
                jsonBuilder4.d = true;
                jsonBuilder4.a = true;
                jsonBuilder4.c = true;
                return unit;
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                Set set2 = Utils.a;
                return String.format("%02X", Arrays.copyOf(new Object[]{b2}, 1));
            default:
                ((ZipEntry) obj).getClass();
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ xb(int i) {
        this.f = i;
    }
}
