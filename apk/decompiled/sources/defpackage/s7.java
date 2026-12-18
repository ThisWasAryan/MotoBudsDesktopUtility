package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersCacheKt;
import kotlinx.serialization.internal.SerializerCache;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s7 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ List g;

    public /* synthetic */ s7(int i, List list) {
        this.f = i;
        this.g = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        List list = this.g;
        switch (i) {
            case 0:
                return list;
            case 1:
                SerializerCache serializerCache = SerializersCacheKt.a;
                return ((KType) list.get(0)).getF();
            default:
                SerializerCache serializerCache2 = SerializersCacheKt.a;
                return ((KType) list.get(0)).getF();
        }
    }
}
