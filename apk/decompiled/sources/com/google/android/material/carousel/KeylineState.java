package com.google.android.material.carousel;

import defpackage.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class KeylineState {
    public final float a;
    public final List b;
    public final int c;
    public final int d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        public final float a;
        public final float b;
        public Keyline d;
        public Keyline e;
        public final ArrayList c = new ArrayList();
        public int f = -1;
        public int g = -1;
        public float h = 0.0f;
        public int i = -1;

        public Builder(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        public final void a(float f, float f2, float f3, boolean z, boolean z2) {
            float fAbs;
            float f4 = f3 / 2.0f;
            float f5 = f - f4;
            float f6 = f4 + f;
            float f7 = this.b;
            if (f6 > f7) {
                fAbs = Math.abs(f6 - Math.max(f6 - f3, f7));
            } else {
                fAbs = 0.0f;
                if (f5 < 0.0f) {
                    fAbs = Math.abs(f5 - Math.min(f5 + f3, 0.0f));
                }
            }
            b(f, f2, f3, z, z2, fAbs, 0.0f, 0.0f);
        }

        public final void b(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, float f6) {
            if (f3 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.c;
            if (z2) {
                if (z) {
                    j.x("Anchor keylines cannot be focal.");
                    return;
                }
                int i = this.i;
                if (i != -1 && i != 0) {
                    j.x("Anchor keylines must be either the first or last keyline.");
                    return;
                }
                this.i = arrayList.size();
            }
            Keyline keyline = new Keyline(Float.MIN_VALUE, f, f2, f3, z2, f4, f5, f6);
            Keyline keyline2 = this.d;
            if (z) {
                if (keyline2 == null) {
                    this.d = keyline;
                    this.f = arrayList.size();
                }
                if (this.g != -1 && arrayList.size() - this.g > 1) {
                    j.x("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                    return;
                } else if (f3 != this.d.d) {
                    j.x("Keylines that are marked as focal must all have the same masked item size.");
                    return;
                } else {
                    this.e = keyline;
                    this.g = arrayList.size();
                }
            } else if (keyline2 == null && f3 < this.h) {
                j.x("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                return;
            } else if (this.e != null && f3 > this.h) {
                j.x("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                return;
            }
            this.h = f3;
            arrayList.add(keyline);
        }

        public final void c(float f, float f2, float f3, int i, boolean z) {
            if (i <= 0 || f3 <= 0.0f) {
                return;
            }
            for (int i2 = 0; i2 < i; i2++) {
                a((i2 * f3) + f, f2, f3, z, false);
            }
        }

        public final KeylineState d() {
            if (this.d == null) {
                j.m("There must be a keyline marked as focal.");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.c;
                int size = arrayList2.size();
                float f = this.a;
                if (i >= size) {
                    return new KeylineState(f, arrayList, this.f, this.g);
                }
                Keyline keyline = (Keyline) arrayList2.get(i);
                arrayList.add(new Keyline((i * f) + (this.d.b - (this.f * f)), keyline.b, keyline.c, keyline.d, keyline.e, keyline.f, keyline.g, keyline.h));
                i++;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Keyline {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final boolean e;
        public final float f;
        public final float g;
        public final float h;

        public Keyline(float f, float f2, float f3, float f4, boolean z, float f5, float f6, float f7) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = z;
            this.f = f5;
            this.g = f6;
            this.h = f7;
        }
    }

    public KeylineState(float f, ArrayList arrayList, int i, int i2) {
        this.a = f;
        this.b = Collections.unmodifiableList(arrayList);
        this.c = i;
        this.d = i2;
    }

    public final Keyline a() {
        return (Keyline) this.b.get(this.c);
    }

    public final Keyline b() {
        return (Keyline) this.b.get(0);
    }

    public final Keyline c() {
        return (Keyline) this.b.get(this.d);
    }

    public final Keyline d() {
        List list = this.b;
        return (Keyline) list.get(list.size() - 1);
    }
}
