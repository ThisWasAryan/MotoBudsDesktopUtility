package com.motorola.motobuds.ui.activity;

import android.companion.AssociationInfo;
import android.companion.AssociationRequest;
import android.companion.BluetoothDeviceFilter;
import android.companion.CompanionDeviceManager;
import android.content.IntentSender;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.activity.result.IntentSenderRequest;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.common.Logger;
import defpackage.e1;
import defpackage.e3;
import defpackage.j;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$requestForCDMPermission$1", f = "BudsDetailedInfoActivity.kt", l = {356}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoActivity$requestForCDMPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailedInfoActivity k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoActivity$requestForCDMPermission$1(BudsDetailedInfoActivity budsDetailedInfoActivity, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailedInfoActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoActivity$requestForCDMPermission$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoActivity$requestForCDMPermission$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.companion.CompanionDeviceManager$Callback, com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$requestAssociation$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            e3.z("In requestForCDMPermission() : thread name : ", Thread.currentThread().getName(), BudsDetailedInfoActivity.t0);
            String str = budsDetailedInfoActivity.T;
            this.j = 1;
            BluetoothDeviceFilter bluetoothDeviceFilterBuild = new BluetoothDeviceFilter.Builder().setAddress(str).build();
            bluetoothDeviceFilterBuild.getClass();
            AssociationRequest associationRequestBuild = new AssociationRequest.Builder().addDeviceFilter(bluetoothDeviceFilterBuild).setSingleDevice(true).build();
            associationRequestBuild.getClass();
            final CompletableDeferred completableDeferredA = CompletableDeferredKt.a(null);
            ?? r4 = new CompanionDeviceManager.Callback() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$requestAssociation$callback$1
                @Override // android.companion.CompanionDeviceManager.Callback
                public final void onAssociationCreated(AssociationInfo associationInfo) {
                    associationInfo.getClass();
                    boolean z = Logger.a;
                    Log.i(Logger.Companion.a(), "Associate: onAssociationCreated");
                }

                @Override // android.companion.CompanionDeviceManager.Callback
                public final void onAssociationPending(IntentSender intentSender) {
                    intentSender.getClass();
                    boolean z = Logger.a;
                    Log.d(Logger.Companion.a(), "Associate: onAssociationPending");
                    completableDeferredA.b1(intentSender);
                }

                @Override // android.companion.CompanionDeviceManager.Callback
                public final void onDeviceFound(IntentSender intentSender) {
                    intentSender.getClass();
                    boolean z = Logger.a;
                    Log.i(Logger.Companion.a(), "Associate: onDeviceFound");
                    completableDeferredA.b1(intentSender);
                }

                @Override // android.companion.CompanionDeviceManager.Callback
                public final void onFailure(CharSequence charSequence) {
                    boolean z = Logger.a;
                    Log.e(Logger.Companion.a(), "Associate: onFailure");
                    String string = charSequence != null ? charSequence.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    completableDeferredA.f(new IllegalStateException(string));
                }
            };
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "Associate: Request associate");
            int i2 = Build.VERSION.SDK_INT;
            Lazy lazy = budsDetailedInfoActivity.g0;
            if (i2 >= 33) {
                ((CompanionDeviceManager) lazy.getValue()).associate(associationRequestBuild, new e1(2), (CompanionDeviceManager.Callback) r4);
            } else {
                ((CompanionDeviceManager) lazy.getValue()).associate(associationRequestBuild, (CompanionDeviceManager.Callback) r4, (Handler) null);
            }
            obj = completableDeferredA.b0(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        IntentSender intentSender = (IntentSender) obj;
        ActivityResultRegistry$register$2 activityResultRegistry$register$2 = budsDetailedInfoActivity.q0;
        IntentSenderRequest.Builder builder = new IntentSenderRequest.Builder(intentSender);
        activityResultRegistry$register$2.a(new IntentSenderRequest(intentSender, null, builder.a, builder.b));
        return Unit.a;
    }
}
