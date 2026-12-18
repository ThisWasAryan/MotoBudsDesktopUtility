package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a5 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ View g;

    public /* synthetic */ a5(View view, int i) {
        this.f = i;
        this.g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        View view = this.g;
        switch (i) {
            case 0:
                view.requestFocus();
                view.post(new a5(view, 2));
                break;
            case 1:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            default:
                ((InputMethodManager) ContextCompat.h(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }
}
