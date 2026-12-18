package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
interface Writer {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FieldOrder {
        public static final FieldOrder f;
        public static final FieldOrder g;
        public static final /* synthetic */ FieldOrder[] h;

        static {
            FieldOrder fieldOrder = new FieldOrder("ASCENDING", 0);
            f = fieldOrder;
            FieldOrder fieldOrder2 = new FieldOrder("DESCENDING", 1);
            g = fieldOrder2;
            h = new FieldOrder[]{fieldOrder, fieldOrder2};
        }

        public static FieldOrder valueOf(String str) {
            return (FieldOrder) java.lang.Enum.valueOf(FieldOrder.class, str);
        }

        public static FieldOrder[] values() {
            return (FieldOrder[]) h.clone();
        }
    }

    void A(int i, List list, boolean z);

    void B(int i, List list, boolean z);

    void C(int i, List list, boolean z);

    void D(long j, int i);

    void E(int i, float f);

    void F(int i);

    void G(int i, List list, boolean z);

    void H(int i, int i2);

    void I(int i, List list, boolean z);

    void J(long j, int i);

    void K(int i, List list, boolean z);

    void L(int i, List list, boolean z);

    void M(int i, MapEntryLite.Metadata metadata, Map map);

    void N(int i, int i2);

    void O(int i, List list);

    void P(int i, Object obj, Schema schema);

    void a(int i, List list, boolean z);

    void b(int i, int i2);

    void c(int i, Object obj);

    void d(int i, int i2);

    void e(long j, int i);

    void f(int i, List list, boolean z);

    void g(int i, List list, boolean z);

    void h(long j, int i);

    FieldOrder i();

    void j(int i, List list, Schema schema);

    void k(int i, List list);

    void l(int i, List list, Schema schema);

    void m(int i, String str);

    void n(long j, int i);

    void o(int i, Object obj);

    void p(int i, List list, boolean z);

    void q(int i, boolean z);

    void r(int i, int i2);

    void s(int i);

    void t(int i, int i2);

    void u(double d, int i);

    void v(int i, List list, boolean z);

    void w(int i, List list, boolean z);

    void x(int i, ByteString byteString);

    void y(int i, List list, boolean z);

    void z(int i, Object obj, Schema schema);
}
