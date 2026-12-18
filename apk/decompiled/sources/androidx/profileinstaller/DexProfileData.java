package androidx.profileinstaller;

import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class DexProfileData {
    public final String a;
    public final String b;
    public final long c;
    public long d = 0;
    public int e;
    public final int f;
    public final int g;
    public int[] h;
    public final TreeMap i;

    public DexProfileData(String str, String str2, long j, int i, int i2, int i3, int[] iArr, TreeMap treeMap) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = iArr;
        this.i = treeMap;
    }
}
