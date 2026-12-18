package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0004²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0003\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldColors;", "", "", "focused", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldColors {
    public final State a(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        composer.e(-1921164569);
        MutableState mutableStateA = FocusInteractionKt.a(interactionSource, composer, (i >> 6) & 14);
        if (z && !z2) {
            ((Boolean) mutableStateA.getF()).booleanValue();
        }
        State stateA = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(150, 0, null, 6), composer, 48);
        composer.G();
        return stateA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TextFieldColors)) {
            return false;
        }
        return Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Intrinsics.a(null, null) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L) && Color.c(0L, 0L);
    }

    public final int hashCode() {
        int i = Color.h;
        l.b(l.b(l.b(l.b(l.b(l.b(l.b(l.b(l.b(Long.hashCode(0L) * 31, 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, 0L);
        throw null;
    }
}
