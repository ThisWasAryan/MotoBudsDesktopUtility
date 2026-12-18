package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.databinding.PropertyChangeRegistry;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.room.InvalidationTracker;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import coil3.disk.DiskCache;
import coil3.disk.UtilsKt;
import com.motorola.buds.core.firmware.FirmwareAssetPaths;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.metrics.models.Environment;
import com.motorola.metrics.models.ErrorMessage;
import com.motorola.metrics.models.MetricItem$$serializer;
import com.motorola.metrics.models.MetricsPayload;
import com.motorola.metrics.repository.LenovoIdRepo;
import com.motorola.otalib.main.Downloader.LibDownloadHandlerKt;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.PublicUtilityMethods;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.MimesKt;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import io.ktor.util.debug.IntellijIdeaDebugDetector;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.TransformingSequence;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonNullSerializer;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitiveSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v5 implements Function0 {
    public final /* synthetic */ int f;

    public /* synthetic */ v5(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        int i = this.f;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                Environment[] environmentArrValues = Environment.values();
                environmentArrValues.getClass();
                return new EnumSerializer("com.motorola.metrics.models.Environment", environmentArrValues);
            case 1:
                return new PropertyChangeRegistry();
            case 2:
                ErrorMessage.Companion companion = ErrorMessage.INSTANCE;
                return new ArrayListSerializer(StringSerializer.a);
            case 3:
                Lazy lazy = FileContentTypeKt.a;
                CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
                List list = (List) MimesKt.a.getValue();
                list.getClass();
                caseInsensitiveMap.putAll(FileContentTypeKt.a(new CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1(list)));
                return caseInsensitiveMap;
            case 4:
                Lazy lazy2 = FileContentTypeKt.a;
                List list2 = (List) MimesKt.a.getValue();
                list2.getClass();
                return FileContentTypeKt.a(new TransformingSequence(new CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1(list2), new u4(11)));
            case 5:
                FirmwareAssetPaths.Companion companion2 = FirmwareAssetPaths.Companion;
                return new ArrayListSerializer(IntSerializer.a);
            case 6:
                FirmwareAssetPaths.Companion companion3 = FirmwareAssetPaths.Companion;
                return new ArrayListSerializer(IntSerializer.a);
            case 7:
                FirmwareUpgradeData.Companion companion4 = FirmwareUpgradeData.INSTANCE;
                StringSerializer stringSerializer = StringSerializer.a;
                return new LinkedHashMapSerializer(stringSerializer, stringSerializer);
            case 8:
                String[] strArr = FrameworkSQLiteDatabase.g;
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 9:
                try {
                    String[] strArr2 = FrameworkSQLiteDatabase.g;
                    Method method = (Method) FrameworkSQLiteDatabase.i.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 10:
                GMTDate.Companion companion5 = GMTDate.INSTANCE;
                WeekDay[] weekDayArrValues = WeekDay.values();
                weekDayArrValues.getClass();
                return new EnumSerializer("io.ktor.util.date.WeekDay", weekDayArrValues);
            case 11:
                GMTDate.Companion companion6 = GMTDate.INSTANCE;
                Month[] monthArrValues = Month.values();
                monthArrValues.getClass();
                return new EnumSerializer("io.ktor.util.date.Month", monthArrValues);
            case 12:
                return new UnlimitedCacheStorage();
            case 13:
                return AttributesJvmKt.a();
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                return new ArrayList();
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                return new ArrayList();
            case 16:
                return new LinkedHashMap();
            case 17:
                return (DiskCache) UtilsKt.a.getValue();
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                InstallStatusInfo.Companion companion7 = InstallStatusInfo.Companion;
                return PublicUtilityMethods.OtaState.INSTANCE.serializer();
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                InstallStatusInfo.Companion companion8 = InstallStatusInfo.Companion;
                return PublicUtilityMethods.STATUS_CODE.INSTANCE.serializer();
            case 20:
                return Boolean.valueOf(IntellijIdeaDebugDetector.a());
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                return unit;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                JsonElementSerializer jsonElementSerializer = JsonElementSerializer.a;
                return JsonPrimitiveSerializer.b;
            case 24:
                JsonElementSerializer jsonElementSerializer2 = JsonElementSerializer.a;
                return JsonNullSerializer.b;
            case 25:
                JsonElementSerializer jsonElementSerializer3 = JsonElementSerializer.a;
                return JsonObjectSerializer.b;
            case 26:
                JsonElementSerializer jsonElementSerializer4 = JsonElementSerializer.a;
                return JsonArraySerializer.b;
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                DefaultIoScheduler defaultIoScheduler = LibDownloadHandlerKt.a;
                CompletableJob completableJobB = SupervisorKt.b();
                defaultIoScheduler.getClass();
                return CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, completableJobB));
            case 28:
                MetricsPayload.Companion companion9 = MetricsPayload.INSTANCE;
                return new ArrayListSerializer(MetricItem$$serializer.INSTANCE);
            default:
                return new LenovoIdRepo();
        }
    }

    public /* synthetic */ v5(InvalidationTracker invalidationTracker, int i) {
        this.f = i;
    }
}
