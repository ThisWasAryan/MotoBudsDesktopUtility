package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class Reflection {
    public static final ReflectionFactory a;
    public static final KClass[] b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        a = reflectionFactory;
        b = new KClass[0];
    }

    public static ClassReference a(Class cls) {
        a.getClass();
        return new ClassReference(cls);
    }

    public static TypeReference b(Class cls) {
        ClassReference classReferenceA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new TypeReference(classReferenceA, list, 0);
    }

    public static TypeReference c(Class cls, KTypeProjection kTypeProjection) {
        ClassReference classReferenceA = a(cls);
        List listSingletonList = Collections.singletonList(kTypeProjection);
        a.getClass();
        listSingletonList.getClass();
        return new TypeReference(classReferenceA, listSingletonList, 0);
    }

    public static TypeReference d(Class cls, KTypeProjection... kTypeProjectionArr) {
        ClassReference classReferenceA = a(cls);
        List listV = ArraysKt.V(kTypeProjectionArr);
        a.getClass();
        return new TypeReference(classReferenceA, listV, 0);
    }
}
