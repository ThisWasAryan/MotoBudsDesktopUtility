package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
abstract class UnknownFieldSchema<T, B> {
    public abstract void a(int i, int i2, Object obj);

    public abstract void b(int i, long j, Object obj);

    public abstract void c(Object obj, int i, Object obj2);

    public abstract void d(Object obj, int i, ByteString byteString);

    public abstract void e(int i, long j, Object obj);

    public abstract UnknownFieldSetLite f(Object obj);

    public abstract UnknownFieldSetLite g(Object obj);

    public abstract int h(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj);

    public abstract UnknownFieldSetLite k(Object obj, Object obj2);

    public final boolean l(int i, Reader reader, Object obj) throws InvalidProtocolBufferException {
        int iV = reader.v();
        int i2 = iV >>> 3;
        int i3 = iV & 7;
        if (i3 == 0) {
            e(i2, reader.N(), obj);
            return true;
        }
        if (i3 == 1) {
            b(i2, reader.c(), obj);
            return true;
        }
        if (i3 == 2) {
            d(obj, i2, reader.E());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            a(i2, reader.h(), obj);
            return true;
        }
        UnknownFieldSetLite unknownFieldSetLiteM = m();
        int i4 = 4 | (i2 << 3);
        int i5 = i + 1;
        if (i5 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (reader.B() != Integer.MAX_VALUE && l(i5, reader, unknownFieldSetLiteM)) {
        }
        if (i4 != reader.v()) {
            throw InvalidProtocolBufferException.a();
        }
        c(obj, i2, p(unknownFieldSetLiteM));
        return true;
    }

    public abstract UnknownFieldSetLite m();

    public abstract void n(Object obj, Object obj2);

    public abstract void o(Object obj, Object obj2);

    public abstract UnknownFieldSetLite p(Object obj);

    public abstract void q(Object obj, Writer writer);

    public abstract void r(Object obj, Writer writer);
}
