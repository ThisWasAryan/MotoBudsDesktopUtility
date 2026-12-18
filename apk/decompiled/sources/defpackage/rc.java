package defpackage;

import androidx.core.util.Consumer;
import androidx.window.layout.WindowLayoutInfo;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc implements Consumer {
    public final /* synthetic */ int f;
    public final /* synthetic */ ProducerScope g;

    public /* synthetic */ rc(ProducerScope producerScope, int i) {
        this.f = i;
        this.g = producerScope;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.f;
        ProducerScope producerScope = this.g;
        switch (i) {
            case 0:
                producerScope.t((List) obj);
                break;
            default:
                producerScope.t((WindowLayoutInfo) obj);
                break;
        }
    }
}
