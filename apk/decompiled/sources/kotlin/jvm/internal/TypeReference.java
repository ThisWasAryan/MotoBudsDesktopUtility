package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import defpackage.xb;
import java.util.List;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KVariance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class TypeReference implements KType {
    public final KClassifier f;
    public final List g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lkotlin/jvm/internal/TypeReference$Companion;", "", "", "IS_MARKED_NULLABLE", "I", "IS_MUTABLE_COLLECTION_TYPE", "IS_NOTHING_TYPE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KVariance kVariance = KVariance.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                KVariance kVariance2 = KVariance.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TypeReference(KClassifier kClassifier, List list, int i) {
        kClassifier.getClass();
        list.getClass();
        this.f = kClassifier;
        this.g = list;
        this.h = i;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getG() {
        return this.g;
    }

    public final String d(boolean z) {
        String name;
        KClassifier kClassifier = this.f;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        Class clsA = kClass != null ? JvmClassMappingKt.a(kClass) : null;
        if (clsA == null) {
            name = kClassifier.toString();
        } else if ((this.h & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsA.isArray()) {
            name = (z && clsA.isPrimitive()) ? JvmClassMappingKt.b((KClass) kClassifier).getName() : clsA.getName();
        } else if (clsA.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsA.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsA.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsA.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsA.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsA.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsA.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsA.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return e3.l(name, this.g.isEmpty() ? "" : CollectionsKt.D(this.g, ", ", "<", ">", new xb(this), 24), h() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeReference)) {
            return false;
        }
        TypeReference typeReference = (TypeReference) obj;
        return Intrinsics.a(this.f, typeReference.f) && Intrinsics.a(this.g, typeReference.g) && this.h == typeReference.h;
    }

    @Override // kotlin.reflect.KType
    public final boolean h() {
        return (this.h & 1) != 0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + l.f(this.g, this.f.hashCode() * 31, 31);
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: m, reason: from getter */
    public final KClassifier getF() {
        return this.f;
    }

    public final String toString() {
        return d(false).concat(" (Kotlin reflection is not available)");
    }
}
