package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.databinding.LayoutConnectedDeviceSectionBinding;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.service.AmbientSoundService;
import defpackage.a3;
import defpackage.e2;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1", f = "BudsDetailFragment.kt", l = {190}, m = "invokeSuspend", v = 2)
final class BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AmbientSoundService k;
    public final /* synthetic */ BudsDetailFragment l;

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "", "", "", "isPlaying", "activeIds", "seconds"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1$1", f = "BudsDetailFragment.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function4<Boolean, Set<? extends String>, Long, Continuation<? super Triple<? extends Boolean, ? extends Set<? extends String>, ? extends Long>>, Object> {
        public /* synthetic */ boolean j;
        public /* synthetic */ Set k;
        public /* synthetic */ long l;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.j;
            Set set = this.k;
            long j = this.l;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            return new Triple(Boolean.valueOf(z), set, new Long(j));
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            long jLongValue = ((Number) obj3).longValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.j = zBooleanValue;
            anonymousClass1.k = (Set) obj2;
            anonymousClass1.l = jLongValue;
            return anonymousClass1.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1(AmbientSoundService ambientSoundService, BudsDetailFragment budsDetailFragment, Continuation continuation) {
        super(2, continuation);
        this.k = ambientSoundService;
        this.l = budsDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final AmbientSoundService ambientSoundService = this.k;
            StateFlow stateFlow = ambientSoundService.w;
            StateFlow stateFlow2 = ambientSoundService.y;
            StateFlow stateFlow3 = ambientSoundService.E;
            final AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, null);
            final Flow[] flowArr = {stateFlow, stateFlow2, stateFlow3};
            Flow<Object> flow = new Flow<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1"}, k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", l = {329, 258}, m = "invokeSuspend", v = 1)
                @SourceDebugExtension
                public final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<Object>, Object[], Continuation<? super Unit>, Object> {
                    public FlowCollector j;
                    public int k;
                    public /* synthetic */ FlowCollector l;
                    public /* synthetic */ Object[] m;
                    public final /* synthetic */ Function4 n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Continuation continuation, Function4 function4) {
                        super(3, continuation);
                        this.n = function4;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2((Continuation) obj3, this.n);
                        anonymousClass2.l = (FlowCollector) obj;
                        anonymousClass2.m = (Object[]) obj2;
                        return anonymousClass2.invokeSuspend(Unit.a);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
                    
                        if (r0.emit(r8, r7) == r2) goto L15;
                     */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                        /*
                            r7 = this;
                            kotlinx.coroutines.flow.FlowCollector r0 = r7.l
                            java.lang.Object[] r1 = r7.m
                            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                            int r3 = r7.k
                            r4 = 2
                            r5 = 1
                            r6 = 0
                            if (r3 == 0) goto L21
                            if (r3 == r5) goto L1b
                            if (r3 != r4) goto L15
                            kotlin.ResultKt.b(r8)
                            goto L4b
                        L15:
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            defpackage.j.m(r7)
                            return r6
                        L1b:
                            kotlinx.coroutines.flow.FlowCollector r0 = r7.j
                            kotlin.ResultKt.b(r8)
                            goto L3c
                        L21:
                            kotlin.ResultKt.b(r8)
                            r8 = 0
                            r8 = r1[r8]
                            r3 = r1[r5]
                            r1 = r1[r4]
                            r7.l = r6
                            r7.m = r6
                            r7.j = r0
                            r7.k = r5
                            kotlin.jvm.functions.Function4 r5 = r7.n
                            java.lang.Object r8 = r5.k(r8, r3, r1, r7)
                            if (r8 != r2) goto L3c
                            goto L4a
                        L3c:
                            r7.l = r6
                            r7.m = r6
                            r7.j = r6
                            r7.k = r4
                            java.lang.Object r7 = r0.emit(r8, r7)
                            if (r7 != r2) goto L4b
                        L4a:
                            return r2
                        L4b:
                            kotlin.Unit r7 = kotlin.Unit.a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public final Object b(FlowCollector flowCollector, Continuation continuation) {
                    Object objA = CombineKt.a(continuation, FlowKt__ZipKt$nullArrayFactory$1.f, new AnonymousClass2(null, anonymousClass1), flowCollector, flowArr);
                    return objA == CoroutineSingletons.f ? objA : Unit.a;
                }
            };
            final BudsDetailFragment budsDetailFragment = this.l;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$mAmbientSoundConnection$1$onServiceConnected$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Triple triple = (Triple) obj2;
                    boolean zBooleanValue = ((Boolean) triple.f).booleanValue();
                    long jLongValue = ((Number) triple.h).longValue();
                    BudsDetailFragment budsDetailFragment2 = budsDetailFragment;
                    FragmentBudsDetailsBinding fragmentBudsDetailsBinding = (FragmentBudsDetailsBinding) budsDetailFragment2.l0;
                    Unit unit = Unit.a;
                    if (fragmentBudsDetailsBinding == null) {
                        return unit;
                    }
                    LayoutConnectedDeviceSectionBinding layoutConnectedDeviceSectionBinding = fragmentBudsDetailsBinding.E;
                    if (zBooleanValue) {
                        AppCompatImageView appCompatImageView = layoutConnectedDeviceSectionBinding.C;
                        CustomPreference customPreference = layoutConnectedDeviceSectionBinding.z;
                        appCompatImageView.setImageResource(R.drawable.ic_ambient_pause);
                        appCompatImageView.setImageTintList(null);
                        appCompatImageView.setOnClickListener(new e2(2, ambientSoundService));
                        String str = BudsDetailFragment.Q0;
                        Context contextS = budsDetailFragment2.s();
                        if (contextS != null) {
                            if (jLongValue > 0) {
                                String strD = Utils.d(jLongValue);
                                TypedValue typedValue = new TypedValue();
                                contextS.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
                                int i2 = typedValue.data;
                                SpannableString spannableString = new SpannableString(strD);
                                spannableString.setSpan(new ForegroundColorSpan(i2), 0, spannableString.length(), 33);
                                customPreference.setSummary(spannableString);
                            } else {
                                customPreference.setSummary(budsDetailFragment2.x(R.string.ambient_sound_desc));
                            }
                        }
                    } else {
                        AppCompatImageView appCompatImageView2 = layoutConnectedDeviceSectionBinding.C;
                        appCompatImageView2.setImageResource(R.drawable.arrow);
                        appCompatImageView2.setImageTintList(ColorStateList.valueOf(budsDetailFragment2.d0().getColor(R.color.dynamic_on_surface)));
                        appCompatImageView2.setOnClickListener(new a3(budsDetailFragment2, 17));
                        layoutConnectedDeviceSectionBinding.z.setSummary(budsDetailFragment2.x(R.string.ambient_sound_desc));
                    }
                    layoutConnectedDeviceSectionBinding.C.setVisibility(0);
                    return unit;
                }
            };
            this.j = 1;
            if (flow.b(flowCollector, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
