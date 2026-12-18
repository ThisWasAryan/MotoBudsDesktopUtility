package androidx.slice.builders.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.slice.Slice;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class GridRowBuilderListV1Impl extends TemplateBuilderImpl {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class CellBuilderImpl extends TemplateBuilderImpl {
        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void c(Slice.Builder builder) {
            Slice.Builder builder2 = this.a;
            builder2.a("horizontal");
            builder.c(builder2.d());
        }
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final void c(Slice.Builder builder) {
        builder.a("horizontal");
    }
}
