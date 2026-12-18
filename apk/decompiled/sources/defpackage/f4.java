package defpackage;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f4 implements ComponentFactory {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ f4(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object a(ComponentContainer componentContainer) {
        int i = this.f;
        return this.g;
    }
}
