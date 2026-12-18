package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import defpackage.j9;
import defpackage.k9;
import defpackage.l9;
import defpackage.p7;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class MaterialDynamicColors {
    public static DynamicColor c() {
        return new DynamicColor("inverse_surface", new l9(19), new l9(21), false, null, null, null);
    }

    public final DynamicColor a() {
        return new DynamicColor("error", new l9(11), new l9(12), true, new l9(this, 29), new ContrastCurve(), new j9(this, 13));
    }

    public final DynamicColor b() {
        return new DynamicColor("error_container", new l9(26), new l9(27), true, new l9(this, 29), new ContrastCurve(), new j9(this, 15));
    }

    public final DynamicColor d() {
        return new DynamicColor("primary", new l9(28), new p7(2), true, new l9(this, 29), new ContrastCurve(), new j9(this, 0));
    }

    public final DynamicColor e() {
        return new DynamicColor("primary_container", new p7(19), new p7(20), true, new l9(this, 29), new ContrastCurve(), new j9(this, 3));
    }

    public final DynamicColor f() {
        return new DynamicColor("secondary", new k9(27), new k9(28), true, new l9(this, 29), new ContrastCurve(), new j9(this, 9));
    }

    public final DynamicColor g() {
        return new DynamicColor("secondary_container", new p7(13), new p7(14), true, new l9(this, 29), new ContrastCurve(), new j9(this, 2));
    }

    public final DynamicColor h() {
        return new DynamicColor("tertiary", new p7(3), new p7(4), true, new l9(this, 29), new ContrastCurve(), new j9(this, 1));
    }

    public final DynamicColor i() {
        return new DynamicColor("tertiary_container", new k9(22), new k9(23), true, new l9(this, 29), new ContrastCurve(), new j9(this, 7));
    }
}
