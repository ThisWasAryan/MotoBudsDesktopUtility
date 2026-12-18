package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import defpackage.l;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class FontCharacter {
    public final ArrayList a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public FontCharacter(ArrayList arrayList, char c, double d, String str, String str2) {
        this.a = arrayList;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + l.e(str, c * 31, 31);
    }

    public final int hashCode() {
        return a(this.b, this.e, this.d);
    }
}
