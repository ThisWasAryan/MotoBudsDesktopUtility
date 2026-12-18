package defpackage;

import android.location.Location;
import com.motorola.cn.cta.ctadialog.MotoCtaAdvanceDialog;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b9 implements Consumer {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b9(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                ((androidx.core.util.Consumer) obj2).accept((Location) obj);
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                ((MotoCtaAdvanceDialog) obj2).o.put((Integer) entry.getKey(), (CharSequence) entry.getValue());
                break;
        }
    }
}
