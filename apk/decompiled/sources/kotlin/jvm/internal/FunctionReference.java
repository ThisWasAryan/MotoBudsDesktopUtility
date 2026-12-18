package kotlin.jvm.internal;

import defpackage.l;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class FunctionReference extends CallableReference implements FunctionBase, KFunction {
    public final int m;

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.m = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return this.i.equals(functionReference.i) && this.j.equals(functionReference.j) && Intrinsics.a(this.g, functionReference.g) && Intrinsics.a(t(), functionReference.t());
        }
        if (!(obj instanceof KFunction)) {
            return false;
        }
        KCallable kCallable = this.f;
        if (kCallable == null) {
            s();
            this.f = this;
            this = this;
        } else {
            r2 = kCallable;
        }
        return obj.equals(r2);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.m;
    }

    public int hashCode() {
        return this.j.hashCode() + l.e(this.i, t() == null ? 0 : t().hashCode() * 31, 31);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable s() {
        Reflection.a.getClass();
        return this;
    }

    public String toString() {
        KCallable kCallable = this.f;
        if (kCallable == null) {
            s();
            this.f = this;
            kCallable = this;
        }
        if (kCallable != this) {
            return kCallable.toString();
        }
        String str = this.i;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : l.k("function ", str, " (Kotlin reflection is not available)");
    }
}
