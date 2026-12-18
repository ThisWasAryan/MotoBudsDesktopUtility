package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements KMutableProperty1 {
    @Override // kotlin.reflect.KProperty1
    public final KProperty1.Getter a() {
        return ((KMutableProperty1) v()).a();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.KMutableProperty1
    public final KMutableProperty1.Setter l() {
        return ((KMutableProperty1) v()).l();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable s() {
        Reflection.a.getClass();
        return this;
    }
}
