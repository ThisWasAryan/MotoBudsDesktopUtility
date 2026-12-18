package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.IdentityArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class Recomposer$performRecompose$1$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ IdentityArraySet g;
    public final /* synthetic */ ControlledComposition h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$performRecompose$1$1(ControlledComposition controlledComposition, IdentityArraySet identityArraySet) {
        super(0);
        this.g = identityArraySet;
        this.h = controlledComposition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IdentityArraySet identityArraySet = this.g;
        Object[] objArr = identityArraySet.g;
        int i = identityArraySet.f;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            obj.getClass();
            this.h.o(obj);
        }
        return Unit.a;
    }
}
