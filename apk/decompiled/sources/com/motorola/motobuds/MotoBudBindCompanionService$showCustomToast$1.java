package com.motorola.motobuds;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.widget.Toast;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.databinding.CustomToastLayoutBinding;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudBindCompanionService$showCustomToast$1", f = "MotoBudBindCompanionService.kt", l = {}, m = "invokeSuspend", v = 2)
final class MotoBudBindCompanionService$showCustomToast$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MotoBudBindCompanionService j;
    public final /* synthetic */ SpannableString k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudBindCompanionService$showCustomToast$1(MotoBudBindCompanionService motoBudBindCompanionService, SpannableString spannableString, Continuation continuation) {
        super(2, continuation);
        this.j = motoBudBindCompanionService;
        this.k = spannableString;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudBindCompanionService$showCustomToast$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MotoBudBindCompanionService$showCustomToast$1 motoBudBindCompanionService$showCustomToast$1 = (MotoBudBindCompanionService$showCustomToast$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        motoBudBindCompanionService$showCustomToast$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        MotoBudBindCompanionService motoBudBindCompanionService = this.j;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(motoBudBindCompanionService.getApplicationContext());
        int i = CustomToastLayoutBinding.B;
        androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        CustomToastLayoutBinding customToastLayoutBinding = (CustomToastLayoutBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.custom_toast_layout, null, false, null);
        customToastLayoutBinding.getClass();
        customToastLayoutBinding.z.setImageResource(R.drawable.ic_icon);
        customToastLayoutBinding.A.setText(this.k);
        Toast toast = new Toast(motoBudBindCompanionService.getApplicationContext());
        toast.setDuration(1);
        toast.setView(customToastLayoutBinding.j);
        toast.show();
        return Unit.a;
    }
}
