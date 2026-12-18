package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class MutablePropertyReference1Impl extends MutablePropertyReference1 {
    public MutablePropertyReference1Impl(Class cls, String str, String str2, int i) {
        super(CallableReference.NoReceiver.f, cls, str, str2, i);
    }

    public Object get(Object obj) {
        return a().call();
    }

    public void n(Object obj, Object obj2) {
        l().call();
    }
}
