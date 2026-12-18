package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.LifecycleOwner;
import androidx.os.SavedStateRegistryOwner;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidView_androidKt {
    public static final Function1 a = null;

    public static final void a(Function1 function1, Modifier modifier, Function1 function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function1 function3;
        final Modifier modifier2;
        final Function1 function4;
        ComposerImpl composerImplO = composer.o(-1783766393);
        if ((i & 14) == 0) {
            i3 = (composerImplO.k(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerImplO.k(function2) ? 256 : 128;
        }
        if ((i3 & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
            function4 = function2;
            modifier2 = modifier;
            function3 = function1;
        } else {
            AndroidView_androidKt$NoOpUpdate$1 androidView_androidKt$NoOpUpdate$1 = AndroidView_androidKt$NoOpUpdate$1.g;
            Function1 function5 = i4 != 0 ? androidView_androidKt$NoOpUpdate$1 : function2;
            b(function1, modifier, null, androidView_androidKt$NoOpUpdate$1, function5, composerImplO, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344), 4);
            function3 = function1;
            modifier2 = modifier;
            function4 = function5;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AndroidView_androidKt.a(function3, modifier2, function4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:68:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:0x014e  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void b(final Function1 function1, final Modifier modifier, Function1 function2, Function1 function3, final Function1 function4, Composer composer, final int i, final int i2) {
        int i3;
        Function1 function5;
        int i4;
        Function1 function6;
        int i5;
        Function1 function7;
        Function1 function8;
        int i6;
        Modifier modifierC;
        Density density;
        LayoutDirection layoutDirection;
        PersistentCompositionLocalMap persistentCompositionLocalMapO;
        LifecycleOwner lifecycleOwner;
        SavedStateRegistryOwner savedStateRegistryOwner;
        final Function0 function0D;
        final Function1 function9;
        final Function1 function10;
        final Function0 function0D2;
        RecomposeScopeImpl recomposeScopeImplV;
        int i7;
        ComposerImpl composerImplO = composer.o(-180024211);
        if ((i & 14) == 0) {
            i3 = (composerImplO.k(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 896) == 0) {
                function5 = function2;
                i3 |= composerImplO.k(function5) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    function6 = function3;
                    if (composerImplO.k(function6)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((57344 & i) == 0) {
                    if (composerImplO.k(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 46811) == 9362 || !composerImplO.r()) {
                    if (i8 != 0) {
                        function7 = null;
                    } else {
                        function7 = function5;
                    }
                    if (i4 != 0) {
                        function8 = AndroidView_androidKt$NoOpUpdate$1.g;
                    } else {
                        function8 = function6;
                    }
                    i6 = composerImplO.P;
                    modifierC = ComposedModifierKt.c(composerImplO, modifier);
                    density = (Density) composerImplO.w(CompositionLocalsKt.e);
                    layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                    persistentCompositionLocalMapO = composerImplO.O();
                    lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
                    if (function7 != null) {
                        composerImplO.e(-88753355);
                        function0D2 = d(function1, composerImplO);
                        composerImplO.e(1405779621);
                        composerImplO.q();
                        if (composerImplO.O) {
                            composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                                }
                            });
                        } else {
                            composerImplO.A();
                        }
                        e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                        Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                        Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                        Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                        composerImplO.T(true);
                        composerImplO.T(false);
                        composerImplO.T(false);
                    } else {
                        composerImplO.e(-88752490);
                        function0D = d(function1, composerImplO);
                        composerImplO.e(1886828752);
                        composerImplO.p0();
                        if (composerImplO.O) {
                            composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                                }
                            });
                        } else {
                            composerImplO.A();
                        }
                        e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                        Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                        Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                        composerImplO.T(true);
                        composerImplO.T(false);
                        composerImplO.T(false);
                    }
                    function9 = function8;
                    function10 = function7;
                } else {
                    composerImplO.v();
                    function10 = function5;
                    function9 = function6;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            AndroidView_androidKt.b(function1, modifier, function10, function9, function4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            function6 = function3;
            if ((57344 & i) == 0) {
                if (composerImplO.k(function4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 46811) == 9362) {
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i4 != 0) {
                    function8 = AndroidView_androidKt$NoOpUpdate$1.g;
                } else {
                    function8 = function6;
                }
                i6 = composerImplO.P;
                modifierC = ComposedModifierKt.c(composerImplO, modifier);
                density = (Density) composerImplO.w(CompositionLocalsKt.e);
                layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                persistentCompositionLocalMapO = composerImplO.O();
                lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
                if (function7 != null) {
                    composerImplO.e(-88753355);
                    function0D2 = d(function1, composerImplO);
                    composerImplO.e(1405779621);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(-88752490);
                    function0D = d(function1, composerImplO);
                    composerImplO.e(1886828752);
                    composerImplO.p0();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                function9 = function8;
                function10 = function7;
            } else {
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i4 != 0) {
                    function8 = AndroidView_androidKt$NoOpUpdate$1.g;
                } else {
                    function8 = function6;
                }
                i6 = composerImplO.P;
                modifierC = ComposedModifierKt.c(composerImplO, modifier);
                density = (Density) composerImplO.w(CompositionLocalsKt.e);
                layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                persistentCompositionLocalMapO = composerImplO.O();
                lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
                if (function7 != null) {
                    composerImplO.e(-88753355);
                    function0D2 = d(function1, composerImplO);
                    composerImplO.e(1405779621);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(-88752490);
                    function0D = d(function1, composerImplO);
                    composerImplO.e(1886828752);
                    composerImplO.p0();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                function9 = function8;
                function10 = function7;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        AndroidView_androidKt.b(function1, modifier, function10, function9, function4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        function5 = function2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                function6 = function3;
                if (composerImplO.k(function6)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((57344 & i) == 0) {
                if (composerImplO.k(function4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 46811) == 9362) {
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i4 != 0) {
                    function8 = AndroidView_androidKt$NoOpUpdate$1.g;
                } else {
                    function8 = function6;
                }
                i6 = composerImplO.P;
                modifierC = ComposedModifierKt.c(composerImplO, modifier);
                density = (Density) composerImplO.w(CompositionLocalsKt.e);
                layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                persistentCompositionLocalMapO = composerImplO.O();
                lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
                if (function7 != null) {
                    composerImplO.e(-88753355);
                    function0D2 = d(function1, composerImplO);
                    composerImplO.e(1405779621);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(-88752490);
                    function0D = d(function1, composerImplO);
                    composerImplO.e(1886828752);
                    composerImplO.p0();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                function9 = function8;
                function10 = function7;
            } else {
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i4 != 0) {
                    function8 = AndroidView_androidKt$NoOpUpdate$1.g;
                } else {
                    function8 = function6;
                }
                i6 = composerImplO.P;
                modifierC = ComposedModifierKt.c(composerImplO, modifier);
                density = (Density) composerImplO.w(CompositionLocalsKt.e);
                layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                persistentCompositionLocalMapO = composerImplO.O();
                lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
                if (function7 != null) {
                    composerImplO.e(-88753355);
                    function0D2 = d(function1, composerImplO);
                    composerImplO.e(1405779621);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                } else {
                    composerImplO.e(-88752490);
                    function0D = d(function1, composerImplO);
                    composerImplO.e(1886828752);
                    composerImplO.p0();
                    if (composerImplO.O) {
                        composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                            }
                        });
                    } else {
                        composerImplO.A();
                    }
                    e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                    Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                    Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                    composerImplO.T(true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                function9 = function8;
                function10 = function7;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        AndroidView_androidKt.b(function1, modifier, function10, function9, function4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 3072;
        function6 = function3;
        if ((57344 & i) == 0) {
            if (composerImplO.k(function4)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if ((i3 & 46811) == 9362) {
            if (i8 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (i4 != 0) {
                function8 = AndroidView_androidKt$NoOpUpdate$1.g;
            } else {
                function8 = function6;
            }
            i6 = composerImplO.P;
            modifierC = ComposedModifierKt.c(composerImplO, modifier);
            density = (Density) composerImplO.w(CompositionLocalsKt.e);
            layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            persistentCompositionLocalMapO = composerImplO.O();
            lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
            savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
            if (function7 != null) {
                composerImplO.e(-88753355);
                function0D2 = d(function1, composerImplO);
                composerImplO.e(1405779621);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                composerImplO.e(-88752490);
                function0D = d(function1, composerImplO);
                composerImplO.e(1886828752);
                composerImplO.p0();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
            }
            function9 = function8;
            function10 = function7;
        } else {
            if (i8 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (i4 != 0) {
                function8 = AndroidView_androidKt$NoOpUpdate$1.g;
            } else {
                function8 = function6;
            }
            i6 = composerImplO.P;
            modifierC = ComposedModifierKt.c(composerImplO, modifier);
            density = (Density) composerImplO.w(CompositionLocalsKt.e);
            layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            persistentCompositionLocalMapO = composerImplO.O();
            lifecycleOwner = (LifecycleOwner) composerImplO.w(AndroidCompositionLocals_androidKt.d);
            savedStateRegistryOwner = (SavedStateRegistryOwner) composerImplO.w(AndroidCompositionLocals_androidKt.e);
            if (function7 != null) {
                composerImplO.e(-88753355);
                function0D2 = d(function1, composerImplO);
                composerImplO.e(1405779621);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D2).invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                Updater.a(composerImplO, function7, AndroidView_androidKt$AndroidView$2$1.g);
                Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$2$2.g);
                Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$2$3.g);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                composerImplO.e(-88752490);
                function0D = d(function1, composerImplO);
                composerImplO.e(1886828752);
                composerImplO.p0();
                if (composerImplO.O) {
                    composerImplO.t(new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ((AndroidView_androidKt$createAndroidViewNodeFactory$1) function0D).invoke();
                        }
                    });
                } else {
                    composerImplO.A();
                }
                e(composerImplO, modifierC, i6, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, persistentCompositionLocalMapO);
                Updater.a(composerImplO, function4, AndroidView_androidKt$AndroidView$3$1.g);
                Updater.a(composerImplO, function8, AndroidView_androidKt$AndroidView$3$2.g);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
            }
            function9 = function8;
            function10 = function7;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AndroidView_androidKt.b(function1, modifier, function10, function9, function4, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final ViewFactoryHolder c(LayoutNode layoutNode) {
        AndroidViewHolder androidViewHolder = layoutNode.q;
        if (androidViewHolder != null) {
            return (ViewFactoryHolder) androidViewHolder;
        }
        j.m("Required value was null.");
        return null;
    }

    public static final Function0 d(Function1 function1, Composer composer) {
        composer.e(2030558801);
        AndroidView_androidKt$createAndroidViewNodeFactory$1 androidView_androidKt$createAndroidViewNodeFactory$1 = new AndroidView_androidKt$createAndroidViewNodeFactory$1((Context) composer.w(AndroidCompositionLocals_androidKt.b), function1, ComposablesKt.c(composer), (SaveableStateRegistry) composer.w(SaveableStateRegistryKt.a), composer.getP(), (View) composer.w(AndroidCompositionLocals_androidKt.f));
        composer.G();
        return androidView_androidKt$createAndroidViewNodeFactory$1;
    }

    public static final void e(Composer composer, Modifier modifier, int i, Density density, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, LayoutDirection layoutDirection, CompositionLocalMap compositionLocalMap) {
        ComposeUiNode.b.getClass();
        Updater.a(composer, compositionLocalMap, ComposeUiNode.Companion.f);
        Updater.a(composer, modifier, AndroidView_androidKt$updateViewHolderParams$1.g);
        Updater.a(composer, density, AndroidView_androidKt$updateViewHolderParams$2.g);
        Updater.a(composer, lifecycleOwner, AndroidView_androidKt$updateViewHolderParams$3.g);
        Updater.a(composer, savedStateRegistryOwner, AndroidView_androidKt$updateViewHolderParams$4.g);
        Updater.a(composer, layoutDirection, AndroidView_androidKt$updateViewHolderParams$5.g);
        Function2 function2 = ComposeUiNode.Companion.j;
        if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(i))) {
            e3.t(i, composer, i, function2);
        }
    }
}
