package com.motorola.motobuds.generated.callback;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class OnClickListener implements View.OnClickListener {
    public final Listener f;
    public final int g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Listener {
        void b(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.f = listener;
        this.g = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f.b(this.g);
    }
}
