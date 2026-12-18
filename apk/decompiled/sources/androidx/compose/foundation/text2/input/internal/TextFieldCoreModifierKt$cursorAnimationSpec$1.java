package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldCoreModifierKt$cursorAnimationSpec$1 extends Lambda implements Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit> {
    public static final TextFieldCoreModifierKt$cursorAnimationSpec$1 g = new TextFieldCoreModifierKt$cursorAnimationSpec$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
        keyframesSpecConfig.a = 1000;
        Float fValueOf = Float.valueOf(1.0f);
        keyframesSpecConfig.a(fValueOf, 0);
        keyframesSpecConfig.a(fValueOf, 499);
        Float fValueOf2 = Float.valueOf(0.0f);
        keyframesSpecConfig.a(fValueOf2, 500);
        keyframesSpecConfig.a(fValueOf2, 999);
        return Unit.a;
    }
}
