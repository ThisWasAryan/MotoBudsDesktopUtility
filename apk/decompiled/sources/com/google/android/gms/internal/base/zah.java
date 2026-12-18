package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zah extends Drawable.ConstantState {
    public int a;
    public int b;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        zai zaiVar = new zai();
        zaiVar.f = 0;
        zaiVar.h = 255;
        zaiVar.i = 0;
        zaiVar.j = true;
        zah zahVar = new zah();
        zahVar.a = this.a;
        zahVar.b = this.b;
        zaiVar.k = zahVar;
        return zaiVar;
    }
}
