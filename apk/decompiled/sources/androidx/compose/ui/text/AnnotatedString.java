package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import defpackage.l;
import defpackage.yb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "", "Builder", "Range", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AnnotatedString implements CharSequence {
    public final String f;
    public final List g;
    public final List h;
    public final List i;

    public AnnotatedString(String str, List list, List list2, List list3) {
        this.f = str;
        this.g = list;
        this.h = list2;
        this.i = list3;
        if (list2 != null) {
            List listB0 = CollectionsKt.b0(list2, new AnnotatedString$special$$inlined$sortedBy$1());
            int size = listB0.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                Range range = (Range) listB0.get(i2);
                int i3 = range.b;
                int i4 = range.c;
                if (i3 < i) {
                    j.x("ParagraphStyle should not overlap");
                    throw null;
                }
                if (i4 > this.f.length()) {
                    j.o("ParagraphStyle range [", range.b, ", ", i4, ") is out of boundary");
                    throw null;
                }
                i2++;
                i = i4;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f.charAt(i);
    }

    public final List d(String str, int i, int i2) {
        List list = this.i;
        if (list == null) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            Range range = (Range) obj;
            if ((range.a instanceof String) && str.equals(range.d) && AnnotatedStringKt.c(i, i2, range.b, range.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AnnotatedString subSequence(int i, int i2) {
        if (i <= i2) {
            String str = this.f;
            return (i == 0 && i2 == str.length()) ? this : new AnnotatedString(str.substring(i, i2), AnnotatedStringKt.a(this.g, i, i2), AnnotatedStringKt.a(this.h, i, i2), AnnotatedStringKt.a(this.i, i, i2));
        }
        yb.m("start (", i, ") should be less or equal to end (", i2, 41);
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        return Intrinsics.a(this.f, annotatedString.f) && Intrinsics.a(this.g, annotatedString.g) && Intrinsics.a(this.h, annotatedString.h) && Intrinsics.a(this.i, annotatedString.i);
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        List list = this.g;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.h;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.i;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "MutableRange", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder implements Appendable {
        public final StringBuilder f;
        public final ArrayList g;
        public final ArrayList h;
        public final ArrayList i;

        public Builder() {
            this.f = new StringBuilder(16);
            this.g = new ArrayList();
            this.h = new ArrayList();
            this.i = new ArrayList();
            new ArrayList();
        }

        public final void a(int i, int i2, String str, String str2) {
            this.i.add(new MutableRange(i, i2, str2, str));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i, int i2) {
            ?? arrayList;
            ?? arrayList2;
            boolean z = charSequence instanceof AnnotatedString;
            ?? r1 = this.f;
            if (!z) {
                r1.append(charSequence, i, i2);
                return this;
            }
            AnnotatedString annotatedString = (AnnotatedString) charSequence;
            int length = r1.length();
            String str = annotatedString.f;
            r1.append(str, i, i2);
            List listB = AnnotatedStringKt.b(annotatedString, i, i2);
            if (listB != null) {
                int size = listB.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Range range = (Range) listB.get(i3);
                    b((SpanStyle) range.a, range.b + length, range.c + length);
                }
            }
            ?? r2 = 0;
            r2 = 0;
            if (i == i2 || (arrayList = annotatedString.h) == 0) {
                arrayList = 0;
            } else if (i != 0 || i2 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj = arrayList.get(i4);
                    Range range2 = (Range) obj;
                    if (AnnotatedStringKt.c(i, i2, range2.b, range2.c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    Range range3 = (Range) arrayList3.get(i5);
                    arrayList.add(new Range(RangesKt.c(range3.b, i, i2) - i, RangesKt.c(range3.c, i, i2) - i, range3.a));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    Range range4 = (Range) arrayList.get(i6);
                    this.h.add(new MutableRange(range4.b + length, range4.c + length, (ParagraphStyle) range4.a));
                }
            }
            if (i != i2 && (arrayList2 = annotatedString.i) != 0) {
                if (i != 0 || i2 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        Object obj2 = arrayList2.get(i7);
                        Range range5 = (Range) obj2;
                        if (AnnotatedStringKt.c(i, i2, range5.b, range5.c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        Range range6 = (Range) arrayList4.get(i8);
                        arrayList2.add(new Range(RangesKt.c(range6.b, i, i2) - i, RangesKt.c(range6.c, i, i2) - i, range6.a, range6.d));
                    }
                }
                r2 = arrayList2;
            }
            if (r2 != 0) {
                int size7 = r2.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    Range range7 = (Range) r2.get(i9);
                    this.i.add(new MutableRange(range7.b + length, range7.c + length, range7.a, range7.d));
                }
            }
            return this;
        }

        public final void b(SpanStyle spanStyle, int i, int i2) {
            this.g.add(new MutableRange(i, i2, spanStyle));
        }

        public final void c(AnnotatedString annotatedString) {
            StringBuilder sb = this.f;
            int length = sb.length();
            sb.append(annotatedString.f);
            List list = annotatedString.g;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Range range = (Range) list.get(i);
                    b((SpanStyle) range.a, range.b + length, range.c + length);
                }
            }
            List list2 = annotatedString.h;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Range range2 = (Range) list2.get(i2);
                    this.h.add(new MutableRange(range2.b + length, range2.c + length, (ParagraphStyle) range2.a));
                }
            }
            List list3 = annotatedString.i;
            if (list3 != null) {
                int size3 = list3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Range range3 = (Range) list3.get(i3);
                    this.i.add(new MutableRange(range3.b + length, range3.c + length, range3.a, range3.d));
                }
            }
        }

        public final AnnotatedString d() {
            StringBuilder sb = this.f;
            String string = sb.toString();
            ArrayList arrayList = this.g;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(((MutableRange) arrayList.get(i)).a(sb.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            ArrayList arrayList3 = this.h;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList4.add(((MutableRange) arrayList3.get(i2)).a(sb.length()));
            }
            if (arrayList4.isEmpty()) {
                arrayList4 = null;
            }
            ArrayList arrayList5 = this.i;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size3 = arrayList5.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList6.add(((MutableRange) arrayList5.get(i3)).a(sb.length()));
            }
            return new AnnotatedString(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder$MutableRange;", "T", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final /* data */ class MutableRange<T> {
            public final Object a;
            public final int b;
            public final int c;
            public final String d;

            public MutableRange(int i, int i2, Object obj, String str) {
                this.a = obj;
                this.b = i;
                this.c = i2;
                this.d = str;
            }

            public final Range a(int i) {
                int i2 = this.c;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (i == Integer.MIN_VALUE) {
                    j.m("Item.end should be set first");
                    return null;
                }
                return new Range(this.b, i, this.a, this.d);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) obj;
                return Intrinsics.a(this.a, mutableRange.a) && this.b == mutableRange.b && this.c == mutableRange.c && Intrinsics.a(this.d, mutableRange.d);
            }

            public final int hashCode() {
                Object obj = this.a;
                return this.d.hashCode() + l.a(this.c, l.a(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("MutableRange(item=");
                sb.append(this.a);
                sb.append(", start=");
                sb.append(this.b);
                sb.append(", end=");
                sb.append(this.c);
                sb.append(", tag=");
                return l.o(sb, this.d, ')');
            }

            public /* synthetic */ MutableRange(int i, int i2, Object obj) {
                this(i, i2, obj, "");
            }
        }

        public Builder(AnnotatedString annotatedString) {
            this();
            c(annotatedString);
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                c((AnnotatedString) charSequence);
                return this;
            }
            this.f.append(charSequence);
            return this;
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c) {
            this.f.append(c);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Range;", "T", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @Immutable
    @SourceDebugExtension
    public static final /* data */ class Range<T> {
        public final Object a;
        public final int b;
        public final int c;
        public final String d;

        public Range(int i, int i2, Object obj, String str) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = str;
            if (i <= i2) {
                return;
            }
            j.x("Reversed range is not supported");
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return Intrinsics.a(this.a, range.a) && this.b == range.b && this.c == range.c && Intrinsics.a(this.d, range.d);
        }

        public final int hashCode() {
            Object obj = this.a;
            return this.d.hashCode() + l.a(this.c, l.a(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Range(item=");
            sb.append(this.a);
            sb.append(", start=");
            sb.append(this.b);
            sb.append(", end=");
            sb.append(this.c);
            sb.append(", tag=");
            return l.o(sb, this.d, ')');
        }

        public Range(int i, int i2, Object obj) {
            this(i, i2, obj, "");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnnotatedString(int i, String str, ArrayList arrayList) {
        List list = (i & 2) != 0 ? EmptyList.f : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
