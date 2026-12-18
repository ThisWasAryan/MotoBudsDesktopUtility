package com.google.android.material.carousel;

import com.google.android.material.animation.AnimationUtils;
import defpackage.e3;
import defpackage.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class KeylineStateList {
    public final KeylineState a;
    public final List b;
    public final List c;
    public final float[] d;
    public final float[] e;
    public final float f;
    public final float g;

    public KeylineStateList(KeylineState keylineState, ArrayList arrayList, ArrayList arrayList2) {
        this.a = keylineState;
        this.b = Collections.unmodifiableList(arrayList);
        this.c = Collections.unmodifiableList(arrayList2);
        float f = ((KeylineState) e3.d(arrayList, 1)).b().a - keylineState.b().a;
        this.f = f;
        float f2 = keylineState.d().a - ((KeylineState) e3.d(arrayList2, 1)).d().a;
        this.g = f2;
        this.d = d(f, arrayList, true);
        this.e = d(f2, arrayList2, false);
    }

    public static float[] d(float f, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i = 1;
        while (i < size) {
            int i2 = i - 1;
            KeylineState keylineState = (KeylineState) arrayList.get(i2);
            KeylineState keylineState2 = (KeylineState) arrayList.get(i);
            fArr[i] = i == size + (-1) ? 1.0f : fArr[i2] + ((z ? keylineState2.b().a - keylineState.b().a : keylineState.d().a - keylineState2.d().a) / f);
            i++;
        }
        return fArr;
    }

    public static float[] e(List list, float f, float[] fArr) {
        int size = list.size();
        float f2 = fArr[0];
        int i = 1;
        while (i < size) {
            float f3 = fArr[i];
            if (f <= f3) {
                return new float[]{AnimationUtils.b(0.0f, 1.0f, f2, f3, f), i - 1, i};
            }
            i++;
            f2 = f3;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    public static KeylineState f(KeylineState keylineState, int i, int i2, float f, int i3, int i4, float f2) {
        ArrayList arrayList = new ArrayList(keylineState.b);
        arrayList.add(i2, (KeylineState.Keyline) arrayList.remove(i));
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.a, f2);
        float f3 = f;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i5);
            float f4 = keyline.d;
            builder.b((f4 / 2.0f) + f3, keyline.c, f4, i5 >= i3 && i5 <= i4, keyline.e, keyline.f, 0.0f, 0.0f);
            f3 += keyline.d;
            i5++;
        }
        return builder.d();
    }

    public static KeylineState g(KeylineState keylineState, float f, float f2, boolean z, float f3) {
        int i;
        List list = keylineState.b;
        ArrayList arrayList = new ArrayList(list);
        float f4 = keylineState.a;
        KeylineState.Builder builder = new KeylineState.Builder(f4, f2);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((KeylineState.Keyline) it.next()).e) {
                i2++;
            }
        }
        float size = f / (list.size() - i2);
        float f5 = z ? f : 0.0f;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i3);
            if (keyline.e) {
                i = i3;
                builder.b(keyline.b, keyline.c, keyline.d, false, true, keyline.f, 0.0f, 0.0f);
            } else {
                i = i3;
                boolean z2 = i >= keylineState.c && i <= keylineState.d;
                float f6 = keyline.d - size;
                float fB = CarouselStrategy.b(f6, f4, f3);
                float f7 = (f6 / 2.0f) + f5;
                float f8 = f7 - keyline.b;
                float f9 = keyline.f;
                float f10 = f8;
                if (!z) {
                    f8 = 0.0f;
                }
                if (z) {
                    f10 = 0.0f;
                }
                builder.b(f7, fB, f6, z2, false, f9, f8, f10);
                f5 += f6;
            }
            i3 = i + 1;
        }
        return builder.d();
    }

    public final KeylineState a() {
        List list = this.c;
        return (KeylineState) list.get(list.size() - 1);
    }

    public final KeylineState b(float f, float f2, float f3, boolean z) {
        float fB;
        List list;
        float[] fArr;
        float f4 = this.f;
        float f5 = f2 + f4;
        float f6 = this.g;
        float f7 = f3 - f6;
        float f8 = c().a().g;
        float f9 = a().c().h;
        if (f4 == f8) {
            f5 += f8;
        }
        if (f6 == f9) {
            f7 -= f9;
        }
        if (f < f5) {
            fB = AnimationUtils.b(1.0f, 0.0f, f2, f5, f);
            list = this.b;
            fArr = this.d;
        } else {
            if (f <= f7) {
                return this.a;
            }
            fB = AnimationUtils.b(0.0f, 1.0f, f7, f3, f);
            list = this.c;
            fArr = this.e;
        }
        if (z) {
            float[] fArrE = e(list, fB, fArr);
            return fArrE[0] >= 0.5f ? (KeylineState) list.get((int) fArrE[2]) : (KeylineState) list.get((int) fArrE[1]);
        }
        float[] fArrE2 = e(list, fB, fArr);
        KeylineState keylineState = (KeylineState) list.get((int) fArrE2[1]);
        KeylineState keylineState2 = (KeylineState) list.get((int) fArrE2[2]);
        float f10 = fArrE2[0];
        float f11 = keylineState.a;
        List list2 = keylineState.b;
        if (f11 != keylineState2.a) {
            j.x("Keylines being linearly interpolated must have the same item size.");
            return null;
        }
        List list3 = keylineState2.b;
        if (list2.size() != list3.size()) {
            j.x("Keylines being linearly interpolated must have the same number of keylines.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) list2.get(i);
            KeylineState.Keyline keyline2 = (KeylineState.Keyline) list3.get(i);
            arrayList.add(new KeylineState.Keyline(AnimationUtils.a(keyline.a, keyline2.a, f10), AnimationUtils.a(keyline.b, keyline2.b, f10), AnimationUtils.a(keyline.c, keyline2.c, f10), AnimationUtils.a(keyline.d, keyline2.d, f10), false, 0.0f, 0.0f, 0.0f));
        }
        return new KeylineState(keylineState.a, arrayList, AnimationUtils.c(f10, keylineState.c, keylineState2.c), AnimationUtils.c(f10, keylineState.d, keylineState2.d));
    }

    public final KeylineState c() {
        List list = this.b;
        return (KeylineState) list.get(list.size() - 1);
    }
}
