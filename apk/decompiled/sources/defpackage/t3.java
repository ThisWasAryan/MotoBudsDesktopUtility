package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appfunctions.internal.AggregatedAppFunctionInventory;
import androidx.appfunctions.internal.ClassUtilsKt;
import androidx.appfunctions.internal.Dependencies;
import androidx.appfunctions.internal.Dispatchers;
import androidx.appfunctions.internal.NullTranslatorSelector;
import androidx.appfunctions.internal.SchemaAppFunctionInventory;
import androidx.appfunctions.internal.TranslatorSelector;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.lenovo.quantum.sdk.apibridge.dataV1.DataContainer;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.BudsInfoType;
import com.motorola.budslib.kmp.sdk.constant.infos.AccountKeyInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChannelIdInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ColorInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.FeatureInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.NameInfo;
import com.motorola.otalib.cdsservice.responsedataobjects.ContentResources;
import com.motorola.otalib.common.metaData.DownloadTimes;
import com.motorola.otalib.main.checkUpdate.builders.CheckResponse;
import com.motorola.otalib.main.checkUpdate.builders.ContentResource;
import com.motorola.otalib.main.checkUpdate.builders.ContentResource$$serializer;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.cache.storage.UnlimitedStorage;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharDirectionality;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.StringSerializer;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t3 implements Function0 {
    public final /* synthetic */ int f;

    public /* synthetic */ t3(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                BudsInfoType.Companion companion = BudsInfoType.h;
                return new FeatureInfo(0, EmptyList.f);
            case 1:
                BudsInfoType.Companion companion2 = BudsInfoType.h;
                NameInfo nameInfo = new NameInfo();
                nameInfo.a = "";
                return nameInfo;
            case 2:
                BudsInfoType.Companion companion3 = BudsInfoType.h;
                return new ColorInfo(-1);
            case 3:
                BudsInfoType.Companion companion4 = BudsInfoType.h;
                return new ChannelIdInfo(-1);
            case 4:
                BudsInfoType.Companion companion5 = BudsInfoType.h;
                AccountKeyInfo accountKeyInfo = new AccountKeyInfo();
                accountKeyInfo.a = null;
                return accountKeyInfo;
            case 5:
                return new UnlimitedStorage();
            case 6:
                List list = CharDirectionality.i;
                int iE = MapsKt.e(CollectionsKt.o(list, 10));
                if (iE < 16) {
                    iE = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iE);
                for (Object obj : (AbstractList) list) {
                    linkedHashMap.put(Integer.valueOf(((CharDirectionality) obj).f), obj);
                }
                return linkedHashMap;
            case 7:
                CheckResponse.Companion companion6 = CheckResponse.Companion;
                return new ArrayListSerializer(ContentResource$$serializer.a);
            case 8:
                return Unit.a;
            case 9:
                return new ByteChannel(false);
            case 10:
                CommonBluetoothDevice.Companion companion7 = CommonBluetoothDevice.INSTANCE;
                return new ArrayListSerializer(StringSerializer.a);
            case 11:
                ContentResource.Companion companion8 = ContentResource.INSTANCE;
                return new ArrayListSerializer(StringSerializer.a);
            case 12:
                com.motorola.otalib.cdsservice.responsedataobjects.ContentResource.Companion companion9 = com.motorola.otalib.cdsservice.responsedataobjects.ContentResource.Companion;
                return new ArrayListSerializer(StringSerializer.a);
            case 13:
                ContentResource.Companion companion10 = ContentResource.INSTANCE;
                StringSerializer stringSerializer = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer, stringSerializer);
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                ContentResources.Companion companion11 = ContentResources.Companion;
                StringSerializer stringSerializer2 = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer2, stringSerializer2);
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                ContentResources.Companion companion12 = ContentResources.Companion;
                StringSerializer stringSerializer3 = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer3, stringSerializer3);
            case 16:
                ContentResources.Companion companion13 = ContentResources.Companion;
                StringSerializer stringSerializer4 = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer4, stringSerializer4);
            case 17:
                Cookie.Companion companion14 = Cookie.INSTANCE;
                CookieEncoding[] cookieEncodingArrValues = CookieEncoding.values();
                cookieEncodingArrValues.getClass();
                return new EnumSerializer("io.ktor.http.CookieEncoding", cookieEncodingArrValues);
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                Cookie.Companion companion15 = Cookie.INSTANCE;
                StringSerializer stringSerializer5 = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer5, BuiltinSerializersKt.a(stringSerializer5));
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                return DataContainer._childSerializers$_anonymous_();
            case 20:
                return DataContainer._childSerializers$_anonymous_$0();
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                return new LinkedHashMap();
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                Lazy lazy = Dependencies.a;
                try {
                    return (TranslatorSelector) ClassUtilsKt.a(TranslatorSelector.class, "", "Impl");
                } catch (Exception unused) {
                    Log.d("AppFunctions", "Cannot find TranslatorSelectorImpl");
                    return new NullTranslatorSelector();
                }
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                Lazy lazy2 = Dependencies.a;
                try {
                    return (SchemaAppFunctionInventory) ClassUtilsKt.a(SchemaAppFunctionInventory.class, "$", "_Impl");
                } catch (Exception unused2) {
                    Log.d("AppFunctions", "Cannot find SchemaAppFunctionInventory implementation");
                    return null;
                }
            case 24:
                Lazy lazy3 = Dependencies.a;
                try {
                    return (AggregatedAppFunctionInventory) ClassUtilsKt.a(AggregatedAppFunctionInventory.class, "$", "_Impl");
                } catch (Exception e) {
                    Log.d("AppFunctions", "Cannot find AggregatedAppFunctionInventory implementation", e);
                    return null;
                }
            case 25:
                Lazy lazy4 = Dependencies.c;
                return ((AggregatedAppFunctionInventory) lazy4.getValue()) != null ? (AggregatedAppFunctionInventory) lazy4.getValue() : (SchemaAppFunctionInventory) Dependencies.b.getValue();
            case 26:
                Lazy lazy5 = Dispatchers.a;
                Handler handler = new Handler(Looper.getMainLooper());
                int i = HandlerDispatcherKt.a;
                return new HandlerContext(handler, null, false);
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                Lazy lazy6 = Dispatchers.a;
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                executorServiceNewSingleThreadExecutor.getClass();
                return new ExecutorCoroutineDispatcherImpl(executorServiceNewSingleThreadExecutor);
            case 28:
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                return LoggerFactory.b("io.ktor.client.plugins.SaveBody");
            default:
                DownloadTimes.Companion companion16 = DownloadTimes.Companion;
                return new ReferenceArraySerializer(Reflection.a(long[].class), LongArraySerializer.c);
        }
    }
}
