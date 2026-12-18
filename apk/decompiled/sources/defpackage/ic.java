package defpackage;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ic implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;

    public /* synthetic */ ic(ArrayList arrayList, int i) {
        this.f = i;
        this.g = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        int i2 = 0;
        ArrayList arrayList = this.g;
        switch (i) {
            case 0:
                return ((KType) arrayList.get(0)).getF();
            default:
                if (arrayList.isEmpty()) {
                    return EmptyList.f;
                }
                if (((CharSequence) CollectionsKt.w(arrayList)).length() == 0 && arrayList.size() > 1) {
                    i2 = 1;
                }
                return arrayList.subList(i2, ((CharSequence) CollectionsKt.E(arrayList)).length() == 0 ? arrayList.size() - 1 : arrayList.size());
        }
    }
}
