package androidx.datastore.preferences.protobuf;

import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import defpackage.y5;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public abstract class ByteString implements Iterable<Byte>, Serializable {
    public static final ByteString g = new LiteralByteString(Internal.b);
    public static final ByteArrayCopier h;
    public int f = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ByteString$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends AbstractByteIterator {
        public int f = 0;
        public final int g;

        public AnonymousClass1() {
            this.g = ByteString.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
        public final byte G() {
            int i = this.f;
            if (i < this.g) {
                this.f = i + 1;
                return ByteString.this.l(i);
            }
            y5.n();
            return (byte) 0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f < this.g;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ByteString$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements Comparator<ByteString> {
        @Override // java.util.Comparator
        public final int compare(ByteString byteString, ByteString byteString2) {
            ByteString byteString3 = byteString;
            ByteString byteString4 = byteString2;
            ByteIterator it = byteString3.iterator();
            ByteIterator it2 = byteString4.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(it.G() & 255).compareTo(Integer.valueOf(it2.G() & 255));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(byteString3.size()).compareTo(Integer.valueOf(byteString4.size()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class AbstractByteIterator implements ByteIterator {
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(G());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ArraysByteArrayCopier implements ByteArrayCopier {
        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public final byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class BoundedByteString extends LiteralByteString {
        public final int j;
        public final int k;

        public BoundedByteString(byte[] bArr, int i, int i2) {
            super(bArr);
            ByteString.g(i, i + i2, bArr.length);
            this.j = i;
            this.k = i2;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final byte c(int i) {
            ByteString.e(i, this.k);
            return this.i[this.j + i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final void j(int i, int i2, int i3, byte[] bArr) {
            System.arraycopy(this.i, this.j + i, bArr, i2, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString.LeafByteString, androidx.datastore.preferences.protobuf.ByteString
        public final byte l(int i) {
            return this.i[this.j + i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final int size() {
            return this.k;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        public final int x() {
            return this.j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ByteArrayCopier {
        byte[] a(byte[] bArr, int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ByteIterator extends Iterator<Byte> {
        byte G();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class CodedBuilder {
        public final CodedOutputStream a;
        public final byte[] b;

        public CodedBuilder(int i) {
            byte[] bArr = new byte[i];
            this.b = bArr;
            Logger logger = CodedOutputStream.b;
            this.a = new CodedOutputStream.ArrayEncoder(i, bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class LeafByteString extends ByteString {
        @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new AnonymousClass1();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int k() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte l(int i) {
            return c(i);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void v(ByteOutput byteOutput) {
            u(byteOutput);
        }

        public abstract boolean w(ByteString byteString, int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LiteralByteString extends LeafByteString {
        public final byte[] i;

        public LiteralByteString(byte[] bArr) {
            bArr.getClass();
            this.i = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteBuffer b() {
            return ByteBuffer.wrap(this.i, x(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte c(int i) {
            return this.i[i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int i = this.f;
            int i2 = literalByteString.f;
            if (i == 0 || i2 == 0 || i == i2) {
                return w(literalByteString, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void j(int i, int i2, int i3, byte[] bArr) {
            System.arraycopy(this.i, i, bArr, i2, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString, androidx.datastore.preferences.protobuf.ByteString
        public byte l(int i) {
            return this.i[i];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean m() {
            int iX = x();
            return Utf8.a.f(0, iX, size() + iX, this.i) == 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final CodedInputStream o() {
            return CodedInputStream.e(this.i, x(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int p(int i, int i2, int i3) {
            int iX = x() + i2;
            Charset charset = Internal.a;
            for (int i4 = iX; i4 < iX + i3; i4++) {
                i = (i * 31) + this.i[i4];
            }
            return i;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int q(int i, int i2, int i3) {
            int iX = x() + i2;
            return Utf8.a.f(i, iX, i3 + iX, this.i);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString r(int i, int i2) {
            int iG = ByteString.g(i, i2, size());
            if (iG == 0) {
                return ByteString.g;
            }
            return new BoundedByteString(this.i, x() + i, iG);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.i.length;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final String t(Charset charset) {
            return new String(this.i, x(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void u(ByteOutput byteOutput) {
            byteOutput.R(this.i, x(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        public final boolean w(ByteString byteString, int i, int i2) {
            if (i2 > byteString.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > byteString.size()) {
                StringBuilder sbH = wa.h(i, i2, "Ran off end of other: ", ", ", ", ");
                sbH.append(byteString.size());
                throw new IllegalArgumentException(sbH.toString());
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.r(i, i3).equals(r(0, i2));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = literalByteString.i;
            int iX = x() + i2;
            int iX2 = x();
            int iX3 = literalByteString.x() + i;
            while (iX2 < iX) {
                if (this.i[iX2] != bArr[iX3]) {
                    return false;
                }
                iX2++;
                iX3++;
            }
            return true;
        }

        public int x() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class NioByteString extends LeafByteString {
        public final ByteBuffer i;

        public NioByteString(ByteBuffer byteBuffer) {
            Charset charset = Internal.a;
            this.i = byteBuffer.slice().order(ByteOrder.nativeOrder());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteBuffer b() {
            return this.i.asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final byte c(int i) {
            try {
                return this.i.get(i);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString)) {
                return false;
            }
            ByteString byteString = (ByteString) obj;
            ByteBuffer byteBuffer = this.i;
            if (byteBuffer.remaining() != byteString.size()) {
                return false;
            }
            if (byteBuffer.remaining() == 0) {
                return true;
            }
            if (obj instanceof NioByteString) {
                return byteBuffer.equals(((NioByteString) obj).i);
            }
            return obj instanceof RopeByteString ? obj.equals(this) : byteBuffer.equals(byteString.b());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void j(int i, int i2, int i3, byte[] bArr) {
            ByteBuffer byteBufferSlice = this.i.slice();
            byteBufferSlice.position(i);
            byteBufferSlice.get(bArr, i2, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean m() {
            Utf8.Processor processor = Utf8.a;
            ByteBuffer byteBuffer = this.i;
            return processor.e(0, byteBuffer.position(), byteBuffer.remaining(), byteBuffer) == 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final CodedInputStream o() {
            ByteBuffer byteBuffer = this.i;
            if (byteBuffer.hasArray()) {
                return CodedInputStream.e(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), true);
            }
            if (byteBuffer.isDirect() && UnsafeUtil.d) {
                return new CodedInputStream.UnsafeDirectNioDecoder(byteBuffer);
            }
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            return CodedInputStream.e(bArr, 0, iRemaining, true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int p(int i, int i2, int i3) {
            for (int i4 = i2; i4 < i2 + i3; i4++) {
                i = (i * 31) + this.i.get(i4);
            }
            return i;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int q(int i, int i2, int i3) {
            return Utf8.a.e(i, i2, i3 + i2, this.i);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString r(int i, int i2) {
            try {
                return new NioByteString(x(i, i2));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int size() {
            return this.i.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final String t(Charset charset) {
            byte[] bArrS;
            int length;
            int iPosition;
            ByteBuffer byteBuffer = this.i;
            if (byteBuffer.hasArray()) {
                bArrS = byteBuffer.array();
                iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
                length = byteBuffer.remaining();
            } else {
                bArrS = s();
                length = bArrS.length;
                iPosition = 0;
            }
            return new String(bArrS, iPosition, length, charset);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void u(ByteOutput byteOutput) {
            byteOutput.Q(this.i.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        public final boolean w(ByteString byteString, int i, int i2) {
            return r(0, i2).equals(byteString.r(i, i2 + i));
        }

        public final ByteBuffer x(int i, int i2) {
            ByteBuffer byteBuffer = this.i;
            if (i < byteBuffer.position() || i2 > byteBuffer.limit() || i > i2) {
                throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2)));
            }
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.position(i - byteBuffer.position());
            byteBufferSlice.limit(i2 - byteBuffer.position());
            return byteBufferSlice;
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ByteString$NioByteString$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends InputStream {
            @Override // java.io.InputStream
            public final int available() {
                throw null;
            }

            @Override // java.io.InputStream
            public final void mark(int i) {
                throw null;
            }

            @Override // java.io.InputStream
            public final boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public final int read() {
                throw null;
            }

            @Override // java.io.InputStream
            public final void reset() {
                throw null;
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SystemByteArrayCopier implements ByteArrayCopier {
        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public final byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }
    }

    static {
        h = Android.a() ? new SystemByteArrayCopier() : new ArraysByteArrayCopier();
    }

    public static void e(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(e3.e(i, i2, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(wa.e(i, "Index < 0: "));
        }
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            y5.q(e3.j("Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            y5.q(e3.e(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        y5.q(e3.e(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static ByteString h(byte[] bArr, int i, int i2) {
        g(i, i + i2, bArr.length);
        return new LiteralByteString(h.a(bArr, i, i2));
    }

    public abstract ByteBuffer b();

    public abstract byte c(int i);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iP = this.f;
        if (iP == 0) {
            int size = size();
            iP = p(size, 0, size);
            if (iP == 0) {
                iP = 1;
            }
            this.f = iP;
        }
        return iP;
    }

    public abstract void j(int i, int i2, int i3, byte[] bArr);

    public abstract int k();

    public abstract byte l(int i);

    public abstract boolean m();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ByteIterator iterator() {
        return new AnonymousClass1();
    }

    public abstract CodedInputStream o();

    public abstract int p(int i, int i2, int i3);

    public abstract int q(int i, int i2, int i3);

    public abstract ByteString r(int i, int i2);

    public final byte[] s() {
        int size = size();
        if (size == 0) {
            return Internal.b;
        }
        byte[] bArr = new byte[size];
        j(0, 0, size, bArr);
        return bArr;
    }

    public abstract int size();

    public abstract String t(Charset charset);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return l.p(e3.q("<ByteString@", size(), hexString, " size=", " contents=\""), size() <= 50 ? TextFormatEscaper.a(this) : TextFormatEscaper.a(r(0, 47)).concat("..."), "\">");
    }

    public abstract void u(ByteOutput byteOutput);

    public abstract void v(ByteOutput byteOutput);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Output extends OutputStream {
        public final String toString() {
            Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                throw null;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int i) {
            throw null;
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i, int i2) {
            throw null;
        }
    }
}
