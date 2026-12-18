package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ShaderBrush;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {
    public final ShaderBrush f;
    public final float g;
    public final ParcelableSnapshotMutableState h = SnapshotStateKt.e(new Size(Size.c), StructuralEqualityPolicy.a);
    public final State i = SnapshotStateKt.d(new Function0<Shader>() { // from class: androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ShaderBrushSpan shaderBrushSpan = this.g;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = shaderBrushSpan.h;
            if (((Size) parcelableSnapshotMutableState.getF()).a == Size.c || Size.e(((Size) parcelableSnapshotMutableState.getF()).a)) {
                return null;
            }
            return shaderBrushSpan.f.b(((Size) parcelableSnapshotMutableState.getF()).a);
        }
    });

    public ShaderBrushSpan(ShaderBrush shaderBrush, float f) {
        this.f = shaderBrush;
        this.g = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float f = this.g;
        if (!Float.isNaN(f)) {
            textPaint.setAlpha(MathKt.b(RangesKt.b(f, 0.0f, 1.0f) * 255.0f));
        }
        textPaint.setShader((Shader) this.i.getF());
    }
}
