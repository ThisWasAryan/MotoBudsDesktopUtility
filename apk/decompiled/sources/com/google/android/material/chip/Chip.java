package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.WrappedDrawable;
import androidx.core.text.BidiFormatter;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import defpackage.c4;
import defpackage.y5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.Delegate, Shapeable, MaterialCheckable<Chip> {
    public static final Rect C = new Rect();
    public static final int[] D = {R.attr.state_selected};
    public static final int[] E = {R.attr.state_checkable};
    public final RectF A;
    public final TextAppearanceFontCallback B;
    public ChipDrawable j;
    public InsetDrawable k;
    public RippleDrawable l;
    public View.OnClickListener m;
    public CompoundButton.OnCheckedChangeListener n;
    public MaterialCheckable.OnCheckedChangeListener o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public CharSequence w;
    public final ChipTouchHelper x;
    public boolean y;
    public final Rect z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class ChipTouchHelper extends ExploreByTouchHelper {
        public ChipTouchHelper(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void n(ArrayList arrayList) {
            ChipDrawable chipDrawable;
            arrayList.add(0);
            Rect rect = Chip.C;
            Chip chip = Chip.this;
            if (!chip.d() || (chipDrawable = chip.j) == null || !chipDrawable.Q || chip.m == null) {
                return;
            }
            arrayList.add(1);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean q(int i, int i2) {
            boolean z = false;
            if (i2 == 16) {
                Chip chip = Chip.this;
                if (i == 0) {
                    return chip.performClick();
                }
                if (i == 1) {
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.m;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    if (chip.y) {
                        chip.x.w(1, 1);
                    }
                }
            }
            return z;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void r(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Chip chip = Chip.this;
            ChipDrawable chipDrawable = chip.j;
            accessibilityNodeInfoCompat.a.setCheckable(chipDrawable != null && chipDrawable.W);
            accessibilityNodeInfoCompat.j(chip.isClickable());
            accessibilityNodeInfoCompat.i(chip.getAccessibilityClassName());
            accessibilityNodeInfoCompat.p(chip.getText());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void t(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.a;
            if (i != 1) {
                accessibilityNodeInfoCompat.m("");
                accessibilityNodeInfo.setBoundsInParent(Chip.C);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.m(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                accessibilityNodeInfoCompat.m(chip.getContext().getString(com.motorola.motobuds.R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.g);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void u(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.s = z;
                chip.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(MaterialThemeOverlay.a(context, attributeSet, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i);
        this.z = new Rect();
        this.A = new RectF();
        this.B = new TextAppearanceFontCallback() { // from class: com.google.android.material.chip.Chip.1
            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            public final void b(Typeface typeface, boolean z) {
                Chip chip = Chip.this;
                ChipDrawable chipDrawable = chip.j;
                chip.setText(chipDrawable.I0 ? chipDrawable.K : chip.getText());
                chip.requestLayout();
                chip.invalidate();
            }

            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            public final void a(int i2) {
            }
        };
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                y5.s("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                y5.s("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                y5.s("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                y5.s("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                y5.s("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        ChipDrawable chipDrawable = new ChipDrawable(context2, attributeSet, i);
        int i2 = 0;
        Context context3 = chipDrawable.k0;
        int[] iArr = com.google.android.material.R.styleable.h;
        TypedArray typedArrayD = ThemeEnforcement.d(context3, attributeSet, iArr, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        chipDrawable.K0 = typedArrayD.hasValue(37);
        Context context4 = chipDrawable.k0;
        ColorStateList colorStateListA = MaterialResources.a(context4, typedArrayD, 24);
        if (chipDrawable.D != colorStateListA) {
            chipDrawable.D = colorStateListA;
            chipDrawable.onStateChange(chipDrawable.getState());
        }
        ColorStateList colorStateListA2 = MaterialResources.a(context4, typedArrayD, 11);
        if (chipDrawable.E != colorStateListA2) {
            chipDrawable.E = colorStateListA2;
            chipDrawable.onStateChange(chipDrawable.getState());
        }
        float dimension = typedArrayD.getDimension(19, 0.0f);
        if (chipDrawable.F != dimension) {
            chipDrawable.F = dimension;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        if (typedArrayD.hasValue(12)) {
            chipDrawable.H(typedArrayD.getDimension(12, 0.0f));
        }
        chipDrawable.M(MaterialResources.a(context4, typedArrayD, 22));
        chipDrawable.N(typedArrayD.getDimension(23, 0.0f));
        chipDrawable.W(MaterialResources.a(context4, typedArrayD, 36));
        String text = typedArrayD.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(chipDrawable.K, text);
        TextDrawableHelper textDrawableHelper = chipDrawable.q0;
        if (!zEquals) {
            chipDrawable.K = text;
            textDrawableHelper.e = true;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        TextAppearance textAppearance = (!typedArrayD.hasValue(0) || (resourceId3 = typedArrayD.getResourceId(0, 0)) == 0) ? null : new TextAppearance(context4, resourceId3);
        textAppearance.k = typedArrayD.getDimension(1, textAppearance.k);
        textDrawableHelper.c(textAppearance, context4);
        int i3 = typedArrayD.getInt(3, 0);
        if (i3 == 1) {
            chipDrawable.H0 = TextUtils.TruncateAt.START;
        } else if (i3 == 2) {
            chipDrawable.H0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i3 == 3) {
            chipDrawable.H0 = TextUtils.TruncateAt.END;
        }
        chipDrawable.L(typedArrayD.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            chipDrawable.L(typedArrayD.getBoolean(15, false));
        }
        chipDrawable.I(MaterialResources.d(context4, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            chipDrawable.K(MaterialResources.a(context4, typedArrayD, 17));
        }
        chipDrawable.J(typedArrayD.getDimension(16, -1.0f));
        chipDrawable.T(typedArrayD.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            chipDrawable.T(typedArrayD.getBoolean(26, false));
        }
        chipDrawable.O(MaterialResources.d(context4, typedArrayD, 25));
        chipDrawable.S(MaterialResources.a(context4, typedArrayD, 30));
        chipDrawable.Q(typedArrayD.getDimension(28, 0.0f));
        chipDrawable.D(typedArrayD.getBoolean(6, false));
        chipDrawable.G(typedArrayD.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            chipDrawable.G(typedArrayD.getBoolean(8, false));
        }
        chipDrawable.E(MaterialResources.d(context4, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            chipDrawable.F(MaterialResources.a(context4, typedArrayD, 9));
        }
        chipDrawable.a0 = (!typedArrayD.hasValue(39) || (resourceId2 = typedArrayD.getResourceId(39, 0)) == 0) ? null : MotionSpec.a(context4, resourceId2);
        chipDrawable.b0 = (!typedArrayD.hasValue(33) || (resourceId = typedArrayD.getResourceId(33, 0)) == 0) ? null : MotionSpec.a(context4, resourceId);
        float dimension2 = typedArrayD.getDimension(21, 0.0f);
        if (chipDrawable.c0 != dimension2) {
            chipDrawable.c0 = dimension2;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        chipDrawable.V(typedArrayD.getDimension(35, 0.0f));
        chipDrawable.U(typedArrayD.getDimension(34, 0.0f));
        float dimension3 = typedArrayD.getDimension(41, 0.0f);
        if (chipDrawable.f0 != dimension3) {
            chipDrawable.f0 = dimension3;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        float dimension4 = typedArrayD.getDimension(40, 0.0f);
        if (chipDrawable.g0 != dimension4) {
            chipDrawable.g0 = dimension4;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        chipDrawable.R(typedArrayD.getDimension(29, 0.0f));
        chipDrawable.P(typedArrayD.getDimension(27, 0.0f));
        float dimension5 = typedArrayD.getDimension(13, 0.0f);
        if (chipDrawable.j0 != dimension5) {
            chipDrawable.j0 = dimension5;
            chipDrawable.invalidateSelf();
            chipDrawable.B();
        }
        chipDrawable.J0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        ThemeEnforcement.a(context2, attributeSet, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action);
        ThemeEnforcement.b(context2, attributeSet, iArr, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action);
        this.t = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.v = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(ViewUtils.b(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(chipDrawable);
        chipDrawable.l(ViewCompat.i(this));
        ThemeEnforcement.a(context2, attributeSet, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action);
        ThemeEnforcement.b(context2, attributeSet, iArr, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i, com.motorola.motobuds.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.x = new ChipTouchHelper(this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.chip.Chip.2
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    ChipDrawable chipDrawable2 = Chip.this.j;
                    if (chipDrawable2 != null) {
                        chipDrawable2.getOutline(outline);
                    } else {
                        outline.setAlpha(0.0f);
                    }
                }
            });
        }
        setChecked(this.p);
        setText(chipDrawable.K);
        setEllipsize(chipDrawable.H0);
        h();
        if (!this.j.I0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.t) {
            setMinHeight(this.v);
        }
        this.u = getLayoutDirection();
        super.setOnCheckedChangeListener(new c4(i2, this));
    }

    @NonNull
    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.A;
        rectF.setEmpty();
        if (d() && this.m != null) {
            ChipDrawable chipDrawable = this.j;
            Rect bounds = chipDrawable.getBounds();
            rectF.setEmpty();
            if (chipDrawable.Z()) {
                float f = chipDrawable.j0 + chipDrawable.i0 + chipDrawable.U + chipDrawable.h0 + chipDrawable.g0;
                if (DrawableCompat.d(chipDrawable) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.z;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    @Nullable
    private TextAppearance getTextAppearance() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.q0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.r != z) {
            this.r = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.q != z) {
            this.q = z;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.ChipDrawable.Delegate
    public final void a() {
        c(this.v);
        requestLayout();
        invalidateOutline();
    }

    public final void c(int i) {
        this.v = i;
        if (!this.t) {
            InsetDrawable insetDrawable = this.k;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.j.F));
        int iMax2 = Math.max(0, i - this.j.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.k;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.k = new InsetDrawable((Drawable) this.j, i2, i3, i2, i3);
        f();
    }

    public final boolean d() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null) {
            return false;
        }
        Object objB = chipDrawable.R;
        if (objB == null) {
            objB = null;
        } else if (objB instanceof WrappedDrawable) {
            objB = ((WrappedDrawable) objB).b();
        }
        return objB != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.y) {
            return super.dispatchHoverEvent(motionEvent);
        }
        ChipTouchHelper chipTouchHelper = this.x;
        AccessibilityManager accessibilityManager = chipTouchHelper.m;
        int i2 = 0;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Chip chip = Chip.this;
                if (chip.d() && chip.getCloseIconTouchBounds().contains(x, y)) {
                    i2 = 1;
                }
                int i3 = chipTouchHelper.r;
                if (i3 != i2) {
                    chipTouchHelper.r = i2;
                    chipTouchHelper.w(i2, 128);
                    chipTouchHelper.w(i3, 256);
                }
            } else if (action == 10 && (i = chipTouchHelper.r) != Integer.MIN_VALUE) {
                if (i != Integer.MIN_VALUE) {
                    chipTouchHelper.r = Integer.MIN_VALUE;
                    chipTouchHelper.w(Integer.MIN_VALUE, 128);
                    chipTouchHelper.w(i, 256);
                }
            } else if (super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        } else if (super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (!this.y) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ChipTouchHelper chipTouchHelper = this.x;
        chipTouchHelper.getClass();
        boolean zO = false;
        int i2 = 0;
        zO = false;
        zO = false;
        zO = false;
        zO = false;
        zO = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                        case 20:
                        case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                        case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i2 < repeatCount && chipTouchHelper.o(i3, null)) {
                                    i2++;
                                    z = true;
                                }
                                zO = z;
                            }
                            break;
                        case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = chipTouchHelper.q;
                                if (i != Integer.MIN_VALUE) {
                                    chipTouchHelper.q(i, 16);
                                }
                                zO = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = chipTouchHelper.q;
                    if (i != Integer.MIN_VALUE) {
                        chipTouchHelper.q(i, 16);
                    }
                    zO = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zO = chipTouchHelper.o(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zO = chipTouchHelper.o(1, null);
            }
        }
        if (!zO || chipTouchHelper.q == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        ChipDrawable chipDrawable = this.j;
        boolean zC = false;
        if (chipDrawable != null && ChipDrawable.A(chipDrawable.R)) {
            ChipDrawable chipDrawable2 = this.j;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.s) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.r) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.q) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.s) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.r) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.q) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(chipDrawable2.E0, iArr)) {
                chipDrawable2.E0 = iArr;
                if (chipDrawable2.Z()) {
                    zC = chipDrawable2.C(chipDrawable2.getState(), iArr);
                }
            }
        }
        if (zC) {
            invalidate();
        }
    }

    public final void e() {
        ChipDrawable chipDrawable;
        if (!d() || (chipDrawable = this.j) == null || !chipDrawable.Q || this.m == null) {
            ViewCompat.x(this, null);
            this.y = false;
        } else {
            ViewCompat.x(this, this.x);
            this.y = true;
        }
    }

    public final void f() {
        this.l = new RippleDrawable(RippleUtils.c(this.j.J), getBackgroundDrawable(), null);
        this.j.getClass();
        RippleDrawable rippleDrawable = this.l;
        WeakHashMap weakHashMap = ViewCompat.a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        ChipDrawable chipDrawable;
        if (TextUtils.isEmpty(getText()) || (chipDrawable = this.j) == null) {
            return;
        }
        int iX = (int) (chipDrawable.x() + chipDrawable.j0 + chipDrawable.g0);
        ChipDrawable chipDrawable2 = this.j;
        int iW = (int) (chipDrawable2.w() + chipDrawable2.c0 + chipDrawable2.f0);
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            iW += rect.left;
            iX += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = ViewCompat.a;
        setPaddingRelative(iW, paddingTop, iX, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.w)) {
            return this.w;
        }
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || !chipDrawable.W) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        if (getParent() instanceof ChipGroup) {
            throw null;
        }
        return "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.k;
        return insetDrawable == null ? this.j : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.Y;
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.Z;
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.E;
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return Math.max(0.0f, chipDrawable.y());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.j;
    }

    public float getChipEndPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.j0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public Drawable getChipIcon() {
        Drawable drawable;
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || (drawable = chipDrawable.M) == 0) {
            return null;
        }
        return drawable instanceof WrappedDrawable ? ((WrappedDrawable) drawable).b() : drawable;
    }

    public float getChipIconSize() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.O;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.N;
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.F;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.c0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.H;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.I;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public Drawable getCloseIcon() {
        Drawable drawable;
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || (drawable = chipDrawable.R) == 0) {
            return null;
        }
        return drawable instanceof WrappedDrawable ? ((WrappedDrawable) drawable).b() : drawable;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.V;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.i0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.U;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.h0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.T;
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.H0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.y) {
            ChipTouchHelper chipTouchHelper = this.x;
            if (chipTouchHelper.q == 1 || chipTouchHelper.p == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.b0;
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.e0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.d0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.J;
        }
        return null;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.j.f.a;
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.a0;
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.g0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            return chipDrawable.f0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            paint.drawableState = chipDrawable.getState();
        }
        TextAppearance textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.B);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.c(this, this.j);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null && chipDrawable.W) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.y) {
            ChipTouchHelper chipTouchHelper = this.x;
            int i2 = chipTouchHelper.q;
            if (i2 != Integer.MIN_VALUE) {
                chipTouchHelper.l(i2);
            }
            if (z) {
                chipTouchHelper.o(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        ChipDrawable chipDrawable = this.j;
        int i2 = 0;
        accessibilityNodeInfo.setCheckable(chipDrawable != null && chipDrawable.W);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
            if (!chipGroup.h) {
                i = -1;
                break;
            }
            i = 0;
            while (true) {
                if (i2 >= chipGroup.getChildCount()) {
                    i = -1;
                    break;
                }
                View childAt = chipGroup.getChildAt(i2);
                if ((childAt instanceof Chip) && chipGroup.getChildAt(i2).getVisibility() == 0) {
                    if (((Chip) childAt) == this) {
                        break;
                    } else {
                        i++;
                    }
                }
                i2++;
            }
            Object tag = getTag(com.motorola.motobuds.R.id.row_index_key);
            accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(isChecked(), tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.u != i) {
            this.u = i;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.q) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.q) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.m;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.y) {
                        this.x.w(1, 1);
                    }
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.w = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.D(z);
        }
    }

    public void setCheckableResource(@BoolRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.D(chipDrawable.k0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null) {
            this.p = z;
        } else if (chipDrawable.W) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.E(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.E(AppCompatResources.a(chipDrawable.k0, i));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.F(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.F(ContextCompat.d(chipDrawable.k0, i));
        }
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.G(chipDrawable.k0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.E == colorStateList) {
            return;
        }
        chipDrawable.E = colorStateList;
        chipDrawable.onStateChange(chipDrawable.getState());
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        ColorStateList colorStateListD;
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.E == (colorStateListD = ContextCompat.d(chipDrawable.k0, i))) {
            return;
        }
        chipDrawable.E = colorStateListD;
        chipDrawable.onStateChange(chipDrawable.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.H(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.H(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(@NonNull ChipDrawable chipDrawable) {
        ChipDrawable chipDrawable2 = this.j;
        if (chipDrawable2 != chipDrawable) {
            if (chipDrawable2 != null) {
                chipDrawable2.G0 = new WeakReference(null);
            }
            this.j = chipDrawable;
            chipDrawable.I0 = false;
            chipDrawable.G0 = new WeakReference(this);
            c(this.v);
        }
    }

    public void setChipEndPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.j0 == f) {
            return;
        }
        chipDrawable.j0 = f;
        chipDrawable.invalidateSelf();
        chipDrawable.B();
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float dimension = chipDrawable.k0.getResources().getDimension(i);
            if (chipDrawable.j0 != dimension) {
                chipDrawable.j0 = dimension;
                chipDrawable.invalidateSelf();
                chipDrawable.B();
            }
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.I(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.I(AppCompatResources.a(chipDrawable.k0, i));
        }
    }

    public void setChipIconSize(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.J(f);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.J(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.K(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.K(ContextCompat.d(chipDrawable.k0, i));
        }
    }

    public void setChipIconVisible(@BoolRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.L(chipDrawable.k0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.F == f) {
            return;
        }
        chipDrawable.F = f;
        chipDrawable.invalidateSelf();
        chipDrawable.B();
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float dimension = chipDrawable.k0.getResources().getDimension(i);
            if (chipDrawable.F != dimension) {
                chipDrawable.F = dimension;
                chipDrawable.invalidateSelf();
                chipDrawable.B();
            }
        }
    }

    public void setChipStartPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.c0 == f) {
            return;
        }
        chipDrawable.c0 = f;
        chipDrawable.invalidateSelf();
        chipDrawable.B();
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float dimension = chipDrawable.k0.getResources().getDimension(i);
            if (chipDrawable.c0 != dimension) {
                chipDrawable.c0 = dimension;
                chipDrawable.invalidateSelf();
                chipDrawable.B();
            }
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.M(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.M(ContextCompat.d(chipDrawable.k0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.N(f);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.N(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.O(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.V == charSequence) {
            return;
        }
        BidiFormatter bidiFormatterC = BidiFormatter.c();
        bidiFormatterC.getClass();
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.a;
        chipDrawable.V = bidiFormatterC.d(charSequence);
        chipDrawable.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.P(f);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.P(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(@DrawableRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.O(AppCompatResources.a(chipDrawable.k0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.Q(f);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.Q(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.R(f);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.R(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.S(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.S(ContextCompat.d(chipDrawable.k0, i));
        }
    }

    public void setCloseIconVisible(@BoolRes int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            y5.s("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            y5.s("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            y5.s("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            y5.s("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            y5.s("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            y5.s("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            y5.s("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            y5.s("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f) {
        super.setElevation(f);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.l(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.j == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            y5.s("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.H0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.t = z;
        c(this.v);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.b0 = motionSpec;
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.b0 = MotionSpec.a(chipDrawable.k0, i);
        }
    }

    public void setIconEndPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.U(f);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.U(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.V(f);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.V(chipDrawable.k0.getResources().getDimension(i));
        }
    }

    @RestrictTo
    public void setInternalOnCheckedChangeListener(@Nullable MaterialCheckable.OnCheckedChangeListener<Chip> onCheckedChangeListener) {
        this.o = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.j == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            y5.s("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            y5.s("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i) {
        super.setMaxWidth(i);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.J0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            y5.s("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.n = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.m = onClickListener;
        e();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.W(colorStateList);
        }
        this.j.getClass();
        f();
    }

    public void setRippleColorResource(@ColorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.W(ContextCompat.d(chipDrawable.k0, i));
            this.j.getClass();
            f();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.j.setShapeAppearanceModel(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.a0 = motionSpec;
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.a0 = MotionSpec.a(chipDrawable.k0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
        } else {
            y5.s("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(chipDrawable.I0 ? null : charSequence, bufferType);
        ChipDrawable chipDrawable2 = this.j;
        if (chipDrawable2 == null || TextUtils.equals(chipDrawable2.K, charSequence)) {
            return;
        }
        chipDrawable2.K = charSequence;
        chipDrawable2.q0.e = true;
        chipDrawable2.invalidateSelf();
        chipDrawable2.B();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            Context context2 = chipDrawable.k0;
            chipDrawable.q0.c(new TextAppearance(context2, i), context2);
        }
        h();
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.g0 == f) {
            return;
        }
        chipDrawable.g0 = f;
        chipDrawable.invalidateSelf();
        chipDrawable.B();
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float dimension = chipDrawable.k0.getResources().getDimension(i);
            if (chipDrawable.g0 != dimension) {
                chipDrawable.g0 = dimension;
                chipDrawable.invalidateSelf();
                chipDrawable.B();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            TextDrawableHelper textDrawableHelper = chipDrawable.q0;
            TextAppearance textAppearance = textDrawableHelper.g;
            if (textAppearance != null) {
                textAppearance.k = fApplyDimension;
                textDrawableHelper.a.setTextSize(fApplyDimension);
                chipDrawable.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable == null || chipDrawable.f0 == f) {
            return;
        }
        chipDrawable.f0 = f;
        chipDrawable.invalidateSelf();
        chipDrawable.B();
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            float dimension = chipDrawable.k0.getResources().getDimension(i);
            if (chipDrawable.f0 != dimension) {
                chipDrawable.f0 = dimension;
                chipDrawable.invalidateSelf();
                chipDrawable.B();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.T(z);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.G(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.L(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            y5.s("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            y5.s("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            y5.s("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            y5.s("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(@Nullable TextAppearance textAppearance) {
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            chipDrawable.q0.c(textAppearance, chipDrawable.k0);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ChipDrawable chipDrawable = this.j;
        if (chipDrawable != null) {
            Context context = chipDrawable.k0;
            chipDrawable.q0.c(new TextAppearance(context, i), context);
        }
        h();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.motorola.motobuds.R.attr.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
