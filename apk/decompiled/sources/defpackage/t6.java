package defpackage;

import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Observer;
import com.motorola.motobuds.ui.activity.HomeActivity;
import kotlin.Pair;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t6 implements Observer {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ t6(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void e(Object obj) {
        int i = this.f;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                ((ProducerScope) obj2).t(obj);
                break;
            case 1:
                HomeActivity homeActivity = (HomeActivity) obj2;
                Pair pair = (Pair) obj;
                if (pair == null) {
                    String str = HomeActivity.c0;
                } else {
                    Log.d(HomeActivity.c0, "onViewCreated: selectedDevice " + pair);
                    homeActivity.V((String) pair.f, (String) pair.g);
                }
                break;
            default:
                ((MutableState) obj2).setValue(obj);
                break;
        }
    }
}
