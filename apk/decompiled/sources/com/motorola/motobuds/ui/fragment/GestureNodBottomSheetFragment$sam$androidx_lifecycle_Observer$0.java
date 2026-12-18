package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Observer;
import java.io.IOException;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GestureNodBottomSheetFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    public final /* synthetic */ defpackage.c f;

    public GestureNodBottomSheetFragment$sam$androidx_lifecycle_Observer$0(defpackage.c cVar) {
        this.f = cVar;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function a() {
        return this.f;
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void e(Object obj) throws IOException {
        this.f.i(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return this.f == ((FunctionAdapter) obj).a();
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
