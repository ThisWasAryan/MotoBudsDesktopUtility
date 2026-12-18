package com.motorola.motobuds.ui.activity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.ui.AppBarConfiguration;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* synthetic */ class BudsDetailedInfoActivity$mAppBarConfiguration$2$1 implements AppBarConfiguration.OnNavigateUpListener, FunctionAdapter {
    public final /* synthetic */ BudsDetailedInfoActivity f;

    public BudsDetailedInfoActivity$mAppBarConfiguration$2$1(BudsDetailedInfoActivity budsDetailedInfoActivity) {
        this.f = budsDetailedInfoActivity;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function a() {
        return new FunctionReferenceImpl(0, this.f, BudsDetailedInfoActivity.class, "onSupportNavigateUp", "onSupportNavigateUp()Z", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AppBarConfiguration.OnNavigateUpListener) && (obj instanceof FunctionAdapter)) {
            return a().equals(((FunctionAdapter) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
