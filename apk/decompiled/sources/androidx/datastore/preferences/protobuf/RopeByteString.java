package androidx.datastore.preferences.protobuf;

import defpackage.y5;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class RopeByteString extends ByteString {
    public final int i;
    public final ByteString j;
    public final ByteString k;
    public final int l;
    public final int m;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.RopeByteString$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends ByteString.AbstractByteIterator {
        public final PieceIterator f;
        public ByteString.ByteIterator g = a();

        public AnonymousClass1(RopeByteString ropeByteString) {
            this.f = new PieceIterator(ropeByteString);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
        public final byte G() {
            ByteString.ByteIterator byteIterator = this.g;
            if (byteIterator == null) {
                y5.n();
                return (byte) 0;
            }
            byte bG = byteIterator.G();
            if (!this.g.hasNext()) {
                this.g = a();
            }
            return bG;
        }

        public final ByteString.ByteIterator a() {
            PieceIterator pieceIterator = this.f;
            if (pieceIterator.hasNext()) {
                return new ByteString.AnonymousClass1();
            }
            return null;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.g != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Balancer {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class PieceIterator implements Iterator<ByteString.LeafByteString> {
        public final ArrayDeque f;
        public ByteString.LeafByteString g;

        public PieceIterator(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f = null;
                this.g = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.m);
            this.f = arrayDeque;
            arrayDeque.push(ropeByteString);
            ByteString byteString2 = ropeByteString.j;
            while (byteString2 instanceof RopeByteString) {
                RopeByteString ropeByteString2 = (RopeByteString) byteString2;
                this.f.push(ropeByteString2);
                byteString2 = ropeByteString2.j;
            }
            this.g = (ByteString.LeafByteString) byteString2;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString;
            ByteString.LeafByteString leafByteString2 = this.g;
            ByteString.LeafByteString leafByteString3 = null;
            if (leafByteString2 == null) {
                y5.n();
                return null;
            }
            do {
                ArrayDeque arrayDeque = this.f;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    ByteString byteString = ((RopeByteString) arrayDeque.pop()).k;
                    while (byteString instanceof RopeByteString) {
                        RopeByteString ropeByteString = (RopeByteString) byteString;
                        arrayDeque.push(ropeByteString);
                        byteString = ropeByteString.j;
                    }
                    leafByteString = (ByteString.LeafByteString) byteString;
                }
                this.g = leafByteString3;
                return leafByteString2;
            } while (leafByteString.size() == 0);
            leafByteString3 = leafByteString;
            this.g = leafByteString3;
            return leafByteString2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.g != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public RopeByteString(ByteString byteString, ByteString byteString2) {
        this.j = byteString;
        this.k = byteString2;
        int size = byteString.size();
        this.l = size;
        this.i = byteString2.size() + size;
        this.m = Math.max(byteString.k(), byteString2.k()) + 1;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final ByteBuffer b() {
        return ByteBuffer.wrap(s()).asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final byte c(int i) {
        ByteString.e(i, this.i);
        return l(i);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int size = byteString.size();
            int i = this.i;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                int i2 = this.f;
                int i3 = byteString.f;
                if (i2 == 0 || i3 == 0 || i2 == i3) {
                    PieceIterator pieceIterator = new PieceIterator(this);
                    ByteString.LeafByteString next = pieceIterator.next();
                    PieceIterator pieceIterator2 = new PieceIterator(byteString);
                    ByteString.LeafByteString next2 = pieceIterator2.next();
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        int size2 = next.size() - i4;
                        int size3 = next2.size() - i5;
                        int iMin = Math.min(size2, size3);
                        if (!(i4 == 0 ? next.w(next2, i5, iMin) : next2.w(next, i4, iMin))) {
                            break;
                        }
                        i6 += iMin;
                        if (i6 >= i) {
                            if (i6 == i) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == size2) {
                            i4 = 0;
                            next = pieceIterator.next();
                        } else {
                            i4 += iMin;
                            next = next;
                        }
                        if (iMin == size3) {
                            next2 = pieceIterator2.next();
                            i5 = 0;
                        } else {
                            i5 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final void j(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        ByteString byteString = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            byteString.j(i, i2, i3, bArr);
            return;
        }
        ByteString byteString2 = this.k;
        if (i >= i5) {
            byteString2.j(i - i5, i2, i3, bArr);
            return;
        }
        int i6 = i5 - i;
        byteString.j(i, i2, i6, bArr);
        byteString2.j(0, i2 + i6, i3 - i6, bArr);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final int k() {
        return this.m;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final byte l(int i) {
        int i2 = this.l;
        return i < i2 ? this.j.l(i) : this.k.l(i - i2);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final boolean m() {
        int iQ = this.j.q(0, 0, this.l);
        ByteString byteString = this.k;
        return byteString.q(iQ, 0, byteString.size()) == 0;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: n */
    public final ByteString.ByteIterator iterator() {
        return new AnonymousClass1(this);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final CodedInputStream o() {
        ArrayList arrayList = new ArrayList();
        PieceIterator pieceIterator = new PieceIterator(this);
        while (pieceIterator.hasNext()) {
            arrayList.add(pieceIterator.next().b());
        }
        int size = arrayList.size();
        int i = 0;
        int iRemaining = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            iRemaining += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                i |= 1;
            } else {
                i = byteBuffer.isDirect() ? i | 2 : i | 4;
            }
        }
        if (i == 2) {
            return new CodedInputStream.IterableDirectByteBufferDecoder(arrayList, iRemaining);
        }
        IterableByteBufferInputStream iterableByteBufferInputStream = new IterableByteBufferInputStream();
        iterableByteBufferInputStream.f = arrayList.iterator();
        iterableByteBufferInputStream.h = 0;
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            iterableByteBufferInputStream.h++;
        }
        iterableByteBufferInputStream.i = -1;
        if (!iterableByteBufferInputStream.a()) {
            iterableByteBufferInputStream.g = Internal.c;
            iterableByteBufferInputStream.i = 0;
            iterableByteBufferInputStream.j = 0;
            iterableByteBufferInputStream.n = 0L;
        }
        return CodedInputStream.d(iterableByteBufferInputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final int p(int i, int i2, int i3) {
        int i4 = i2 + i3;
        ByteString byteString = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            return byteString.p(i, i2, i3);
        }
        ByteString byteString2 = this.k;
        if (i2 >= i5) {
            return byteString2.p(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return byteString2.p(byteString.p(i, i2, i6), 0, i3 - i6);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final int q(int i, int i2, int i3) {
        int i4 = i2 + i3;
        ByteString byteString = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            return byteString.q(i, i2, i3);
        }
        ByteString byteString2 = this.k;
        if (i2 >= i5) {
            return byteString2.q(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return byteString2.q(byteString.q(i, i2, i6), 0, i3 - i6);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final ByteString r(int i, int i2) {
        int i3 = this.i;
        int iG = ByteString.g(i, i2, i3);
        if (iG == 0) {
            return ByteString.g;
        }
        if (iG == i3) {
            return this;
        }
        ByteString byteString = this.j;
        int i4 = this.l;
        if (i2 <= i4) {
            return byteString.r(i, i2);
        }
        ByteString byteString2 = this.k;
        return i >= i4 ? byteString2.r(i - i4, i2 - i4) : new RopeByteString(byteString.r(i, byteString.size()), byteString2.r(0, i2 - i4));
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final int size() {
        return this.i;
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final String t(Charset charset) {
        return new String(s(), charset);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final void u(ByteOutput byteOutput) {
        this.j.u(byteOutput);
        this.k.u(byteOutput);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString
    public final void v(ByteOutput byteOutput) {
        this.k.v(byteOutput);
        this.j.v(byteOutput);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class RopeInputStream extends InputStream {
        public PieceIterator f;
        public ByteString.LeafByteString g;
        public int h;
        public int i;
        public int j;
        public int k;

        public final void a() {
            if (this.g != null) {
                int i = this.i;
                int i2 = this.h;
                if (i == i2) {
                    this.j += i2;
                    this.i = 0;
                    if (!this.f.hasNext()) {
                        this.g = null;
                        this.h = 0;
                    } else {
                        ByteString.LeafByteString next = this.f.next();
                        this.g = next;
                        this.h = next.size();
                    }
                }
            }
        }

        @Override // java.io.InputStream
        public final int available() {
            throw null;
        }

        public final int c(byte[] bArr, int i, int i2) {
            int i3 = i2;
            while (i3 > 0) {
                a();
                if (this.g == null) {
                    break;
                }
                int iMin = Math.min(this.h - this.i, i3);
                if (bArr != null) {
                    ByteString.LeafByteString leafByteString = this.g;
                    int i4 = this.i;
                    ByteString.g(i4, i4 + iMin, leafByteString.size());
                    ByteString.g(i, i + iMin, bArr.length);
                    if (iMin > 0) {
                        leafByteString.j(i4, i, iMin, bArr);
                    }
                    i += iMin;
                }
                this.i += iMin;
                i3 -= iMin;
            }
            return i2 - i3;
        }

        @Override // java.io.InputStream
        public final void mark(int i) {
            this.k = this.j + this.i;
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            int iC = c(bArr, i, i2);
            if (iC != 0) {
                return iC;
            }
            if (i2 > 0) {
                return -1;
            }
            throw null;
        }

        @Override // java.io.InputStream
        public final synchronized void reset() {
            PieceIterator pieceIterator = new PieceIterator(null);
            this.f = pieceIterator;
            ByteString.LeafByteString next = pieceIterator.next();
            this.g = next;
            this.h = next.size();
            this.i = 0;
            this.j = 0;
            c(null, 0, this.k);
        }

        @Override // java.io.InputStream
        public final long skip(long j) {
            if (j < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return c(null, 0, (int) j);
        }

        @Override // java.io.InputStream
        public final int read() {
            a();
            ByteString.LeafByteString leafByteString = this.g;
            if (leafByteString == null) {
                return -1;
            }
            int i = this.i;
            this.i = i + 1;
            return leafByteString.c(i) & 255;
        }
    }
}
