package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.h9;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class zzcy extends AbstractMap {
    public Object[] f;
    public int g;
    public Map h;
    public boolean i;
    public volatile zzcx j;
    public Map k;

    public /* synthetic */ zzcy() {
        Map map = Collections.EMPTY_MAP;
        this.h = map;
        this.k = map;
    }

    public void a() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    public final Map.Entry b(int i) {
        if (i < this.g) {
            return (zzcv) this.f[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public final Set c() {
        return this.h.isEmpty() ? Collections.EMPTY_SET : this.h.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.g != 0) {
            this.f = null;
            this.g = 0;
        }
        if (this.h.isEmpty()) {
            return;
        }
        this.h.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.h.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((zzcv) this.f[iF]).setValue(obj);
        }
        g();
        if (this.f == null) {
            this.f = new Object[16];
        }
        int i = -(iF + 1);
        if (i >= 16) {
            return h().put(comparable, obj);
        }
        if (this.g == 16) {
            zzcv zzcvVar = (zzcv) this.f[15];
            this.g = 15;
            h().put(zzcvVar.f, zzcvVar.g);
        }
        Object[] objArr = this.f;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f[i] = new zzcv(this, comparable, obj);
        this.g++;
        return null;
    }

    public final Object e(int i) {
        g();
        Object[] objArr = this.f;
        Object obj = ((zzcv) objArr[i]).g;
        System.arraycopy(objArr, i + 1, objArr, i, (this.g - i) - 1);
        this.g--;
        if (!this.h.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            Object[] objArr2 = this.f;
            int i2 = this.g;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzcv(this, (Comparable) entry.getKey(), entry.getValue());
            this.g++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.j == null) {
            this.j = new zzcx(this);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcy)) {
            return super.equals(obj);
        }
        zzcy zzcyVar = (zzcy) obj;
        int size = size();
        if (size != zzcyVar.size()) {
            return false;
        }
        int i = this.g;
        if (i != zzcyVar.g) {
            return entrySet().equals(zzcyVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!b(i2).equals(zzcyVar.b(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.h.equals(zzcyVar.h);
        }
        return true;
    }

    public final int f(Comparable comparable) {
        int i = this.g;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((zzcv) this.f[i2]).f);
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((zzcv) this.f[i4]).f);
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final void g() {
        if (this.i) {
            h9.b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((zzcv) this.f[iF]).g : this.h.get(comparable);
    }

    public final SortedMap h() {
        g();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.g;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f[i2].hashCode();
        }
        return this.h.size() > 0 ? this.h.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return e(iF);
        }
        if (this.h.isEmpty()) {
            return null;
        }
        return this.h.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.h.size() + this.g;
    }
}
