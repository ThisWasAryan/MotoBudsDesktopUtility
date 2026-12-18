package androidx.compose.ui.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CompositionLocalsKt {
    public static final StaticProvidableCompositionLocal a = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalAccessibilityManager$1.g);
    public static final StaticProvidableCompositionLocal b = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalAutofill$1.g);
    public static final StaticProvidableCompositionLocal c = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalAutofillTree$1.g);
    public static final StaticProvidableCompositionLocal d = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalClipboardManager$1.g);
    public static final StaticProvidableCompositionLocal e = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalDensity$1.g);
    public static final StaticProvidableCompositionLocal f = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalFocusManager$1.g);
    public static final StaticProvidableCompositionLocal g = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalFontLoader$1.g);
    public static final StaticProvidableCompositionLocal h = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalFontFamilyResolver$1.g);
    public static final StaticProvidableCompositionLocal i = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalHapticFeedback$1.g);
    public static final StaticProvidableCompositionLocal j = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalInputModeManager$1.g);
    public static final StaticProvidableCompositionLocal k = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalLayoutDirection$1.g);
    public static final StaticProvidableCompositionLocal l = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalTextInputService$1.g);
    public static final StaticProvidableCompositionLocal m = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalSoftwareKeyboardController$1.g);
    public static final StaticProvidableCompositionLocal n = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalTextToolbar$1.g);
    public static final StaticProvidableCompositionLocal o = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalUriHandler$1.g);
    public static final StaticProvidableCompositionLocal p = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalViewConfiguration$1.g);
    public static final StaticProvidableCompositionLocal q = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalWindowInfo$1.g);
    public static final StaticProvidableCompositionLocal r = new StaticProvidableCompositionLocal(CompositionLocalsKt$LocalPointerIconService$1.g);

    public static final void a(final Owner owner, final UriHandler uriHandler, final Function2 function2, Composer composer, final int i2) {
        ComposerImpl composerImplO = composer.o(874662829);
        int i3 = (composerImplO.k(function2) ? 256 : 128) | i2;
        if ((i3 & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else {
            ProvidedValue providedValueB = a.b(owner.getAccessibilityManager());
            ProvidedValue providedValueB2 = b.b(owner.getAutofill());
            ProvidedValue providedValueB3 = c.b(owner.getAutofillTree());
            ProvidedValue providedValueB4 = d.b(owner.getClipboardManager());
            ProvidedValue providedValueB5 = e.b(owner.getDensity());
            ProvidedValue providedValueB6 = f.b(owner.getFocusOwner());
            Font.ResourceLoader fontLoader = owner.getFontLoader();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = g;
            staticProvidableCompositionLocal.getClass();
            ProvidedValue providedValue = new ProvidedValue(staticProvidableCompositionLocal, fontLoader, false);
            FontFamily.Resolver fontFamilyResolver = owner.getFontFamilyResolver();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = h;
            staticProvidableCompositionLocal2.getClass();
            CompositionLocalKt.b(new ProvidedValue[]{providedValueB, providedValueB2, providedValueB3, providedValueB4, providedValueB5, providedValueB6, providedValue, new ProvidedValue(staticProvidableCompositionLocal2, fontFamilyResolver, false), i.b(owner.getHapticFeedBack()), j.b(owner.getInputModeManager()), k.b(owner.getLayoutDirection()), l.b(owner.getTextInputService()), m.b(owner.getSoftwareKeyboardController()), n.b(owner.getTextToolbar()), o.b(uriHandler), p.b(owner.getViewConfiguration()), q.b(owner.getWindowInfo()), r.b(owner.getPointerIconService())}, function2, composerImplO, ((i3 >> 3) & 112) | 8);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(uriHandler, function2, i2) { // from class: androidx.compose.ui.platform.CompositionLocalsKt$ProvideCommonCompositionLocals$1
                public final /* synthetic */ UriHandler h;
                public final /* synthetic */ Function2 i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(73);
                    CompositionLocalsKt.a(this.g, this.h, this.i, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
