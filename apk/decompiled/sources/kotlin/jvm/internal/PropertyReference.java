package kotlin.jvm.internal;

import defpackage.l;
import defpackage.y5;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference extends CallableReference implements KProperty {
    public final boolean m;

    public PropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.m = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return t().equals(propertyReference.t()) && this.i.equals(propertyReference.i) && this.j.equals(propertyReference.j) && Intrinsics.a(this.g, propertyReference.g);
        }
        if (obj instanceof KProperty) {
            return obj.equals(u());
        }
        return false;
    }

    public final int hashCode() {
        return this.j.hashCode() + l.e(this.i, t().hashCode() * 31, 31);
    }

    public final String toString() {
        KCallable kCallableU = u();
        return kCallableU != this ? kCallableU.toString() : l.p(new StringBuilder("property "), this.i, " (Kotlin reflection is not available)");
    }

    public final KCallable u() {
        if (this.m) {
            return this;
        }
        KCallable kCallable = this.f;
        if (kCallable != null) {
            return kCallable;
        }
        KCallable kCallableS = s();
        this.f = kCallableS;
        return kCallableS;
    }

    public final KProperty v() {
        if (this.m) {
            y5.s("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        KCallable kCallableU = u();
        if (kCallableU != this) {
            return (KProperty) kCallableU;
        }
        throw new KotlinReflectionNotSupportedError("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
