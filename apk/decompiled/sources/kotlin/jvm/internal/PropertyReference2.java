package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference2 extends PropertyReference implements KProperty2 {
    @Override // kotlin.reflect.KProperty2
    public final KProperty2.Getter a() {
        return ((KProperty2) v()).a();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PropertyReference2Impl) this).a().call();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable s() {
        Reflection.a.getClass();
        return this;
    }
}
