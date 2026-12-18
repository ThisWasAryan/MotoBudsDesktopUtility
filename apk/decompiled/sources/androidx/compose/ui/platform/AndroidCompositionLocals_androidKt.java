package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.res.ImageVectorCache;
import androidx.os.SavedStateRegistry;
import androidx.os.SavedStateRegistryOwner;
import com.motorola.motobuds.R;
import defpackage.i4;
import defpackage.j;
import defpackage.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroid/content/res/Configuration;", "configuration", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidCompositionLocals_androidKt {
    public static final DynamicProvidableCompositionLocal a = new DynamicProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalConfiguration$1.g);
    public static final StaticProvidableCompositionLocal b = new StaticProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalContext$1.g);
    public static final StaticProvidableCompositionLocal c = new StaticProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalImageVectorCache$1.g);
    public static final StaticProvidableCompositionLocal d = new StaticProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalLifecycleOwner$1.g);
    public static final StaticProvidableCompositionLocal e = new StaticProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1.g);
    public static final StaticProvidableCompositionLocal f = new StaticProvidableCompositionLocal(AndroidCompositionLocals_androidKt$LocalView$1.g);

    public static final void a(final AndroidComposeView androidComposeView, final Function2 function2, Composer composer, final int i) {
        boolean z;
        boolean z2;
        ComposerImpl composerImplO = composer.o(1396852028);
        final Context context = androidComposeView.getContext();
        composerImplO.e(-492369756);
        Object objF = composerImplO.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (objF == composer$Companion$Empty$1) {
            objF = SnapshotStateKt.e(new Configuration(context.getResources().getConfiguration()), StructuralEqualityPolicy.a);
            composerImplO.C(objF);
        }
        composerImplO.T(false);
        final MutableState mutableState = (MutableState) objF;
        composerImplO.e(-797338989);
        boolean zI = composerImplO.I(mutableState);
        Object objF2 = composerImplO.f();
        if (zI || objF2 == composer$Companion$Empty$1) {
            objF2 = new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Configuration configuration = new Configuration((Configuration) obj);
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidCompositionLocals_androidKt.a;
                    mutableState.setValue(configuration);
                    return Unit.a;
                }
            };
            composerImplO.C(objF2);
        }
        composerImplO.T(false);
        androidComposeView.setConfigurationChangeObserver((Function1) objF2);
        composerImplO.e(-492369756);
        Object objF3 = composerImplO.f();
        if (objF3 == composer$Companion$Empty$1) {
            objF3 = new AndroidUriHandler();
            composerImplO.C(objF3);
        }
        composerImplO.T(false);
        final AndroidUriHandler androidUriHandler = (AndroidUriHandler) objF3;
        AndroidComposeView.ViewTreeOwners viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners == null) {
            j.m("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            return;
        }
        SavedStateRegistryOwner savedStateRegistryOwner = viewTreeOwners.b;
        composerImplO.e(-492369756);
        Object objF4 = composerImplO.f();
        if (objF4 == composer$Companion$Empty$1) {
            Object parent = androidComposeView.getParent();
            parent.getClass();
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            LinkedHashMap linkedHashMap = null;
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            String strJ = l.j("SaveableStateRegistry:", strValueOf);
            SavedStateRegistry savedStateRegistryP = savedStateRegistryOwner.p();
            Bundle bundleA = savedStateRegistryP.a(strJ);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str : bundleA.keySet()) {
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str);
                    parcelableArrayList.getClass();
                    linkedHashMap.put(str, parcelableArrayList);
                }
            }
            SaveableStateRegistry saveableStateRegistryA = SaveableStateRegistryKt.a(linkedHashMap, DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1.g);
            try {
                z2 = true;
                savedStateRegistryP.c(strJ, new i4(1, saveableStateRegistryA));
            } catch (IllegalArgumentException unused) {
                z2 = false;
            }
            DisposableSaveableStateRegistry disposableSaveableStateRegistry = new DisposableSaveableStateRegistry(saveableStateRegistryA, new DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1(z2, savedStateRegistryP, strJ));
            composerImplO.C(disposableSaveableStateRegistry);
            objF4 = disposableSaveableStateRegistry;
            z = false;
        } else {
            z = false;
        }
        composerImplO.T(z);
        final DisposableSaveableStateRegistry disposableSaveableStateRegistry2 = (DisposableSaveableStateRegistry) objF4;
        EffectsKt.b(Unit.a, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                final DisposableSaveableStateRegistry disposableSaveableStateRegistry3 = disposableSaveableStateRegistry2;
                return new DisposableEffectResult() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() {
                        ((DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1) disposableSaveableStateRegistry3.a).invoke();
                    }
                };
            }
        }, composerImplO);
        Configuration configuration = (Configuration) mutableState.getF();
        composerImplO.e(-485908294);
        composerImplO.e(-492369756);
        Object objF5 = composerImplO.f();
        if (objF5 == composer$Companion$Empty$1) {
            objF5 = new ImageVectorCache();
            composerImplO.C(objF5);
        }
        composerImplO.T(false);
        final ImageVectorCache imageVectorCache = (ImageVectorCache) objF5;
        composerImplO.e(-492369756);
        Object objF6 = composerImplO.f();
        Object obj = objF6;
        if (objF6 == composer$Companion$Empty$1) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            composerImplO.C(configuration2);
            obj = configuration2;
        }
        composerImplO.T(false);
        final Configuration configuration3 = (Configuration) obj;
        composerImplO.e(-492369756);
        Object objF7 = composerImplO.f();
        if (objF7 == composer$Companion$Empty$1) {
            objF7 = new ComponentCallbacks2() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration4) {
                    Configuration configuration5 = configuration3;
                    int iUpdateFrom = configuration5.updateFrom(configuration4);
                    Iterator it = imageVectorCache.a.entrySet().iterator();
                    while (it.hasNext()) {
                        ImageVectorCache.ImageVectorEntry imageVectorEntry = (ImageVectorCache.ImageVectorEntry) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                        if (imageVectorEntry == null || Configuration.needNewResources(iUpdateFrom, imageVectorEntry.b)) {
                            it.remove();
                        }
                    }
                    configuration5.setTo(configuration4);
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    imageVectorCache.a.clear();
                }

                @Override // android.content.ComponentCallbacks2
                public final void onTrimMemory(int i2) {
                    imageVectorCache.a.clear();
                }
            };
            composerImplO.C(objF7);
        }
        composerImplO.T(false);
        final AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 = (AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) objF7;
        EffectsKt.b(imageVectorCache, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                final Context context2 = context;
                Context applicationContext = context2.getApplicationContext();
                final AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$2 = androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1;
                applicationContext.registerComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$2);
                return new DisposableEffectResult() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() {
                        context2.getApplicationContext().unregisterComponentCallbacks(androidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$2);
                    }
                };
            }
        }, composerImplO);
        composerImplO.T(false);
        CompositionLocalKt.b(new ProvidedValue[]{a.b((Configuration) mutableState.getF()), b.b(context), d.b(viewTreeOwners.a), e.b(savedStateRegistryOwner), SaveableStateRegistryKt.a.b(disposableSaveableStateRegistry2), f.b(androidComposeView.getView()), c.b(imageVectorCache)}, ComposableLambdaKt.b(composerImplO, 1471621628, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                Composer composer2 = (Composer) obj2;
                if ((((Number) obj3).intValue() & 11) == 2 && composer2.r()) {
                    composer2.v();
                } else {
                    CompositionLocalsKt.a(androidComposeView, androidUriHandler, function2, composer2, 72);
                }
                return Unit.a;
            }
        }), composerImplO, 56);
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(function2, i) { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4
                public final /* synthetic */ Function2 h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(9);
                    AndroidCompositionLocals_androidKt.a(this.g, this.h, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
