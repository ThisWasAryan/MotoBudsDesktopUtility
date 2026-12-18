package kotlinx.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.ic;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-core"}, k = 5, mv = {2, 3, 0}, xi = WindowInsetsSides.e, xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension
final /* synthetic */ class SerializersKt__SerializersKt {
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1 A[RETURN] */
    public static final KSerializer a(SerializersModule serializersModule, KType kType, boolean z) {
        KSerializer kSerializerA;
        KSerializer kSerializerB;
        KSerializer polymorphicSerializer;
        KClass kClassC = Platform_commonKt.c(kType);
        boolean zH = kType.h();
        List<KTypeProjection> g = kType.getG();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(g, 10));
        for (KTypeProjection kTypeProjection : g) {
            kTypeProjection.getClass();
            KType kType2 = kTypeProjection.b;
            if (kType2 == null) {
                h9.w(kType2, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(kType2);
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List list = EmptyList.f;
        if (zIsEmpty) {
            if (!JvmClassMappingKt.a(kClassC).isInterface() || serializersModule.b(kClassC, list) == null) {
                SerializerCache serializerCache = SerializersCacheKt.a;
                if (zH) {
                    kSerializerA = SerializersCacheKt.b.a(kClassC);
                } else {
                    kSerializerA = SerializersCacheKt.a.a(kClassC);
                    if (kSerializerA == null) {
                        kSerializerA = null;
                    }
                }
            } else {
                kSerializerA = null;
            }
        } else if (serializersModule.getF()) {
            kSerializerA = null;
        } else {
            SerializerCache serializerCache2 = SerializersCacheKt.a;
            Object objA = !zH ? SerializersCacheKt.c.a(kClassC, arrayList) : SerializersCacheKt.d.a(kClassC, arrayList);
            if (objA instanceof Result.Failure) {
                objA = null;
            }
            kSerializerA = (KSerializer) objA;
        }
        if (kSerializerA != null) {
            return kSerializerA;
        }
        if (arrayList.isEmpty()) {
            kSerializerB = SerializersKt.c(kClassC);
            if (kSerializerB == null && (kSerializerB = serializersModule.b(kClassC, list)) == null) {
                if (JvmClassMappingKt.a(kClassC).isInterface()) {
                    polymorphicSerializer = new PolymorphicSerializer(kClassC);
                    kSerializerB = polymorphicSerializer;
                } else {
                    kSerializerB = null;
                }
            }
            if (kSerializerB != null) {
                if (zH) {
                    return BuiltinSerializersKt.a(kSerializerB);
                }
                return kSerializerB;
            }
        } else {
            ArrayList arrayListE = SerializersKt.e(serializersModule, arrayList, z);
            if (arrayListE != null) {
                KSerializer kSerializerA2 = SerializersKt.a(kClassC, arrayListE, new ic(arrayList, 0));
                if (kSerializerA2 == null) {
                    kSerializerB = serializersModule.b(kClassC, arrayListE);
                    if (kSerializerB == null) {
                        if (JvmClassMappingKt.a(kClassC).isInterface()) {
                            polymorphicSerializer = new PolymorphicSerializer(kClassC);
                            kSerializerB = polymorphicSerializer;
                        } else {
                            kSerializerB = null;
                        }
                    }
                } else {
                    kSerializerB = kSerializerA2;
                }
                if (kSerializerB != null) {
                    if (zH) {
                        return BuiltinSerializersKt.a(kSerializerB);
                    }
                    return kSerializerB;
                }
            }
        }
        return null;
    }
}
