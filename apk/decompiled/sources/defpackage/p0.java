package defpackage;

import androidx.compose.ui.viewinterop.AndroidViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Function0 g;

    public /* synthetic */ p0(int i, Function0 function0) {
        this.f = i;
        this.g = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Function0 function0 = this.g;
        switch (i) {
            case 0:
                function0.invoke();
                break;
            case 1:
                Function1 function1 = AndroidViewHolder.B;
                function0.invoke();
                break;
            case 2:
                function0.invoke();
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
