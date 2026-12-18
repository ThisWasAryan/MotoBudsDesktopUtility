package androidx.compose.runtime.saveable;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/runtime/saveable/SaverKt$Saver$1", "Landroidx/compose/runtime/saveable/Saver;", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SaverKt$Saver$1 implements Saver<Object, Object> {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ Function1 b;

    public SaverKt$Saver$1(Function1 function1, Function2 function2) {
        this.a = function2;
        this.b = function1;
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object a(Object obj) {
        return this.b.i(obj);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final Object b(SaverScope saverScope, Object obj) {
        return this.a.invoke(saverScope, obj);
    }
}
