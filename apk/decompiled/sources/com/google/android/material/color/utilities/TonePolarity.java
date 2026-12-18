package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class TonePolarity {
    public static final /* synthetic */ TonePolarity[] f = {new TonePolarity("DARKER", 0), new TonePolarity("LIGHTER", 1), new TonePolarity("NEARER", 2), new TonePolarity("FARTHER", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    TonePolarity EF5;

    public static TonePolarity valueOf(String str) {
        return (TonePolarity) Enum.valueOf(TonePolarity.class, str);
    }

    public static TonePolarity[] values() {
        return (TonePolarity[]) f.clone();
    }
}
