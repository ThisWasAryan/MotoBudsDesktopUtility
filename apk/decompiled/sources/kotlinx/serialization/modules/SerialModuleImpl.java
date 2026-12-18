package kotlinx.serialization.modules;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/modules/SerialModuleImpl;", "Lkotlinx/serialization/modules/SerializersModule;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SerialModuleImpl extends SerializersModule {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;
    public final boolean f;

    public SerialModuleImpl(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final void a(SerializersModuleCollector serializersModuleCollector) {
        for (Map.Entry entry : this.a.entrySet()) {
            KClass kClass = (KClass) entry.getKey();
            ContextualProvider contextualProvider = (ContextualProvider) entry.getValue();
            if (contextualProvider instanceof ContextualProvider.Argless) {
                kClass.getClass();
                serializersModuleCollector.d(kClass, ((ContextualProvider.Argless) contextualProvider).a);
            } else {
                if (!(contextualProvider instanceof ContextualProvider.WithTypeArguments)) {
                    y5.d();
                    return;
                }
                serializersModuleCollector.e(kClass, ((ContextualProvider.WithTypeArguments) contextualProvider).a);
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            KClass kClass2 = (KClass) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                KClass kClass3 = (KClass) entry3.getKey();
                KSerializer kSerializer = (KSerializer) entry3.getValue();
                kClass2.getClass();
                kClass3.getClass();
                kSerializer.getClass();
                serializersModuleCollector.b(kClass2, kClass3, kSerializer);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            KClass kClass4 = (KClass) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            kClass4.getClass();
            function1.getClass();
            TypeIntrinsics.c(1, function1);
            serializersModuleCollector.a(kClass4, function1);
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            KClass kClass5 = (KClass) entry5.getKey();
            Function1 function2 = (Function1) entry5.getValue();
            kClass5.getClass();
            function2.getClass();
            TypeIntrinsics.c(1, function2);
            serializersModuleCollector.c(kClass5, function2);
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final KSerializer b(KClass kClass, List list) {
        kClass.getClass();
        list.getClass();
        ContextualProvider contextualProvider = (ContextualProvider) this.a.get(kClass);
        KSerializer kSerializerA = contextualProvider != null ? contextualProvider.a(list) : null;
        if (kSerializerA instanceof KSerializer) {
            return kSerializerA;
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final DeserializationStrategy d(String str, KClass kClass) {
        kClass.getClass();
        Map map = (Map) this.d.get(kClass);
        KSerializer kSerializer = map != null ? (KSerializer) map.get(str) : null;
        if (!(kSerializer instanceof KSerializer)) {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        Object obj = this.e.get(kClass);
        Function1 function1 = TypeIntrinsics.d(1, obj) ? (Function1) obj : null;
        if (function1 != null) {
            return (DeserializationStrategy) function1.i(str);
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final SerializationStrategy e(KClass kClass, Object obj) {
        kClass.getClass();
        obj.getClass();
        if (kClass.p(obj)) {
            Map map = (Map) this.b.get(kClass);
            KSerializer kSerializer = map != null ? (KSerializer) map.get(Reflection.a(obj.getClass())) : null;
            KSerializer kSerializer2 = kSerializer instanceof SerializationStrategy ? kSerializer : null;
            if (kSerializer2 != null) {
                return kSerializer2;
            }
            Object obj2 = this.c.get(kClass);
            Function1 function1 = TypeIntrinsics.d(1, obj2) ? (Function1) obj2 : null;
            if (function1 != null) {
                return (SerializationStrategy) function1.i(obj);
            }
        }
        return null;
    }
}
