package kotlinx.serialization.modules;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/modules/SerializersModuleBuilder;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SerializersModuleBuilder implements SerializersModuleCollector {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean f;

    public static void g(SerializersModuleBuilder serializersModuleBuilder, KClass kClass, ContextualProvider contextualProvider) {
        HashMap map = serializersModuleBuilder.a;
        kClass.getClass();
        ContextualProvider contextualProvider2 = (ContextualProvider) map.get(kClass);
        if (contextualProvider2 != null && !contextualProvider2.equals(contextualProvider)) {
            throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + kClass + " already registered in this module");
        }
        map.put(kClass, contextualProvider);
        if (JvmClassMappingKt.a(kClass).isInterface()) {
            serializersModuleBuilder.f = true;
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void a(KClass kClass, Function1 function1) {
        HashMap map = this.c;
        Function1 function2 = (Function1) map.get(kClass);
        if (function2 == null || function2.equals(function1)) {
            map.put(kClass, function1);
        } else {
            j.p("Default serializers provider for ", kClass, " is already registered: ", function2);
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void b(KClass kClass, KClass kClass2, KSerializer kSerializer) {
        Object next;
        KClass kClass3;
        String a = kSerializer.getB().getB();
        HashMap map = this.b;
        Object map2 = map.get(kClass);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(kClass, map2);
        }
        Map map3 = (Map) map2;
        HashMap map4 = this.d;
        Object map5 = map4.get(kClass);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(kClass, map5);
        }
        Map map6 = (Map) map5;
        KSerializer kSerializer2 = (KSerializer) map3.get(kClass2);
        if (kSerializer2 != null && !kSerializer2.equals(kSerializer)) {
            throw new SerializerAlreadyRegisteredException("Serializer for " + kClass2 + " already registered in the scope of " + kClass);
        }
        KSerializer kSerializer3 = (KSerializer) map6.get(a);
        if (kSerializer3 == null || kSerializer3.equals(kSerializer)) {
            map3.put(kClass2, kSerializer);
            map6.put(a, kSerializer);
            return;
        }
        Set setEntrySet = map3.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() != kSerializer3);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (kClass3 = (KClass) entry.getKey()) == null) {
            h9.y(a, " is registered in the module but no Kotlin class is associated with it.", "Name ");
            return;
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + kClass + "' have the same serial name '" + a + "': " + kSerializer + " for '" + kClass2 + "' and " + kSerializer3 + " for '" + kClass3 + '\'');
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void c(KClass kClass, Function1 function1) {
        HashMap map = this.e;
        Function1 function2 = (Function1) map.get(kClass);
        if (function2 == null || function2.equals(function1)) {
            map.put(kClass, function1);
        } else {
            j.p("Default deserializers provider for ", kClass, " is already registered: ", function2);
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void d(KClass kClass, KSerializer kSerializer) {
        g(this, kClass, new ContextualProvider.Argless(kSerializer));
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final void e(KClass kClass, Function1 function1) {
        kClass.getClass();
        g(this, kClass, new ContextualProvider.WithTypeArguments(function1));
    }

    public final SerialModuleImpl f() {
        return new SerialModuleImpl(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
