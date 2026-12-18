package com.google.android.material.navigation;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {
    public int f;
    public ColorStateList g;
    public int h;
    public ColorStateList i;
    public int j;
    public int k;
    public Drawable l;
    public ColorStateList m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public ShapeAppearanceModel v;
    public ColorStateList w;
    public MenuBuilder x;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarMenuView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((NavigationBarItemView) view).getItemData();
            throw null;
        }
    }

    private NavigationBarItemView getNewItem() {
        throw null;
    }

    private void setBadgeIfNeeded(@NonNull NavigationBarItemView navigationBarItemView) {
        if (navigationBarItemView.getId() != -1) {
            throw null;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public final void b(MenuBuilder menuBuilder) {
        this.x = menuBuilder;
    }

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.q;
    }

    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return null;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.g;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.w;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.r;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.t;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.u;
    }

    @Nullable
    public ShapeAppearanceModel getItemActiveIndicatorShapeAppearance() {
        return this.v;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.s;
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.l;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.n;
    }

    @Dimension
    public int getItemIconSize() {
        return this.h;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.p;
    }

    @Px
    public int getItemPaddingTop() {
        return this.o;
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.m;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.k;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.j;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.i;
    }

    public int getLabelVisibilityMode() {
        return this.f;
    }

    @Nullable
    public MenuBuilder getMenu() {
        return this.x;
    }

    public int getSelectedItemId() {
        return 0;
    }

    public int getSelectedItemPosition() {
        return 0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        new AccessibilityNodeInfoCompat(accessibilityNodeInfo).k(AccessibilityNodeInfoCompat.CollectionInfoCompat.a(1, this.x.l().size(), 1));
    }

    public void setActiveIndicatorLabelPadding(@Px int i) {
        this.q = i;
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.g = colorStateList;
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.w = colorStateList;
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.r = z;
    }

    public void setItemActiveIndicatorHeight(@Px int i) {
        this.t = i;
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i) {
        this.u = i;
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable ShapeAppearanceModel shapeAppearanceModel) {
        this.v = shapeAppearanceModel;
    }

    public void setItemActiveIndicatorWidth(@Px int i) {
        this.s = i;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.l = drawable;
    }

    public void setItemBackgroundRes(int i) {
        this.n = i;
    }

    public void setItemIconSize(@Dimension int i) {
        this.h = i;
    }

    public void setItemPaddingBottom(@Px int i) {
        this.p = i;
    }

    public void setItemPaddingTop(@Px int i) {
        this.o = i;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.m = colorStateList;
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.k = i;
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.j = i;
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.i = colorStateList;
    }

    public void setLabelVisibilityMode(int i) {
        this.f = i;
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
    }
}
