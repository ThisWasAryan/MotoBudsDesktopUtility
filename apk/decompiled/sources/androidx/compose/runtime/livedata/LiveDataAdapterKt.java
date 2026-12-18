package androidx.compose.runtime.livedata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import defpackage.t6;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LiveDataAdapterKt {
    public static final MutableState a(final MutableLiveData mutableLiveData, Composer composer) {
        composer.e(411178300);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.w(AndroidCompositionLocals_androidKt.d);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = SnapshotStateKt.e(mutableLiveData.e != LiveData.k ? mutableLiveData.d() : 2, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        final MutableState mutableState = (MutableState) objF;
        EffectsKt.a(mutableLiveData, lifecycleOwner, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.runtime.livedata.LiveDataAdapterKt$observeAsState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                final t6 t6Var = new t6(2, mutableState);
                LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                final LiveData liveData = mutableLiveData;
                liveData.e(lifecycleOwner2, t6Var);
                return new DisposableEffectResult() { // from class: androidx.compose.runtime.livedata.LiveDataAdapterKt$observeAsState$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() {
                        liveData.j(t6Var);
                    }
                };
            }
        }, composer);
        composer.G();
        return mutableState;
    }
}
