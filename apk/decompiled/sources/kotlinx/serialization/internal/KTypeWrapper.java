package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/internal/KTypeWrapper;", "Lkotlin/reflect/KType;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class KTypeWrapper implements KType {
    public final KType f;

    public KTypeWrapper(KType kType) {
        kType.getClass();
        this.f = kType;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: b */
    public final List getG() {
        return this.f.getG();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        KTypeWrapper kTypeWrapper = obj instanceof KTypeWrapper ? (KTypeWrapper) obj : null;
        KType kType = kTypeWrapper != null ? kTypeWrapper.f : null;
        KType kType2 = this.f;
        if (!Intrinsics.a(kType2, kType)) {
            return false;
        }
        KClassifier f = kType2.getF();
        if (f instanceof KClass) {
            KType kType3 = obj instanceof KType ? (KType) obj : null;
            KClassifier f2 = kType3 != null ? kType3.getF() : null;
            if (f2 != null && (f2 instanceof KClass)) {
                return JvmClassMappingKt.a((KClass) f).equals(JvmClassMappingKt.a((KClass) f2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    public final boolean h() {
        return this.f.h();
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: m */
    public final KClassifier getF() {
        return this.f.getF();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f;
    }
}
