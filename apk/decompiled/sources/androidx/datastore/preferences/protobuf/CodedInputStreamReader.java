package androidx.datastore.preferences.protobuf;

import defpackage.j;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class CodedInputStreamReader implements Reader {
    public final CodedInputStream a;
    public int b;
    public int c;
    public int d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedInputStreamReader$1, reason: invalid class name */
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

    public CodedInputStreamReader(CodedInputStream codedInputStream) {
        Internal.a(codedInputStream, "input");
        this.a = codedInputStream;
        codedInputStream.b = this;
    }

    public static void W(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.f();
        }
    }

    public static void X(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.f();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final String A() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int B() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.w();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void C(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void D(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        T(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final ByteString E() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.i();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void F(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof FloatArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iX = codedInputStream.x();
                W(iX);
                int iB = codedInputStream.b() + iX;
                do {
                    list.add(Float.valueOf(codedInputStream.n()));
                } while (codedInputStream.b() < iB);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Float.valueOf(codedInputStream.n()));
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW = codedInputStream.w();
                }
            } while (iW == this.b);
            this.d = iW;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iX2 = codedInputStream.x();
            W(iX2);
            int iB2 = codedInputStream.b() + iX2;
            do {
                floatArrayList.c(codedInputStream.n());
            } while (codedInputStream.b() < iB2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            floatArrayList.c(codedInputStream.n());
            if (codedInputStream.c()) {
                return;
            } else {
                iW2 = codedInputStream.w();
            }
        } while (iW2 == this.b);
        this.d = iW2;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int G() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void H(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iW;
        int i = this.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            Object objI = schema.i();
            Q(objI, schema, extensionRegistryLite);
            schema.c(objI);
            list.add(objI);
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.c() || this.d != 0) {
                return;
            } else {
                iW = codedInputStream.w();
            }
        } while (iW == i);
        this.d = iW;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final boolean I() {
        int i;
        CodedInputStream codedInputStream = this.a;
        if (codedInputStream.c() || (i = this.b) == this.c) {
            return false;
        }
        return codedInputStream.z(i);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int J() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void K(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iW;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            list.add(E());
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.c()) {
                return;
            } else {
                iW = codedInputStream.w();
            }
        } while (iW == this.b);
        this.d = iW;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void L(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof DoubleArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(codedInputStream.j()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iX = codedInputStream.x();
            X(iX);
            int iB = codedInputStream.b() + iX;
            do {
                list.add(Double.valueOf(codedInputStream.j()));
            } while (codedInputStream.b() < iB);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                doubleArrayList.c(codedInputStream.j());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iX2 = codedInputStream.x();
        X(iX2);
        int iB2 = codedInputStream.b() + iX2;
        do {
            doubleArrayList.c(codedInputStream.j());
        } while (codedInputStream.b() < iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void M(List list, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iW;
        int i = this.b;
        if ((i & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            Object objI = schema.i();
            R(objI, schema, extensionRegistryLite);
            schema.c(objI);
            list.add(objI);
            CodedInputStream codedInputStream = this.a;
            if (codedInputStream.c() || this.d != 0) {
                return;
            } else {
                iW = codedInputStream.w();
            }
        } while (iW == i);
        this.d = iW;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final long N() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final String O() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        return this.a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void P(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(codedInputStream.m()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iX = codedInputStream.x();
            X(iX);
            int iB = codedInputStream.b() + iX;
            do {
                list.add(Long.valueOf(codedInputStream.m()));
            } while (codedInputStream.b() < iB);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                longArrayList.c(codedInputStream.m());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iX2 = codedInputStream.x();
        X(iX2);
        int iB2 = codedInputStream.b() + iX2;
        do {
            longArrayList.c(codedInputStream.m());
        } while (codedInputStream.b() < iB2);
    }

    public final void Q(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            schema.b(obj, this, extensionRegistryLite);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.f();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void R(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStream = this.a;
        int iX = codedInputStream.x();
        if (codedInputStream.a >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iG = codedInputStream.g(iX);
        codedInputStream.a++;
        schema.b(obj, this, extensionRegistryLite);
        codedInputStream.a(0);
        codedInputStream.a--;
        codedInputStream.f(iG);
    }

    public final Object S(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (fieldType.ordinal()) {
            case 0:
                return Double.valueOf(readDouble());
            case 1:
                return Float.valueOf(readFloat());
            case 2:
                return Long.valueOf(N());
            case 3:
                return Long.valueOf(b());
            case 4:
                return Integer.valueOf(G());
            case 5:
                return Long.valueOf(c());
            case 6:
                return Integer.valueOf(h());
            case 7:
                return Boolean.valueOf(i());
            case 8:
                return O();
            case 9:
            default:
                j.x("unsupported field type.");
                return null;
            case 10:
                return d(cls, extensionRegistryLite);
            case 11:
                return E();
            case 12:
                return Integer.valueOf(m());
            case 13:
                return Integer.valueOf(t());
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                return Integer.valueOf(J());
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                return Long.valueOf(j());
            case 16:
                return Integer.valueOf(x());
            case 17:
                return Long.valueOf(y());
        }
    }

    public final void T(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iW;
        int iW2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        boolean z2 = list instanceof LazyStringList;
        CodedInputStream codedInputStream = this.a;
        if (!z2 || z) {
            do {
                list.add(z ? O() : A());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW = codedInputStream.w();
                }
            } while (iW == this.b);
            this.d = iW;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.n0(E());
            if (codedInputStream.c()) {
                return;
            } else {
                iW2 = codedInputStream.w();
            }
        } while (iW2 == this.b);
        this.d = iW2;
    }

    public final void U(int i) throws InvalidProtocolBufferException {
        if (this.a.b() != i) {
            throw InvalidProtocolBufferException.g();
        }
    }

    public final void V(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.c();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void a(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.s()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Integer.valueOf(codedInputStream.s()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                intArrayList.c(codedInputStream.s());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            intArrayList.c(codedInputStream.s());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.m();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final Object d(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        V(2);
        Schema schemaA = Protobuf.c.a(cls);
        Object objI = schemaA.i();
        R(objI, schemaA, extensionRegistryLite);
        schemaA.c(objI);
        return objI;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void e(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iX = codedInputStream.x();
                W(iX);
                int iB = codedInputStream.b() + iX;
                do {
                    list.add(Integer.valueOf(codedInputStream.q()));
                } while (codedInputStream.b() < iB);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(codedInputStream.q()));
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW = codedInputStream.w();
                }
            } while (iW == this.b);
            this.d = iW;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iX2 = codedInputStream.x();
            W(iX2);
            int iB2 = codedInputStream.b() + iX2;
            do {
                intArrayList.c(codedInputStream.q());
            } while (codedInputStream.b() < iB2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            intArrayList.c(codedInputStream.q());
            if (codedInputStream.c()) {
                return;
            } else {
                iW2 = codedInputStream.w();
            }
        } while (iW2 == this.b);
        this.d = iW2;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void f(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.t()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Long.valueOf(codedInputStream.t()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                longArrayList.c(codedInputStream.t());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            longArrayList.c(codedInputStream.t());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void g(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.x()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Integer.valueOf(codedInputStream.x()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                intArrayList.c(codedInputStream.x());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            intArrayList.c(codedInputStream.x());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.l();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final boolean i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.h();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final long j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void k(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.y()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Long.valueOf(codedInputStream.y()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                longArrayList.c(codedInputStream.y());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            longArrayList.c(codedInputStream.y());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final Object l(Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(3);
        Schema schemaA = Protobuf.c.a(cls);
        Object objI = schemaA.i();
        Q(objI, schemaA, extensionRegistryLite);
        schemaA.c(objI);
        return objI;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int m() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void n(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(codedInputStream.p()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Long.valueOf(codedInputStream.p()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                longArrayList.c(codedInputStream.p());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            longArrayList.c(codedInputStream.p());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void o(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof LongArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(codedInputStream.r()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iX = codedInputStream.x();
            X(iX);
            int iB = codedInputStream.b() + iX;
            do {
                list.add(Long.valueOf(codedInputStream.r()));
            } while (codedInputStream.b() < iB);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                longArrayList.c(codedInputStream.r());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iX2 = codedInputStream.x();
        X(iX2);
        int iB2 = codedInputStream.b() + iX2;
        do {
            longArrayList.c(codedInputStream.r());
        } while (codedInputStream.b() < iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void p(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        V(2);
        R(obj, schema, extensionRegistryLite);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void q(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.o()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Integer.valueOf(codedInputStream.o()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                intArrayList.c(codedInputStream.o());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            intArrayList.c(codedInputStream.o());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void r(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(codedInputStream.k()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Integer.valueOf(codedInputStream.k()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                intArrayList.c(codedInputStream.k());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            intArrayList.c(codedInputStream.k());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(1);
        return this.a.j();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(5);
        return this.a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void s(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(2);
        CodedInputStream codedInputStream = this.a;
        int iG = codedInputStream.g(codedInputStream.x());
        metadata.getClass();
        Object obj = metadata.c;
        Object objS = "";
        Object objS2 = obj;
        while (true) {
            try {
                int iB = B();
                if (iB == Integer.MAX_VALUE || codedInputStream.c()) {
                    break;
                }
                if (iB == 1) {
                    objS = S(metadata.a, null, null);
                } else if (iB != 2) {
                    try {
                        if (!I()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!I()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objS2 = S(metadata.b, obj.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th) {
                codedInputStream.f(iG);
                throw th;
            }
        }
        map.put(objS, objS2);
        codedInputStream.f(iG);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int t() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.k();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void u(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(3);
        Q(obj, schema, extensionRegistryLite);
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int v() {
        return this.b;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void w(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof IntArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iX = codedInputStream.x();
                W(iX);
                int iB = codedInputStream.b() + iX;
                do {
                    list.add(Integer.valueOf(codedInputStream.l()));
                } while (codedInputStream.b() < iB);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(codedInputStream.l()));
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW = codedInputStream.w();
                }
            } while (iW == this.b);
            this.d = iW;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iX2 = codedInputStream.x();
            W(iX2);
            int iB2 = codedInputStream.b() + iX2;
            do {
                intArrayList.c(codedInputStream.l());
            } while (codedInputStream.b() < iB2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            intArrayList.c(codedInputStream.l());
            if (codedInputStream.c()) {
                return;
            } else {
                iW2 = codedInputStream.w();
            }
        } while (iW2 == this.b);
        this.d = iW2;
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final int x() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final long y() throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(0);
        return this.a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.Reader
    public final void z(List list) throws InvalidProtocolBufferException {
        int iW;
        int iW2;
        boolean z = list instanceof BooleanArrayList;
        int i = this.b;
        CodedInputStream codedInputStream = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(codedInputStream.h()));
                    if (codedInputStream.c()) {
                        return;
                    } else {
                        iW = codedInputStream.w();
                    }
                } while (iW == this.b);
                this.d = iW;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iB = codedInputStream.b() + codedInputStream.x();
            do {
                list.add(Boolean.valueOf(codedInputStream.h()));
            } while (codedInputStream.b() < iB);
            U(iB);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                booleanArrayList.c(codedInputStream.h());
                if (codedInputStream.c()) {
                    return;
                } else {
                    iW2 = codedInputStream.w();
                }
            } while (iW2 == this.b);
            this.d = iW2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iB2 = codedInputStream.b() + codedInputStream.x();
        do {
            booleanArrayList.c(codedInputStream.h());
        } while (codedInputStream.b() < iB2);
        U(iB2);
    }
}
