package com.motorola.motobuds.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.activity.result.ActivityResultLauncher;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$onViewCreated$4", f = "FirmwareUpdateFragment.kt", l = {184}, m = "invokeSuspend", v = 2)
final class FirmwareUpdateFragment$onViewCreated$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareUpdateFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareUpdateFragment$onViewCreated$4(FirmwareUpdateFragment firmwareUpdateFragment, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareUpdateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareUpdateFragment$onViewCreated$4(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((FirmwareUpdateFragment$onViewCreated$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        final FirmwareUpdateFragment firmwareUpdateFragment = this.k;
        SharedFlowImpl sharedFlowImpl = firmwareUpdateFragment.o0().q;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$onViewCreated$4.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                String str = FirmwareUpdateFragment.C0;
                final FirmwareUpdateFragment firmwareUpdateFragment2 = firmwareUpdateFragment;
                if (!firmwareUpdateFragment2.A0().q && !firmwareUpdateFragment2.v0) {
                    firmwareUpdateFragment2.v0 = true;
                    FragmentActivity fragmentActivityB0 = firmwareUpdateFragment2.b0();
                    MenuProvider menuProvider = new MenuProvider() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment.onViewCreated.4.1.1
                        @Override // androidx.core.view.MenuProvider
                        public final boolean a(MenuItem menuItem) {
                            menuItem.getClass();
                            boolean z = Logger.a;
                            Log.d(Logger.Companion.a(), "Local Update Triggered");
                            ActivityResultLauncher activityResultLauncher = firmwareUpdateFragment2.A0;
                            activityResultLauncher.getClass();
                            Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                            uri.getClass();
                            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent.addCategory("android.intent.category.OPENABLE");
                            intent.setType("application/octet-stream");
                            intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                            activityResultLauncher.a(intent);
                            return true;
                        }

                        @Override // androidx.core.view.MenuProvider
                        public final void c(Menu menu, MenuInflater menuInflater) {
                            menu.getClass();
                            menuInflater.getClass();
                            menuInflater.inflate(R.menu.menu_firmware_update, menu);
                        }
                    };
                    LifecycleOwner lifecycleOwnerA = firmwareUpdateFragment2.A();
                    Lifecycle.State state = Lifecycle.State.h;
                    lifecycleOwnerA.getClass();
                    fragmentActivityB0.h.a(menuProvider, lifecycleOwnerA, state);
                }
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlowImpl.b(flowCollector, this);
        return coroutineSingletons;
    }
}
