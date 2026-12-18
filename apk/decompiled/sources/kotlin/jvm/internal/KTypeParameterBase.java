package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.o;
import defpackage.y5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.reflect.KTypeParameter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/jvm/internal/KTypeParameterBase;", "Lkotlin/reflect/KTypeParameter;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class KTypeParameterBase implements KTypeParameter {
    public final ClassReference f;
    public final Lazy g = LazyKt.a(LazyThreadSafetyMode.f, new o(20, this));

    public KTypeParameterBase(ClassReference classReference) {
        this.f = classReference;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof KTypeParameterBase)) {
            return false;
        }
        KTypeParameterBase kTypeParameterBase = (KTypeParameterBase) obj;
        return Intrinsics.a(((TypeParameterReference) this).h, ((TypeParameterReference) kTypeParameterBase).h) && this.f.equals(kTypeParameterBase.f);
    }

    public final int hashCode() {
        return ((TypeParameterReference) this).h.hashCode() + (this.f.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        TypeParameterReference typeParameterReference = (TypeParameterReference) this;
        int iOrdinal = typeParameterReference.i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    y5.d();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(typeParameterReference.h);
        return sb.toString();
    }
}
