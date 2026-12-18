package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class BackHandlerKt$BackHandler$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackHandlerKt$BackHandler$3(int i, Function0 function0) {
        super(2);
        this.g = function0;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int i2 = this.h | 1;
        ComposerImpl composerImplO = ((Composer) obj).o(-361453782);
        if ((i2 & 6) == 0) {
            i = (composerImplO.c(true) ? 4 : 2) | i2;
        } else {
            i = i2;
        }
        int i3 = i2 & 48;
        Function0 function0 = this.g;
        if (i3 == 0) {
            i |= composerImplO.I(function0) ? 32 : 16;
        }
        if ((i & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final MutableState mutableStateJ = SnapshotStateKt.j(function0, composerImplO);
            composerImplO.e(-971159753);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (objF == composer$Companion$Empty$1) {
                objF = new OnBackPressedCallback() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1
                    {
                        super(true);
                    }

                    @Override // androidx.activity.OnBackPressedCallback
                    public final void e() {
                        ((Function0) mutableStateJ.getF()).invoke();
                    }
                };
                composerImplO.C(objF);
            }
            final BackHandlerKt$BackHandler$backCallback$1$1 backHandlerKt$BackHandler$backCallback$1$1 = (BackHandlerKt$BackHandler$backCallback$1$1) objF;
            composerImplO.T(false);
            composerImplO.e(-971159481);
            boolean zC = composerImplO.c(true) | composerImplO.I(backHandlerKt$BackHandler$backCallback$1$1);
            Object objF2 = composerImplO.f();
            if (zC || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function0<Unit>() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        i(true);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            composerImplO.J((Function0) objF2);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalOnBackPressedDispatcherOwner.a;
            composerImplO.e(-2068013981);
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerA = (OnBackPressedDispatcherOwner) composerImplO.w(LocalOnBackPressedDispatcherOwner.a);
            composerImplO.e(1680121597);
            if (onBackPressedDispatcherOwnerA == null) {
                onBackPressedDispatcherOwnerA = ViewTreeOnBackPressedDispatcherOwner.a((View) composerImplO.w(AndroidCompositionLocals_androidKt.f));
            }
            composerImplO.G();
            if (onBackPressedDispatcherOwnerA == null) {
                Object baseContext = (Context) composerImplO.w(AndroidCompositionLocals_androidKt.b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    }
                    if (baseContext instanceof OnBackPressedDispatcherOwner) {
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                onBackPressedDispatcherOwnerA = (OnBackPressedDispatcherOwner) baseContext;
            }
            composerImplO.G();
            if (onBackPressedDispatcherOwnerA == null) {
                j.m("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
                return null;
            }
            final OnBackPressedDispatcher h = onBackPressedDispatcherOwnerA.getH();
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
            composerImplO.e(-971159120);
            boolean zI = composerImplO.I(h) | composerImplO.I(lifecycleOwner) | composerImplO.I(backHandlerKt$BackHandler$backCallback$1$1);
            Object objF3 = composerImplO.f();
            if (zI || objF3 == composer$Companion$Empty$1) {
                objF3 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        OnBackPressedDispatcher onBackPressedDispatcher = h;
                        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                        final BackHandlerKt$BackHandler$backCallback$1$1 backHandlerKt$BackHandler$backCallback$1$2 = backHandlerKt$BackHandler$backCallback$1$1;
                        onBackPressedDispatcher.a(lifecycleOwner2, backHandlerKt$BackHandler$backCallback$1$2);
                        return new DisposableEffectResult() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                h();
                            }
                        };
                    }
                };
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            EffectsKt.a(lifecycleOwner, h, (Function1) objF3, composerImplO);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new BackHandlerKt$BackHandler$3(i2, function0);
        }
        return Unit.a;
    }
}
