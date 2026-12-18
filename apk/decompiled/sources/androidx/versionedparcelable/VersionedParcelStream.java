package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.wa;
import defpackage.y5;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class VersionedParcelStream extends VersionedParcel {
    public static final Charset m = Charset.forName("UTF-16");
    public final DataInputStream d;
    public final DataOutputStream e;
    public final DataInputStream f;
    public DataOutputStream g;
    public FieldBuffer h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class FieldBuffer {
        public final ByteArrayOutputStream a;
        public final DataOutputStream b;
        public final int c;
        public final DataOutputStream d;

        public FieldBuffer(int i, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.a = byteArrayOutputStream;
            this.b = new DataOutputStream(byteArrayOutputStream);
            this.c = i;
            this.d = dataOutputStream;
        }
    }

    public VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.j = 0;
        this.k = -1;
        this.l = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.VersionedParcelStream.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i3 = versionedParcelStream.l;
                if (i3 != -1 && versionedParcelStream.j >= i3) {
                    throw new IOException();
                }
                int i4 = super.read(bArr, i, i2);
                if (i4 > 0) {
                    versionedParcelStream.j += i4;
                }
                return i4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.l;
                if (i != -1 && versionedParcelStream.j >= i) {
                    throw new IOException();
                }
                long jSkip = super.skip(j);
                if (jSkip > 0) {
                    versionedParcelStream.j += (int) jSkip;
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.l;
                if (i != -1 && versionedParcelStream.j >= i) {
                    throw new IOException();
                }
                int i2 = super.read();
                versionedParcelStream.j++;
                return i2;
            }
        }) : null;
        this.d = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.e = dataOutputStream;
        this.f = dataInputStream;
        this.g = dataOutputStream;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void A(int i) {
        try {
            this.g.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void B(long j) {
        try {
            this.g.writeLong(j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void C(Parcelable parcelable) {
        if (this.i) {
            return;
        }
        y5.u("Parcelables cannot be written to an OutputStream");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void E(String str) {
        try {
            if (str == null) {
                this.g.writeInt(-1);
                return;
            }
            byte[] bytes = str.getBytes(m);
            this.g.writeInt(bytes.length);
            this.g.write(bytes);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void F(IBinder iBinder) {
        if (this.i) {
            return;
        }
        y5.u("Binders cannot be written to an OutputStream");
    }

    public final void H(Object obj) {
        int i = 0;
        if (obj == null) {
            A(0);
            return;
        }
        if (obj instanceof Bundle) {
            A(1);
            x((Bundle) obj);
            return;
        }
        if (obj instanceof String) {
            A(3);
            E((String) obj);
            return;
        }
        if (obj instanceof String[]) {
            A(4);
            v((String[]) obj);
            return;
        }
        if (obj instanceof Boolean) {
            A(5);
            w(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof boolean[]) {
            A(6);
            boolean[] zArr = (boolean[]) obj;
            int length = zArr.length;
            A(length);
            while (i < length) {
                A(zArr[i] ? 1 : 0);
                i++;
            }
            return;
        }
        if (obj instanceof Double) {
            A(7);
            try {
                this.g.writeDouble(((Double) obj).doubleValue());
                return;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
        if (obj instanceof double[]) {
            A(8);
            double[] dArr = (double[]) obj;
            int length2 = dArr.length;
            A(length2);
            while (i < length2) {
                try {
                    this.g.writeDouble(dArr[i]);
                    i++;
                } catch (IOException e2) {
                    throw new VersionedParcel.ParcelException(e2);
                }
            }
            return;
        }
        if (obj instanceof Integer) {
            A(9);
            A(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof int[]) {
            A(10);
            int[] iArr = (int[]) obj;
            int length3 = iArr.length;
            A(length3);
            while (i < length3) {
                A(iArr[i]);
                i++;
            }
            return;
        }
        if (obj instanceof Long) {
            A(11);
            B(((Long) obj).longValue());
            return;
        }
        if (obj instanceof long[]) {
            A(12);
            long[] jArr = (long[]) obj;
            int length4 = jArr.length;
            A(length4);
            while (i < length4) {
                B(jArr[i]);
                i++;
            }
            return;
        }
        if (obj instanceof Float) {
            A(13);
            try {
                this.g.writeFloat(((Float) obj).floatValue());
                return;
            } catch (IOException e3) {
                throw new VersionedParcel.ParcelException(e3);
            }
        }
        if (!(obj instanceof float[])) {
            y5.r(obj.getClass(), "Unsupported type ");
            return;
        }
        A(14);
        float[] fArr = (float[]) obj;
        int length5 = fArr.length;
        A(length5);
        while (i < length5) {
            try {
                this.g.writeFloat(fArr[i]);
                i++;
            } catch (IOException e4) {
                throw new VersionedParcel.ParcelException(e4);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void a() {
        FieldBuffer fieldBuffer = this.h;
        if (fieldBuffer != null) {
            try {
                if (fieldBuffer.a.size() != 0) {
                    FieldBuffer fieldBuffer2 = this.h;
                    DataOutputStream dataOutputStream = fieldBuffer2.d;
                    fieldBuffer2.b.flush();
                    ByteArrayOutputStream byteArrayOutputStream = fieldBuffer2.a;
                    int size = byteArrayOutputStream.size();
                    dataOutputStream.writeInt((fieldBuffer2.c << 16) | (size >= 65535 ? 65535 : size));
                    if (size >= 65535) {
                        dataOutputStream.writeInt(size);
                    }
                    byteArrayOutputStream.writeTo(dataOutputStream);
                }
                this.h = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final VersionedParcel b() {
        return new VersionedParcelStream(this.f, this.g, this.a, this.b, this.c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean h() {
        try {
            return this.f.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final Bundle i() {
        boolean[] zArr;
        double[] dArr;
        int[] iArr;
        long[] jArr;
        float[] fArr;
        int iM = m();
        if (iM < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < iM; i++) {
            String strP = p();
            int iM2 = m();
            DataInputStream dataInputStream = this.f;
            switch (iM2) {
                case 0:
                    bundle.putParcelable(strP, null);
                    break;
                case 1:
                    bundle.putBundle(strP, i());
                    break;
                case 2:
                    bundle.putBundle(strP, i());
                    break;
                case 3:
                    bundle.putString(strP, p());
                    break;
                case 4:
                    bundle.putStringArray(strP, (String[]) g(new String[0]));
                    break;
                case 5:
                    bundle.putBoolean(strP, h());
                    break;
                case 6:
                    int iM3 = m();
                    if (iM3 < 0) {
                        zArr = null;
                    } else {
                        zArr = new boolean[iM3];
                        for (int i2 = 0; i2 < iM3; i2++) {
                            zArr[i2] = m() != 0;
                        }
                    }
                    bundle.putBooleanArray(strP, zArr);
                    break;
                case 7:
                    try {
                        bundle.putDouble(strP, dataInputStream.readDouble());
                    } catch (IOException e) {
                        throw new VersionedParcel.ParcelException(e);
                    }
                    break;
                case 8:
                    int iM4 = m();
                    if (iM4 < 0) {
                        dArr = null;
                    } else {
                        dArr = new double[iM4];
                        for (int i3 = 0; i3 < iM4; i3++) {
                            try {
                                dArr[i3] = dataInputStream.readDouble();
                            } catch (IOException e2) {
                                throw new VersionedParcel.ParcelException(e2);
                            }
                        }
                    }
                    bundle.putDoubleArray(strP, dArr);
                    break;
                case 9:
                    bundle.putInt(strP, m());
                    break;
                case 10:
                    int iM5 = m();
                    if (iM5 < 0) {
                        iArr = null;
                    } else {
                        iArr = new int[iM5];
                        for (int i4 = 0; i4 < iM5; i4++) {
                            iArr[i4] = m();
                        }
                    }
                    bundle.putIntArray(strP, iArr);
                    break;
                case 11:
                    bundle.putLong(strP, n());
                    break;
                case 12:
                    int iM6 = m();
                    if (iM6 < 0) {
                        jArr = null;
                    } else {
                        jArr = new long[iM6];
                        for (int i5 = 0; i5 < iM6; i5++) {
                            jArr[i5] = n();
                        }
                    }
                    bundle.putLongArray(strP, jArr);
                    break;
                case 13:
                    try {
                        bundle.putFloat(strP, dataInputStream.readFloat());
                    } catch (IOException e3) {
                        throw new VersionedParcel.ParcelException(e3);
                    }
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    int iM7 = m();
                    if (iM7 < 0) {
                        fArr = null;
                    } else {
                        fArr = new float[iM7];
                        for (int i6 = 0; i6 < iM7; i6++) {
                            try {
                                fArr[i6] = dataInputStream.readFloat();
                            } catch (IOException e4) {
                                throw new VersionedParcel.ParcelException(e4);
                            }
                        }
                    }
                    bundle.putFloatArray(strP, fArr);
                    break;
                default:
                    y5.u(wa.e(iM2, "Unknown type "));
                    return null;
            }
        }
        return bundle;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] j() {
        DataInputStream dataInputStream = this.f;
        try {
            int i = dataInputStream.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            dataInputStream.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final CharSequence k() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean l(int i) {
        while (true) {
            try {
                int i2 = this.k;
                if (i2 == i) {
                    return true;
                }
                if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                int i3 = this.j;
                int i4 = this.l;
                DataInputStream dataInputStream = this.d;
                if (i3 < i4) {
                    dataInputStream.skip(i4 - i3);
                }
                this.l = -1;
                int i5 = dataInputStream.readInt();
                this.j = 0;
                int i6 = i5 & 65535;
                if (i6 == 65535) {
                    i6 = dataInputStream.readInt();
                }
                this.k = (i5 >> 16) & 65535;
                this.l = i6;
            } catch (IOException unused) {
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int m() {
        try {
            return this.f.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final long n() {
        try {
            return this.f.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final Parcelable o() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String p() {
        DataInputStream dataInputStream = this.f;
        try {
            int i = dataInputStream.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            dataInputStream.readFully(bArr);
            return new String(bArr, m);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final IBinder r() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void t(int i) {
        a();
        FieldBuffer fieldBuffer = new FieldBuffer(i, this.e);
        this.h = fieldBuffer;
        this.g = fieldBuffer.b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void u(boolean z, boolean z2) {
        if (z) {
            this.i = z2;
        } else {
            y5.u("Serialization of this object is not allowed");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void w(boolean z) {
        try {
            this.g.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void x(Bundle bundle) {
        try {
            if (bundle == null) {
                this.g.writeInt(-1);
                return;
            }
            Set<String> setKeySet = bundle.keySet();
            this.g.writeInt(setKeySet.size());
            for (String str : setKeySet) {
                E(str);
                H(bundle.get(str));
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void y(byte[] bArr) {
        DataOutputStream dataOutputStream = this.g;
        try {
            if (bArr == null) {
                dataOutputStream.writeInt(-1);
            } else {
                dataOutputStream.writeInt(bArr.length);
                this.g.write(bArr);
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void z(CharSequence charSequence) {
        if (this.i) {
            return;
        }
        y5.u("CharSequence cannot be written to an OutputStream");
    }
}
