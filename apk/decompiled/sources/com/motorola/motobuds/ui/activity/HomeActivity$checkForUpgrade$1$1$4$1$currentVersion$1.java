package com.motorola.motobuds.ui.activity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.UpdateType;
import com.motorola.motobuds.common.Utils;
import defpackage.y5;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity$checkForUpgrade$1$1$4$1$currentVersion$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
final class HomeActivity$checkForUpgrade$1$1$4$1$currentVersion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public final /* synthetic */ UpdateType j;
    public final /* synthetic */ HomeActivity k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[UpdateType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                UpdateType updateType = UpdateType.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                UpdateType updateType2 = UpdateType.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$checkForUpgrade$1$1$4$1$currentVersion$1(UpdateType updateType, HomeActivity homeActivity, Continuation continuation) {
        super(2, continuation);
        this.j = updateType;
        this.k = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeActivity$checkForUpgrade$1$1$4$1$currentVersion$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivity$checkForUpgrade$1$1$4$1$currentVersion$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jG;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        int iOrdinal = this.j.ordinal();
        HomeActivity homeActivity = this.k;
        if (iOrdinal == 0) {
            Set set = Utils.a;
            jG = homeActivity.getPackageManager().getPackageInfo(homeActivity.getPackageName(), 0).versionCode;
        } else if (iOrdinal == 1) {
            Set set2 = Utils.a;
            jG = Utils.g(homeActivity, "com.motorola.iotservice");
        } else {
            if (iOrdinal != 2) {
                y5.d();
                return null;
            }
            Set set3 = Utils.a;
            jG = Utils.g(homeActivity, "com.motorola.wireless");
        }
        return new Long(jG);
    }
}
