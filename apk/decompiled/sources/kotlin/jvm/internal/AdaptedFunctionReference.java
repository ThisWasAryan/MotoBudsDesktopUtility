package kotlin.jvm.internal;

import defpackage.l;
import java.io.Serializable;
import kotlin.SinceKotlin;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
public class AdaptedFunctionReference implements FunctionBase, Serializable {
    public final Object f;
    public final Class g;
    public final String h;
    public final String i;
    public final boolean j;
    public final int k;
    public final int l;

    public AdaptedFunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.f = obj;
        this.g = cls;
        this.h = str;
        this.i = str2;
        this.j = (i2 & 1) == 1;
        this.k = i;
        this.l = i2 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.j == adaptedFunctionReference.j && this.k == adaptedFunctionReference.k && this.l == adaptedFunctionReference.l && Intrinsics.a(this.f, adaptedFunctionReference.f) && Intrinsics.a(this.g, adaptedFunctionReference.g) && this.h.equals(adaptedFunctionReference.h) && this.i.equals(adaptedFunctionReference.i);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.k;
    }

    public final int hashCode() {
        Object obj = this.f;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.g;
        return ((((l.e(this.i, l.e(this.h, (iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31), 31) + (this.j ? 1231 : 1237)) * 31) + this.k) * 31) + this.l;
    }

    public final String toString() {
        Reflection.a.getClass();
        return ReflectionFactory.a(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptedFunctionReference(Class cls, String str) {
        this(0, CallableReference.NoReceiver.f, cls, "<init>", str, 0);
        Object obj = CallableReference.l;
    }
}
