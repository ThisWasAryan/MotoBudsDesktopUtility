package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import com.google.errorprone.annotations.CheckReturnValue;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
@RestrictTo
public class Scheme {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Scheme) && this == obj;
    }

    public final int hashCode() {
        return super.hashCode() * 11316127;
    }

    public final String toString() {
        return "Scheme{primary=0, onPrimary=0, primaryContainer=0, onPrimaryContainer=0, secondary=0, onSecondary=0, secondaryContainer=0, onSecondaryContainer=0, tertiary=0, onTertiary=0, tertiaryContainer=0, onTertiaryContainer=0, error=0, onError=0, errorContainer=0, onErrorContainer=0, background=0, onBackground=0, surface=0, onSurface=0, surfaceVariant=0, onSurfaceVariant=0, outline=0, outlineVariant=0, shadow=0, scrim=0, inverseSurface=0, inverseOnSurface=0, inversePrimary=0}";
    }
}
