package com.motorola.motobuds;

import android.content.ComponentName;
import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.startup.Initializer;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.EmbeddingAspectRatio;
import androidx.window.embedding.EmbeddingBackend;
import androidx.window.embedding.ExtensionEmbeddingBackend;
import androidx.window.embedding.RuleController;
import androidx.window.embedding.SplitAttributes;
import androidx.window.embedding.SplitPairFilter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.embedding.SplitRule;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/SplitInitializer;", "Landroidx/startup/Initializer;", "Landroidx/window/embedding/RuleController;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SplitInitializer implements Initializer<RuleController> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/SplitInitializer$Companion;", "", "", "THRESHOLD_DEFAULT_DP", "I", "THRESHOLD_FOLDABLE_COMPACT_DP", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.startup.Initializer
    public final List a() {
        return EmptyList.f;
    }

    @Override // androidx.startup.Initializer
    public final Object b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        EmbeddingBackend.Companion companion = EmbeddingBackend.a;
        applicationContext.getClass();
        companion.getClass();
        ExtensionEmbeddingBackend extensionEmbeddingBackendA = EmbeddingBackend.Companion.a(applicationContext);
        RuleController ruleController = new RuleController();
        SplitPairFilter splitPairFilter = new SplitPairFilter(new ComponentName(context, (Class<?>) HomeActivity.class), new ComponentName(context, (Class<?>) BudsDetailedInfoActivity.class));
        new SplitPairFilter(new ComponentName(context, (Class<?>) HomeActivity.class), new ComponentName(context, (Class<?>) AboutAppActivity.class));
        SplitAttributes.Builder builder = new SplitAttributes.Builder();
        SplitAttributes.SplitType splitType = SplitAttributes.SplitType.c;
        builder.a = SplitAttributes.SplitType.Companion.a(0.4f);
        builder.b = SplitAttributes.LayoutDirection.c;
        SplitAttributes splitAttributesA = builder.a();
        Set setD = SetsKt.d(splitPairFilter);
        new SplitPairRule.Builder(setD);
        extensionEmbeddingBackendA.a(new SplitPairRule(setD, splitAttributesA, SplitRule.FinishBehavior.d, SplitRule.FinishBehavior.c, true, 720, SplitRule.e, EmbeddingAspectRatio.c));
        extensionEmbeddingBackendA.a(new ActivityRule(ArraysKt.Z(new ActivityFilter[]{new ActivityFilter(new ComponentName(context, (Class<?>) PairingActivity.class)), new ActivityFilter(new ComponentName(context, (Class<?>) TutorialActivity.class)), new ActivityFilter(new ComponentName(context, (Class<?>) TransparentActivity.class))})));
        return ruleController;
    }
}
