package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
abstract class BinaryReader implements Reader {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryReader$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.u.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.v.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.x.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SafeHeapReader extends BinaryReader {
        public static void R(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (i != 0) {
                throw InvalidProtocolBufferException.c();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final String A() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int B() {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void C(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void D(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final ByteString E() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void F(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof FloatArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int G() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void H(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final boolean I() {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int J() throws InvalidProtocolBufferException {
            R(5);
            Q(4);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void K(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void L(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof DoubleArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void M(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final long N() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final String O() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void P(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof LongArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        public final void Q(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void a(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof IntArrayList) {
                x();
                throw null;
            }
            x();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final long c() throws InvalidProtocolBufferException {
            R(1);
            Q(8);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final Object d(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(2);
            Protobuf.c.a(cls).i();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void e(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof IntArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void f(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof LongArrayList) {
                y();
                throw null;
            }
            y();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void g(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof IntArrayList) {
                m();
                throw null;
            }
            m();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int h() throws InvalidProtocolBufferException {
            R(5);
            Q(4);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final long j() throws InvalidProtocolBufferException {
            R(1);
            Q(8);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void k(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof LongArrayList) {
                b();
                throw null;
            }
            b();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final Object l(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            R(3);
            Schema schemaA = Protobuf.c.a(cls);
            u(schemaA.i(), schemaA, extensionRegistryLite);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int m() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void n(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof LongArrayList) {
                N();
                throw null;
            }
            N();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void o(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof LongArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void p(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void q(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof IntArrayList) {
                G();
                throw null;
            }
            G();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void r(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof IntArrayList) {
                t();
                throw null;
            }
            t();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final double readDouble() throws InvalidProtocolBufferException {
            R(1);
            Q(8);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final float readFloat() throws InvalidProtocolBufferException {
            R(5);
            Q(4);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void s(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int t() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void u(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            schema.b(obj, this, extensionRegistryLite);
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int v() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void w(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (!(list instanceof IntArrayList)) {
                throw InvalidProtocolBufferException.c();
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final int x() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final long y() throws InvalidProtocolBufferException.InvalidWireTypeException {
            R(0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Reader
        public final void z(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (list instanceof BooleanArrayList) {
                i();
                throw null;
            }
            i();
            throw null;
        }
    }
}
