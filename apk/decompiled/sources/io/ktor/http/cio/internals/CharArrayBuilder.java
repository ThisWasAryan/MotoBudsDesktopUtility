package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.yb;
import io.ktor.utils.io.pool.ObjectPool;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "SubSequenceImpl", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CharArrayBuilder implements CharSequence, Appendable {
    public final ObjectPool f;
    public ArrayList g;
    public char[] h;
    public String i;
    public boolean j;
    public int k;
    public int l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder$SubSequenceImpl;", "", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class SubSequenceImpl implements CharSequence {
        public final int f;
        public final int g;
        public String h;

        public SubSequenceImpl(int i, int i2) {
            this.f = i;
            this.g = i2;
        }

        @Override // java.lang.CharSequence
        public final char charAt(int i) {
            int i2 = this.f + i;
            if (i < 0) {
                j.v(wa.e(i, "index is negative: "));
                return (char) 0;
            }
            if (i2 < this.g) {
                return CharArrayBuilder.this.f(i2);
            }
            j.v(l.n(e3.p("index (", i, ") should be less than length ("), length(), ')'));
            return (char) 0;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence.length() == length()) {
                    int length = length();
                    for (int i = 0; i < length; i++) {
                        if (CharArrayBuilder.this.f(this.f + i) != charSequence.charAt(i)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.h;
            if (str != null) {
                return str.hashCode();
            }
            int iF = 0;
            for (int i = this.f; i < this.g; i++) {
                iF = (iF * 31) + CharArrayBuilder.this.f(i);
            }
            return iF;
        }

        @Override // java.lang.CharSequence
        public final int length() {
            return this.g - this.f;
        }

        @Override // java.lang.CharSequence
        public final CharSequence subSequence(int i, int i2) {
            if (i < 0) {
                j.v(wa.e(i, "start is negative: "));
                return null;
            }
            if (i > i2) {
                yb.m("start (", i, ") should be less or equal to end (", i2, 41);
                return null;
            }
            int i3 = this.g;
            int i4 = this.f;
            if (i2 > i3 - i4) {
                j.v(l.n(new StringBuilder("end should be less than length ("), length(), ')'));
                return null;
            }
            if (i == i2) {
                return "";
            }
            return CharArrayBuilder.this.new SubSequenceImpl(i + i4, i4 + i2);
        }

        @Override // java.lang.CharSequence
        public final String toString() {
            String str = this.h;
            if (str != null) {
                return str;
            }
            String string = CharArrayBuilder.this.e(this.f, this.g).toString();
            this.h = string;
            return string;
        }
    }

    public CharArrayBuilder() {
        ObjectPool objectPool = CharArrayPoolKt.a;
        objectPool.getClass();
        this.f = objectPool;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrG = g();
            int length = cArrG.length;
            int i4 = this.k;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrG[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.k -= iMin;
        }
        this.i = null;
        this.l = (i2 - i) + this.l;
        return this;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            j.v(wa.e(i, "index is negative: "));
            return (char) 0;
        }
        if (i < this.l) {
            return f(i);
        }
        j.v(l.n(e3.p("index ", i, " is not in range [0, "), this.l, ')'));
        return (char) 0;
    }

    public final char[] d(int i) {
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            char[] cArr = this.h;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            i(i);
            throw null;
        }
        char[] cArr2 = this.h;
        if (cArr2 != null) {
            return cArr2;
        }
        i(i);
        throw null;
    }

    public final CharSequence e(int i, int i2) {
        if (i == i2) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrD = d(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrD[iMax]);
            }
        }
        return sb;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.l == charSequence.length()) {
                int i = this.l;
                for (int i2 = 0; i2 < i; i2++) {
                    if (f(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final char f(int i) {
        char[] cArrD = d(i);
        char[] cArr = this.h;
        cArr.getClass();
        return cArrD[i % cArr.length];
    }

    public final char[] g() {
        if (this.k != 0) {
            char[] cArr = this.h;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.f.c0();
        char[] cArr3 = this.h;
        this.h = cArr2;
        this.k = cArr2.length;
        this.j = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.g;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void h() {
        ArrayList arrayList = this.g;
        ObjectPool objectPool = this.f;
        if (arrayList != null) {
            this.h = null;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                objectPool.v1(arrayList.get(i));
            }
        } else {
            char[] cArr = this.h;
            if (cArr != null) {
                objectPool.v1(cArr);
            }
            this.h = null;
        }
        this.j = true;
        this.g = null;
        this.i = null;
        this.l = 0;
        this.k = 0;
    }

    public final int hashCode() {
        String str = this.i;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.l;
        int iF = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iF = (iF * 31) + f(i2);
        }
        return iF;
    }

    public final void i(int i) {
        if (this.j) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.h;
        cArr.getClass();
        sb.append(cArr.length - this.k);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.l;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            yb.m("startIndex (", i, ") should be less or equal to endIndex (", i2, 41);
            return null;
        }
        if (i < 0) {
            j.v(wa.e(i, "startIndex is negative: "));
            return null;
        }
        if (i2 <= this.l) {
            return new SubSequenceImpl(i, i2);
        }
        j.v(l.n(e3.p("endIndex (", i2, ") is greater than length ("), this.l, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        String string = e(0, this.l).toString();
        this.i = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrG = g();
        char[] cArr = this.h;
        cArr.getClass();
        int length = cArr.length;
        int i = this.k;
        cArrG[length - i] = c;
        this.i = null;
        this.k = i - 1;
        this.l++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
