package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/StringValuesImpl;", "Lio/ktor/util/StringValues;", "StringValuesEntry", "Companion", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class StringValuesImpl implements StringValues {
    public static final /* synthetic */ int i = 0;
    public final boolean c;
    public final String[] d;
    public final List[] e;
    public final int f;
    public final int[] g;
    public final int[] h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesImpl$Companion;", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final int a(int i) {
            int i2 = StringValuesImpl.i;
            int i3 = i - 1;
            int i4 = i3 | (i3 >>> 1);
            int i5 = i4 | (i4 >>> 2);
            int i6 = i5 | (i5 >>> 4);
            int i7 = i6 | (i6 >>> 8);
            int i8 = i7 | (i7 >>> 16);
            if (i8 < 4) {
                return 4;
            }
            return i8 + 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/StringValuesImpl$StringValuesEntry;", "", "", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class StringValuesEntry implements Map.Entry<String, List<? extends String>>, KMappedMarker {
        public final String f;
        public final List g;

        public StringValuesEntry(String str, List list) {
            str.getClass();
            list.getClass();
            this.f = str;
            this.g = list;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.a(entry.getKey(), this.f) && Intrinsics.a(entry.getValue(), this.g);
        }

        @Override // java.util.Map.Entry
        public final String getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final List<? extends String> getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.g.hashCode() ^ this.f.hashCode();
        }

        @Override // java.util.Map.Entry
        public final /* bridge */ /* synthetic */ List<? extends String> setValue(List<? extends String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final String toString() {
            return this.f + '=' + this.g;
        }
    }

    public StringValuesImpl(boolean z, Map map) {
        map.getClass();
        this.c = z;
        if (map.isEmpty()) {
            this.f = 0;
            this.d = new String[0];
            this.e = new List[0];
            this.g = new int[0];
            this.h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f = size;
            this.d = new String[size];
            this.e = new List[size];
            int iA = Companion.a(size);
            int[] iArr = new int[iA];
            for (int i2 = 0; i2 < iA; i2++) {
                iArr[i2] = -1;
            }
            this.g = iArr;
            int i3 = this.f;
            int[] iArr2 = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr2[i4] = -1;
            }
            this.h = iArr2;
            int i5 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.d[i5] = str;
                List[] listArr = this.e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList.add((String) list.get(i6));
                }
                listArr[i5] = arrayList;
                int iF = f(str) & (iA - 1);
                int[] iArr3 = this.h;
                int[] iArr4 = this.g;
                iArr3[i5] = iArr4[iF];
                iArr4[iF] = i5;
                i5++;
            }
            return;
        }
        CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) caseInsensitiveMap.get(str2);
            if (list3 != null) {
                caseInsensitiveMap.put(kotlin.collections.CollectionsKt.P(list3, list2), str2);
            } else {
                caseInsensitiveMap.put(list2, str2);
            }
        }
        int i7 = caseInsensitiveMap.h;
        this.f = i7;
        this.d = new String[i7];
        this.e = new List[i7];
        int iA2 = Companion.a(i7);
        int[] iArr5 = new int[iA2];
        for (int i8 = 0; i8 < iA2; i8++) {
            iArr5[i8] = -1;
        }
        this.g = iArr5;
        int i9 = this.f;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = -1;
        }
        this.h = iArr6;
        int i11 = 0;
        for (Map.Entry entry3 : (CaseInsensitiveMap.EntrySet) caseInsensitiveMap.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.d[i11] = str3;
            List[] listArr2 = this.e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList2.add((String) list4.get(i12));
            }
            listArr2[i11] = arrayList2;
            int iF2 = f(str3) & (iA2 - 1);
            int[] iArr7 = this.h;
            int[] iArr8 = this.g;
            iArr7[i11] = iArr8[iF2];
            iArr8[iF2] = i11;
            i11++;
        }
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    @Override // io.ktor.util.StringValues
    public final List b(String str) {
        str.getClass();
        return g(str);
    }

    @Override // io.ktor.util.StringValues
    public final String c(String str) {
        str.getClass();
        List listG = g(str);
        if (listG != null) {
            return (String) kotlin.collections.CollectionsKt.y(listG);
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    public final boolean contains(String str) {
        return g(str) != null;
    }

    @Override // io.ktor.util.StringValues
    public final void d(Function2 function2) {
        for (int i2 = 0; i2 < this.f; i2++) {
            function2.invoke(this.d[i2], this.e[i2]);
        }
    }

    @Override // io.ktor.util.StringValues
    public final Set e() {
        int i2 = this.f;
        if (i2 == 0) {
            return EmptySet.f;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(new StringValuesEntry(this.d[i3], this.e[i3]));
        }
        return linkedHashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (this.c != stringValues.getC()) {
            return false;
        }
        return e().equals(stringValues.e());
    }

    public final int f(String str) {
        if (!this.c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public final List g(String str) {
        if (this.f == 0) {
            return null;
        }
        int iF = f(str);
        int[] iArr = this.g;
        int i2 = iArr[iF & (iArr.length - 1)];
        while (i2 >= 0) {
            if (StringsKt.w(this.d[i2], str, this.c)) {
                return this.e[i2];
            }
            i2 = this.h[i2];
        }
        return null;
    }

    public final int hashCode() {
        Set setE = e();
        return setE.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // io.ktor.util.StringValues
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        int i2 = this.f;
        if (i2 == 0) {
            return EmptySet.f;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(this.d[i3]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(e());
        return sb.toString();
    }
}
