package com.google.android.material.progressindicator;

import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {
    public int h;
    public int i;
    public boolean j;
    public int k;

    @Override // com.google.android.material.progressindicator.BaseProgressIndicatorSpec
    public final void a() {
        super.a();
        if (this.k < 0) {
            j.x("Stop indicator size must be >= 0.");
            return;
        }
        if (this.h == 0) {
            if (this.b > 0 && this.g == 0) {
                j.x("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            } else {
                if (this.c.length >= 3) {
                    return;
                }
                j.x("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
