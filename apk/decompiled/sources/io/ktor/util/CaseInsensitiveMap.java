package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableCollection;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0005\u0005\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap;", "", "Value", "", "", "KeySet", "ValueCollection", "EntrySet", "MapEntry", "Companion", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CaseInsensitiveMap<Value> implements Map<String, Value>, KMutableMap {
    public static final String[] n = new String[0];
    public static final Object[] o = new Object[0];
    public static final int[] p = new int[0];
    public int h;
    public int j;
    public KeySet k;
    public EntrySet l;
    public ValueCollection m;
    public String[] f = n;
    public Object[] g = o;
    public int[] i = p;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap$Companion;", "", "", "INITIAL_CAPACITY", "I", "", "", "EMPTY_STRING_ARRAY", "[Ljava/lang/String;", "EMPTY_ANY_ARRAY", "[Ljava/lang/Object;", "", "EMPTY_INT_ARRAY", "[I", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final int a(String str) {
            int length = str.length();
            int lowerCase = 0;
            for (int i = 0; i < length; i++) {
                lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
            }
            return lowerCase;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00020\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap$EntrySet;", "Lkotlin/collections/AbstractMutableSet;", "", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class EntrySet extends AbstractMutableSet<Map.Entry<String, Value>> {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            ((Map.Entry) obj).getClass();
            throw new UnsupportedOperationException("CaseInsensitiveMap.entries does not support add");
        }

        @Override // kotlin.collections.AbstractMutableSet
        /* JADX INFO: renamed from: b */
        public final int getJ() {
            return CaseInsensitiveMap.this.h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (TypeIntrinsics.e(obj)) {
                return super.contains((Map.Entry) obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new CaseInsensitiveMap$EntrySet$iterator$1(CaseInsensitiveMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (TypeIntrinsics.e(obj)) {
                return super.remove((Map.Entry) obj);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap$KeySet;", "Lkotlin/collections/AbstractMutableSet;", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class KeySet extends AbstractMutableSet<String> {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            ((String) obj).getClass();
            throw new UnsupportedOperationException("CaseInsensitiveMap.keys does not support add");
        }

        @Override // kotlin.collections.AbstractMutableSet
        /* JADX INFO: renamed from: b */
        public final int getJ() {
            return CaseInsensitiveMap.this.h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return CaseInsensitiveMap.this.containsKey((String) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new CaseInsensitiveMap$KeySet$iterator$1(CaseInsensitiveMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (obj instanceof String) {
                return CaseInsensitiveMap.this.remove((String) obj) != null;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap$MapEntry;", "", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class MapEntry implements Map.Entry<String, Value>, KMutableMap.Entry {
        public final String f;
        public Object g;

        public MapEntry(String str, Object obj) {
            this.f = str;
            this.g = obj;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f.equals(entry.getKey()) && this.g.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public final String getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.g.hashCode() ^ this.f.hashCode();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            obj.getClass();
            Object obj2 = this.g;
            this.g = obj;
            String str = this.f;
            CaseInsensitiveMap caseInsensitiveMap = CaseInsensitiveMap.this;
            int iA = caseInsensitiveMap.a(str);
            if (iA >= 0) {
                caseInsensitiveMap.g[iA] = obj;
            }
            return obj2;
        }

        public final String toString() {
            return this.f + '=' + this.g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap$ValueCollection;", "Lkotlin/collections/AbstractMutableCollection;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class ValueCollection extends AbstractMutableCollection<Value> {
        public ValueCollection() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(Object obj) {
            obj.getClass();
            throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
        }

        @Override // kotlin.collections.AbstractMutableCollection
        public final int b() {
            return CaseInsensitiveMap.this.h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new CaseInsensitiveMap$ValueCollection$iterator$1(CaseInsensitiveMap.this);
        }
    }

    public final int a(String str) {
        if (this.h == 0) {
            return -1;
        }
        int iA = Companion.a(str);
        int length = this.f.length;
        while (true) {
            int i = iA & (length - 1);
            String str2 = this.f[i];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i;
            }
            iA = i + 1;
            length = this.f.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Object obj, String str) {
        int i;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i2 = 0;
        if (this.f == n) {
            this.f = new String[8];
            this.g = new Object[8];
            int[] iArr2 = new int[8];
            for (int i3 = 0; i3 < 8; i3++) {
                iArr2[i3] = -1;
            }
            this.i = iArr2;
        }
        int iA = Companion.a(str);
        int length = (this.f.length - 1) & iA;
        while (true) {
            String[] strArr = this.f;
            String str3 = strArr[length];
            if (str3 == null) {
                if (this.h * 4 >= strArr.length * 3) {
                    int length2 = strArr.length * 2;
                    Object[] objArr = this.g;
                    int[] iArr3 = this.i;
                    int i4 = this.j;
                    this.f = new String[length2];
                    this.g = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i5 = 0; i5 < length2; i5++) {
                        iArr4[i5] = -1;
                    }
                    this.i = iArr4;
                    this.h = 0;
                    this.j = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        int i7 = iArr3[i6];
                        if (i7 >= 0 && (str2 = strArr[i7]) != null) {
                            Object obj2 = objArr[i7];
                            obj2.getClass();
                            put(obj2, str2);
                        }
                    }
                }
                int length3 = this.f.length;
                while (true) {
                    i = iA & (length3 - 1);
                    String[] strArr2 = this.f;
                    if (strArr2[i] == null) {
                        break;
                    }
                    iA = i + 1;
                    length3 = strArr2.length;
                }
                int i8 = this.j;
                if (i8 == this.i.length && i8 != 0) {
                    int i9 = 0;
                    while (true) {
                        iArr = this.i;
                        if (i2 >= i8) {
                            break;
                        }
                        int i10 = iArr[i2];
                        if (i10 >= 0 && this.f[i10] != null) {
                            iArr[i9] = i10;
                            i9++;
                        }
                        i2++;
                    }
                    int length4 = iArr.length;
                    for (int i11 = i9; i11 < length4; i11++) {
                        this.i[i11] = -1;
                    }
                    this.j = i9;
                }
                this.f[i] = str;
                this.g[i] = obj;
                int[] iArr5 = this.i;
                int i12 = this.j;
                this.j = i12 + 1;
                iArr5[i12] = i;
                this.h++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.g;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.f.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.h > 0) {
            String[] strArr = this.f;
            ArraysKt.t(0, strArr.length, null, strArr);
            Object[] objArr = this.g;
            ArraysKt.t(0, objArr.length, null, objArr);
            ArraysKt.u(this.i, -1, 0, 6);
            this.h = 0;
            this.j = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj != null && this.h != 0) {
            int length = this.g.length;
            for (int i = 0; i < length; i++) {
                if (this.f[i] != null && Intrinsics.a(this.g[i], obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        EntrySet entrySet = this.l;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.l = entrySet2;
        return entrySet2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CaseInsensitiveMap) {
            CaseInsensitiveMap caseInsensitiveMap = (CaseInsensitiveMap) obj;
            if (caseInsensitiveMap.h == this.h) {
                int length = this.f.length;
                for (int i = 0; i < length; i++) {
                    String str = this.f[i];
                    if (str != null) {
                        if (!Intrinsics.a(caseInsensitiveMap.get(str), this.g[i])) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA;
        if ((obj instanceof String) && (iA = a((String) obj)) >= 0) {
            return this.g[iA];
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.f.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            String str = this.f[i];
            if (str != null) {
                int iA = Companion.a(str);
                Object obj = this.g[i];
                iHashCode += iA ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.h == 0;
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        KeySet keySet = this.k;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.k = keySet2;
        return keySet2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA;
        int i;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.g[iA];
        int i2 = this.j;
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.i;
            if (iArr[i3] == iA) {
                iArr[i3] = -1;
                break;
            }
        }
        String[] strArr = this.f;
        strArr[iA] = null;
        this.g[iA] = null;
        this.h--;
        int i4 = iA + 1;
        int length = strArr.length;
        while (true) {
            int i5 = i4 & (length - 1);
            String[] strArr2 = this.f;
            String str = strArr2[i5];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.g;
            Object obj3 = objArr[i5];
            strArr2[i5] = null;
            objArr[i5] = null;
            this.h--;
            obj3.getClass();
            int iA2 = Companion.a(str);
            int length2 = this.f.length;
            while (true) {
                i = iA2 & (length2 - 1);
                String[] strArr3 = this.f;
                String str2 = strArr3[i];
                if (str2 == null) {
                    strArr3[i] = str;
                    this.g[i] = obj3;
                    this.h++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.g[i] = obj3;
                    break;
                }
                iA2 = i + 1;
                length2 = this.f.length;
            }
            int i6 = this.j;
            for (int i7 = 0; i7 < i6; i7++) {
                int[] iArr2 = this.i;
                if (iArr2[i7] == i5) {
                    iArr2[i7] = i;
                    break;
                }
            }
            i4 = i5 + 1;
            length = this.f.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    @Override // java.util.Map
    public final Collection values() {
        ValueCollection valueCollection = this.m;
        if (valueCollection != null) {
            return valueCollection;
        }
        ValueCollection valueCollection2 = new ValueCollection();
        this.m = valueCollection2;
        return valueCollection2;
    }
}
