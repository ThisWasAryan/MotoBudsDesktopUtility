package kotlin.reflect;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeParameterBase;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeParameterReference;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TypesJVMKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                KVariance kVariance = KVariance.f;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KVariance kVariance2 = KVariance.f;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                KVariance kVariance3 = KVariance.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        Sequence sequenceF = SequencesKt.f(type, TypesJVMKt$typeToString$unwrap$1.n);
        StringBuilder sb = new StringBuilder();
        sb.append(((Class) SequencesKt.j(sequenceF)).getName());
        Iterator a = sequenceF.getA();
        int i = 0;
        while (a.hasNext()) {
            a.next();
            i++;
            if (i < 0) {
                CollectionsKt.d0();
                throw null;
            }
        }
        sb.append(StringsKt.L(i, "[]"));
        return sb.toString();
    }

    public static final Type b(KType kType, boolean z) {
        KClassifier f = kType.getF();
        if (f instanceof KTypeParameter) {
            if (!(f instanceof KTypeParameterBase)) {
                return new ObsoleteFallbackTypeVariableImpl((KTypeParameter) f);
            }
            KTypeParameterBase kTypeParameterBase = (KTypeParameterBase) f;
            GenericDeclaration genericDeclaration = (GenericDeclaration) kTypeParameterBase.g.getValue();
            if (genericDeclaration == null) {
                throw new UnsupportedOperationException("javaType is not supported for this type: " + kType);
            }
            TypeVariable<?>[] typeParameters = genericDeclaration.getTypeParameters();
            typeParameters.getClass();
            TypeVariable<?> typeVariable = null;
            boolean z2 = false;
            for (TypeVariable<?> typeVariable2 : typeParameters) {
                if (Intrinsics.a(typeVariable2.getName(), ((TypeParameterReference) kTypeParameterBase).h)) {
                    if (z2) {
                        j.x("Array contains more than one matching element.");
                        return null;
                    }
                    z2 = true;
                    typeVariable = typeVariable2;
                }
            }
            if (z2) {
                typeVariable.getClass();
                return typeVariable;
            }
            j.z("Array contains no element matching the predicate.");
            return null;
        }
        if (!(f instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
        }
        KClass kClass = (KClass) f;
        Class clsB = z ? JvmClassMappingKt.b(kClass) : JvmClassMappingKt.a(kClass);
        List g = kType.getG();
        if (g.isEmpty()) {
            return clsB;
        }
        if (!clsB.isArray()) {
            return c(clsB, g);
        }
        if (clsB.getComponentType().isPrimitive()) {
            return clsB;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.X(g);
        if (kTypeProjection == null) {
            y5.p(kType, "kotlin.Array must have exactly one type argument: ");
            return null;
        }
        KVariance kVariance = kTypeProjection.a;
        KType kType2 = kTypeProjection.b;
        int i = kVariance == null ? -1 : WhenMappings.a[kVariance.ordinal()];
        if (i == -1 || i == 1) {
            return clsB;
        }
        if (i != 2 && i != 3) {
            y5.d();
            return null;
        }
        kType2.getClass();
        Type typeB = b(kType2, false);
        return typeB instanceof Class ? clsB : new GenericArrayTypeImpl(typeB);
    }

    public static final Type c(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(d((KTypeProjection) it.next()));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.o(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(d((KTypeProjection) it2.next()));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeC = c(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.o(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(d((KTypeProjection) it3.next()));
        }
        return new ParameterizedTypeImpl(cls, typeC, arrayList3);
    }

    public static final Type d(KTypeProjection kTypeProjection) {
        KVariance kVariance = kTypeProjection.a;
        if (kVariance == null) {
            return WildcardTypeImpl.h;
        }
        KType kType = kTypeProjection.b;
        kType.getClass();
        int iOrdinal = kVariance.ordinal();
        if (iOrdinal == 0) {
            return b(kType, true);
        }
        if (iOrdinal == 1) {
            return new WildcardTypeImpl(null, b(kType, true));
        }
        if (iOrdinal == 2) {
            return new WildcardTypeImpl(b(kType, true), null);
        }
        y5.d();
        return null;
    }
}
