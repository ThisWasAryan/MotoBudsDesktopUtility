package defpackage;

import androidx.compose.runtime.Composer;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.metrics.network.RestApiClient;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.HttpParserKt;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CopyableThreadContextElement;
import kotlinx.coroutines.ThreadContextElement;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersCacheKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f1 implements Function2 {
    public final /* synthetic */ int f;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CombinedContext combinedContext;
        int i = this.f;
        Unit unit = Unit.a;
        int i2 = 2;
        int i3 = 1;
        switch (i) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                return Character.valueOf(charSequence.charAt(iIntValue));
            case 1:
                HttpMethod httpMethod = (HttpMethod) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                AsciiCharTree asciiCharTree = CharsKt.a;
                httpMethod.getClass();
                return Character.valueOf(httpMethod.a.charAt(iIntValue2));
            case 2:
                String str = (String) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                str.getClass();
                element.getClass();
                if (str.length() == 0) {
                    return element.toString();
                }
                return str + ", " + element;
            case 3:
                Composer composer = (Composer) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && composer.r()) {
                    composer.v();
                }
                return unit;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                ((String) obj2).getClass();
                return Boolean.valueOf(!str2.equalsIgnoreCase("Content-Length"));
            case 5:
                String str3 = (String) obj;
                str3.getClass();
                ((String) obj2).getClass();
                return Boolean.valueOf(!str3.equalsIgnoreCase("Content-Length"));
            case 6:
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ConcurrentWeakMap.g;
                return obj;
            case 7:
                Pair pair = (Pair) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i4 = ConnectionOptions.e;
                pair.getClass();
                return Character.valueOf(((String) pair.f).charAt(iIntValue3));
            case 8:
                CoroutineContext coroutineContext = (CoroutineContext) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                coroutineContext.getClass();
                element2.getClass();
                CoroutineContext coroutineContextL0 = coroutineContext.l0(element2.getF());
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f;
                if (coroutineContextL0 == emptyCoroutineContext) {
                    return element2;
                }
                ContinuationInterceptor.Key key = ContinuationInterceptor.Key.f;
                ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContextL0.F(key);
                if (continuationInterceptor == null) {
                    combinedContext = new CombinedContext(element2, coroutineContextL0);
                } else {
                    CoroutineContext coroutineContextL1 = coroutineContextL0.l0(key);
                    if (coroutineContextL1 == emptyCoroutineContext) {
                        return new CombinedContext(continuationInterceptor, element2);
                    }
                    combinedContext = new CombinedContext(continuationInterceptor, new CombinedContext(element2, coroutineContextL1));
                }
                return combinedContext;
            case 9:
                return Boolean.valueOf(((Boolean) obj).booleanValue() || (((CoroutineContext.Element) obj2) instanceof CopyableThreadContextElement));
            case 10:
                CoroutineContext coroutineContext2 = (CoroutineContext) obj;
                CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                return element3 instanceof CopyableThreadContextElement ? coroutineContext2.G(((CopyableThreadContextElement) element3).Q0()) : coroutineContext2.G(element3);
            case 11:
                return Boolean.valueOf(Intrinsics.a(obj, obj2));
            case 12:
                char cCharValue = ((Character) obj).charValue();
                ((Integer) obj2).intValue();
                Set set = HttpParserKt.a;
                return Boolean.valueOf(cCharValue == ' ');
            case 13:
                char cCharValue2 = ((Character) obj).charValue();
                ((Integer) obj2).intValue();
                Set set2 = HttpParserKt.a;
                return Boolean.valueOf(cCharValue2 == ' ');
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                ((HttpRetryModifyRequestContext) obj).getClass();
                ((HttpRequestBuilder) obj2).getClass();
                return unit;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                int iIntValue4 = ((Integer) obj2).intValue();
                ((HttpRetryDelayContext) obj).getClass();
                return Long.valueOf(Random.f.i() + Math.min((long) (Math.pow(2.0d, iIntValue4 - 1) * 1000.0d), 60000L));
            case 16:
                int iIntValue5 = ((Integer) obj2).intValue();
                Lazy lazy = RestApiClient.b;
                ((HttpRetryDelayContext) obj).getClass();
                return Long.valueOf(((long) iIntValue5) * 3000);
            case 17:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                KClass kClass = (KClass) obj;
                List list = (List) obj2;
                SerializerCache serializerCache = SerializersCacheKt.a;
                kClass.getClass();
                list.getClass();
                ArrayList arrayListE = SerializersKt.e(SerializersModuleKt.a, list, true);
                arrayListE.getClass();
                return SerializersKt.a(kClass, arrayListE, new s7(i3, list));
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                KClass kClass2 = (KClass) obj;
                List list2 = (List) obj2;
                SerializerCache serializerCache2 = SerializersCacheKt.a;
                kClass2.getClass();
                list2.getClass();
                ArrayList arrayListE2 = SerializersKt.e(SerializersModuleKt.a, list2, true);
                arrayListE2.getClass();
                KSerializer kSerializerA = SerializersKt.a(kClass2, arrayListE2, new s7(i2, list2));
                if (kSerializerA != null) {
                    return BuiltinSerializersKt.a(kSerializerA);
                }
                return null;
            case 20:
                CoroutineContext.Element element4 = (CoroutineContext.Element) obj2;
                if (!(element4 instanceof ThreadContextElement)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue6 = num != null ? num.intValue() : 1;
                return iIntValue6 == 0 ? element4 : Integer.valueOf(iIntValue6 + 1);
            default:
                ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                CoroutineContext.Element element5 = (CoroutineContext.Element) obj2;
                if (threadContextElement != null) {
                    return threadContextElement;
                }
                if (element5 instanceof ThreadContextElement) {
                    return (ThreadContextElement) element5;
                }
                return null;
        }
    }

    public /* synthetic */ f1(int i) {
        this.f = i;
    }
}
