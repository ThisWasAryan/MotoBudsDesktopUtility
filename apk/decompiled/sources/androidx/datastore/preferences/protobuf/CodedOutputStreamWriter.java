package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class CodedOutputStreamWriter implements Writer {
    public final CodedOutputStream a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedOutputStreamWriter$1, reason: invalid class name */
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
                a[WireFormat.FieldType.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.x.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.w.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        Internal.a(codedOutputStream, "output");
        this.a = codedOutputStream;
        codedOutputStream.a = this;
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void A(int i, List list, boolean z) {
        boolean z2 = list instanceof BooleanArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.q(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3++;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.d0(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        if (!z) {
            while (i2 < booleanArrayList.h) {
                codedOutputStream.q(i, booleanArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < booleanArrayList.h; i6++) {
            booleanArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5++;
        }
        codedOutputStream.q0(i5);
        while (i2 < booleanArrayList.h) {
            codedOutputStream.d0(booleanArrayList.g(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void B(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.b(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iY = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iY += CodedOutputStream.Y(((Integer) list.get(i3)).intValue());
            }
            codedOutputStream.q0(iY);
            while (i2 < list.size()) {
                codedOutputStream.q0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.b(i, intArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iY2 = 0;
        for (int i4 = 0; i4 < intArrayList.h; i4++) {
            iY2 += CodedOutputStream.Y(intArrayList.g(i4));
        }
        codedOutputStream.q0(iY2);
        while (i2 < intArrayList.h) {
            codedOutputStream.q0(intArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void C(int i, List list, boolean z) {
        boolean z2 = list instanceof LongArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.h(CodedOutputStream.b0(((Long) list.get(i2)).longValue()), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iV = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iV += CodedOutputStream.V(((Long) list.get(i3)).longValue());
            }
            codedOutputStream.q0(iV);
            while (i2 < list.size()) {
                codedOutputStream.r0(CodedOutputStream.b0(((Long) list.get(i2)).longValue()));
                i2++;
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (!z) {
            while (i2 < longArrayList.h) {
                codedOutputStream.h(CodedOutputStream.b0(longArrayList.g(i2)), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iV2 = 0;
        for (int i4 = 0; i4 < longArrayList.h; i4++) {
            iV2 += CodedOutputStream.V(longArrayList.g(i4));
        }
        codedOutputStream.q0(iV2);
        while (i2 < longArrayList.h) {
            codedOutputStream.r0(CodedOutputStream.b0(longArrayList.g(i2)));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void D(long j, int i) {
        this.a.n(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void E(int i, float f) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.getClass();
        codedOutputStream.d(i, Float.floatToRawIntBits(f));
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void F(int i) {
        this.a.p0(i, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void G(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.b(i, CodedOutputStream.a0(((Integer) list.get(i2)).intValue()));
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iU = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iU += CodedOutputStream.U(((Integer) list.get(i3)).intValue());
            }
            codedOutputStream.q0(iU);
            while (i2 < list.size()) {
                codedOutputStream.q0(CodedOutputStream.a0(((Integer) list.get(i2)).intValue()));
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.b(i, CodedOutputStream.a0(intArrayList.g(i2)));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iU2 = 0;
        for (int i4 = 0; i4 < intArrayList.h; i4++) {
            iU2 += CodedOutputStream.U(intArrayList.g(i4));
        }
        codedOutputStream.q0(iU2);
        while (i2 < intArrayList.h) {
            codedOutputStream.q0(CodedOutputStream.a0(intArrayList.g(i2)));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void H(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void I(int i, List list, boolean z) {
        boolean z2 = list instanceof LongArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.h(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += CodedOutputStream.Z(((Long) list.get(i3)).longValue());
            }
            codedOutputStream.q0(iZ);
            while (i2 < list.size()) {
                codedOutputStream.r0(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (!z) {
            while (i2 < longArrayList.h) {
                codedOutputStream.h(longArrayList.g(i2), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < longArrayList.h; i4++) {
            iZ2 += CodedOutputStream.Z(longArrayList.g(i4));
        }
        codedOutputStream.q0(iZ2);
        while (i2 < longArrayList.h) {
            codedOutputStream.r0(longArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void J(long j, int i) {
        this.a.h(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void K(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.t(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += CodedOutputStream.Z(((Integer) list.get(i3)).intValue());
            }
            codedOutputStream.q0(iZ);
            while (i2 < list.size()) {
                codedOutputStream.i0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.t(i, intArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < intArrayList.h; i4++) {
            iZ2 += CodedOutputStream.Z(intArrayList.g(i4));
        }
        codedOutputStream.q0(iZ2);
        while (i2 < intArrayList.h) {
            codedOutputStream.i0(intArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void L(int i, List list, boolean z) {
        boolean z2 = list instanceof DoubleArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                    codedOutputStream.getClass();
                    codedOutputStream.n(Double.doubleToRawLongBits(dDoubleValue), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 8;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.h0(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        if (!z) {
            while (i2 < doubleArrayList.h) {
                double dG = doubleArrayList.g(i2);
                codedOutputStream.getClass();
                codedOutputStream.n(Double.doubleToRawLongBits(dG), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < doubleArrayList.h; i6++) {
            doubleArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 8;
        }
        codedOutputStream.q0(i5);
        while (i2 < doubleArrayList.h) {
            codedOutputStream.h0(Double.doubleToRawLongBits(doubleArrayList.g(i2)));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void M(int i, MapEntryLite.Metadata metadata, Map map) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.getClass();
        for (Map.Entry entry : map.entrySet()) {
            codedOutputStream.p0(i, 2);
            codedOutputStream.q0(MapEntryLite.a(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.b(codedOutputStream, metadata, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void N(int i, int i2) {
        this.a.b(i, CodedOutputStream.a0(i2));
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void O(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.x(i, (ByteString) list.get(i2));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void P(int i, Object obj, Schema schema) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.p0(i, 3);
        schema.g((MessageLite) obj, codedOutputStream.a);
        codedOutputStream.p0(i, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void a(int i, List list, boolean z) {
        boolean z2 = list instanceof FloatArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    float fFloatValue = ((Float) list.get(i2)).floatValue();
                    codedOutputStream.getClass();
                    codedOutputStream.d(i, Float.floatToRawIntBits(fFloatValue));
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 4;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.g0(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        if (!z) {
            while (i2 < floatArrayList.h) {
                float fG = floatArrayList.g(i2);
                codedOutputStream.getClass();
                codedOutputStream.d(i, Float.floatToRawIntBits(fG));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < floatArrayList.h; i6++) {
            floatArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 4;
        }
        codedOutputStream.q0(i5);
        while (i2 < floatArrayList.h) {
            codedOutputStream.g0(Float.floatToRawIntBits(floatArrayList.g(i2)));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void b(int i, int i2) {
        this.a.b(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void c(int i, Object obj) {
        boolean z = obj instanceof ByteString;
        CodedOutputStream codedOutputStream = this.a;
        if (z) {
            codedOutputStream.n0(i, (ByteString) obj);
        } else {
            codedOutputStream.m0(i, (MessageLite) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void d(int i, int i2) {
        this.a.d(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void e(long j, int i) {
        this.a.h(CodedOutputStream.b0(j), i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void f(int i, List list, boolean z) {
        boolean z2 = list instanceof LongArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.n(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 8;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.h0(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (!z) {
            while (i2 < longArrayList.h) {
                codedOutputStream.n(longArrayList.g(i2), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < longArrayList.h; i6++) {
            longArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 8;
        }
        codedOutputStream.q0(i5);
        while (i2 < longArrayList.h) {
            codedOutputStream.h0(longArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void g(int i, List list, boolean z) {
        boolean z2 = list instanceof LongArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.h(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += CodedOutputStream.Z(((Long) list.get(i3)).longValue());
            }
            codedOutputStream.q0(iZ);
            while (i2 < list.size()) {
                codedOutputStream.r0(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (!z) {
            while (i2 < longArrayList.h) {
                codedOutputStream.h(longArrayList.g(i2), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < longArrayList.h; i4++) {
            iZ2 += CodedOutputStream.Z(longArrayList.g(i4));
        }
        codedOutputStream.q0(iZ2);
        while (i2 < longArrayList.h) {
            codedOutputStream.r0(longArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void h(long j, int i) {
        this.a.h(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final Writer.FieldOrder i() {
        return Writer.FieldOrder.f;
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void j(int i, List list, Schema schema) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            z(i, list.get(i2), schema);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void k(int i, List list) {
        boolean z = list instanceof LazyStringList;
        CodedOutputStream codedOutputStream = this.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                codedOutputStream.m(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        while (i2 < list.size()) {
            Object objA1 = lazyStringList.A1(i2);
            if (objA1 instanceof String) {
                codedOutputStream.m(i, (String) objA1);
            } else {
                codedOutputStream.x(i, (ByteString) objA1);
            }
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void l(int i, List list, Schema schema) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            P(i, list.get(i2), schema);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void m(int i, String str) {
        this.a.m(i, str);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void n(long j, int i) {
        this.a.n(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void o(int i, Object obj) {
        this.a.j0(i, (MessageLite) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void p(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.t(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int iZ = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZ += CodedOutputStream.Z(((Integer) list.get(i3)).intValue());
            }
            codedOutputStream.q0(iZ);
            while (i2 < list.size()) {
                codedOutputStream.i0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.t(i, intArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int iZ2 = 0;
        for (int i4 = 0; i4 < intArrayList.h; i4++) {
            iZ2 += CodedOutputStream.Z(intArrayList.g(i4));
        }
        codedOutputStream.q0(iZ2);
        while (i2 < intArrayList.h) {
            codedOutputStream.i0(intArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void q(int i, boolean z) {
        this.a.q(i, z);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void r(int i, int i2) {
        this.a.d(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void s(int i) {
        this.a.p0(i, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void t(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void u(double d, int i) {
        CodedOutputStream codedOutputStream = this.a;
        codedOutputStream.getClass();
        codedOutputStream.n(Double.doubleToRawLongBits(d), i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void v(int i, List list, boolean z) {
        boolean z2 = list instanceof LongArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.n(((Long) list.get(i2)).longValue(), i);
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 8;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.h0(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (!z) {
            while (i2 < longArrayList.h) {
                codedOutputStream.n(longArrayList.g(i2), i);
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < longArrayList.h; i6++) {
            longArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 8;
        }
        codedOutputStream.q0(i5);
        while (i2 < longArrayList.h) {
            codedOutputStream.h0(longArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void w(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 4;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.g0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.d(i, intArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < intArrayList.h; i6++) {
            intArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 4;
        }
        codedOutputStream.q0(i5);
        while (i2 < intArrayList.h) {
            codedOutputStream.g0(intArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void x(int i, ByteString byteString) {
        this.a.x(i, byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void y(int i, List list, boolean z) {
        boolean z2 = list instanceof IntArrayList;
        int i2 = 0;
        CodedOutputStream codedOutputStream = this.a;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    codedOutputStream.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            codedOutputStream.p0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                Logger logger = CodedOutputStream.b;
                i3 += 4;
            }
            codedOutputStream.q0(i3);
            while (i2 < list.size()) {
                codedOutputStream.g0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (!z) {
            while (i2 < intArrayList.h) {
                codedOutputStream.d(i, intArrayList.g(i2));
                i2++;
            }
            return;
        }
        codedOutputStream.p0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < intArrayList.h; i6++) {
            intArrayList.g(i6);
            Logger logger2 = CodedOutputStream.b;
            i5 += 4;
        }
        codedOutputStream.q0(i5);
        while (i2 < intArrayList.h) {
            codedOutputStream.g0(intArrayList.g(i2));
            i2++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void z(int i, Object obj, Schema schema) {
        this.a.k0(i, (MessageLite) obj, schema);
    }
}
