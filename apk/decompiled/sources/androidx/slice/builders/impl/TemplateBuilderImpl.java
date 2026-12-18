package androidx.slice.builders.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.slice.Slice;
import androidx.slice.SliceSpec;
import androidx.slice.SystemClock;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public abstract class TemplateBuilderImpl {
    public final Slice.Builder a;
    public final SliceSpec b;
    public final SystemClock c;

    public TemplateBuilderImpl(Slice.Builder builder, SliceSpec sliceSpec, SystemClock systemClock) {
        this.a = builder;
        this.b = sliceSpec;
        this.c = systemClock;
    }

    public abstract void c(Slice.Builder builder);

    public Slice d() {
        SliceSpec sliceSpec = this.b;
        Slice.Builder builder = this.a;
        builder.d = sliceSpec;
        c(builder);
        return builder.d();
    }

    public TemplateBuilderImpl(Slice.Builder builder, SliceSpec sliceSpec) {
        this(builder, sliceSpec, new SystemClock());
    }
}
