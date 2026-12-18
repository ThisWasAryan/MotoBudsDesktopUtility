package kotlin.collections;

import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
class CollectionsKt__CollectionsKt extends CollectionsKt__CollectionsJVMKt {
    public static final List a(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : CollectionsKt.G(list.get(0));
        }
        return EmptyList.f;
    }

    public static final void b(int i, int i2) {
        if (i2 < 0) {
            j.x(e3.j("fromIndex (0) is greater than toIndex (", i2, ")."));
        } else {
            if (i2 <= i) {
                return;
            }
            y5.q(wa.d(i2, i, "toIndex (", ") is greater than size (", ")."));
        }
    }
}
