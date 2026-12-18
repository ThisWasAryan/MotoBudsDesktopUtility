package com.google.android.material.navigation;

import android.view.SubMenu;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class NavigationBarMenu extends MenuBuilder {
    @Override // androidx.appcompat.view.menu.MenuBuilder
    public final MenuItemImpl a(int i, int i2, int i3, CharSequence charSequence) {
        if (this.f.size() + 1 > 0) {
            throw null;
        }
        w();
        MenuItemImpl menuItemImplA = super.a(i, i2, i3, charSequence);
        menuItemImplA.f(true);
        v();
        return menuItemImplA;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw null;
    }
}
