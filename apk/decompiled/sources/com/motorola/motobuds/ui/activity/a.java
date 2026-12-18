package com.motorola.motobuds.ui.activity;

import androidx.navigation.ui.AppBarConfiguration;
import com.motorola.motobuds.R;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BaseActivity g;

    public /* synthetic */ a(BaseActivity baseActivity, int i) {
        this.f = i;
        this.g = baseActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        EmptySet emptySet = EmptySet.f;
        BaseActivity baseActivity = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                AppBarConfiguration.Builder builder = new AppBarConfiguration.Builder(SetsKt.d(Integer.valueOf(R.id.fragment_buds_details)));
                return new AppBarConfiguration(builder.a, new BudsDetailedInfoActivity$mAppBarConfiguration$2$1((BudsDetailedInfoActivity) baseActivity));
            case 1:
                String str2 = HomeActivity.c0;
                AppBarConfiguration.Builder builder2 = new AppBarConfiguration.Builder(emptySet);
                return new AppBarConfiguration(builder2.a, new HomeActivity$mAppBarConfiguration$2$1((HomeActivity) baseActivity));
            case 2:
                int i2 = PairingActivity.W;
                AppBarConfiguration.Builder builder3 = new AppBarConfiguration.Builder(emptySet);
                return new AppBarConfiguration(builder3.a, new PairingActivity$appBarConfiguration$2$1((PairingActivity) baseActivity));
            default:
                int i3 = TutorialActivity.V;
                AppBarConfiguration.Builder builder4 = new AppBarConfiguration.Builder(emptySet);
                return new AppBarConfiguration(builder4.a, new TutorialActivity$mAppBarConfiguration$2$1((TutorialActivity) baseActivity));
        }
    }
}
