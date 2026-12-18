package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.LayoutSwitchCardViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0019\u0010\u0013J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\"\u0010\u0013J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b#\u0010\u001fJ\r\u0010$\u001a\u00020\u001c¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b%\u0010\u0013J\u0015\u0010&\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b&\u0010\u001fJ\r\u0010'\u001a\u00020\u001c¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b(\u0010\u001fJ\r\u0010)\u001a\u00020\u0010¢\u0006\u0004\b)\u0010\u001bJ\u0015\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0017R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00104\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010!\"\u0004\b5\u0010\u001f¨\u00066"}, d2 = {"Lcom/motorola/motobuds/layouts/CustomSwitchCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "", "value", "setTitleText", "(Ljava/lang/String;)V", "setSubText", "color", "setSubTextColor", "(I)V", "setBudsToneAiTextColor", "setSummaryText", "getSummaryText", "()Ljava/lang/String;", "", "visible", "setSummaryTextVisibility", "(Z)V", "getSummaryTextVisibility", "()Z", "setWarningText", "setWarningTextVisibility", "getWarningTextVisibility", "setBudsToneAiText", "setBudsToneAiVisibility", "getBudsToneAiVisibility", "setInfoIconVisibility", "getSubText", "accentColor", "setSwitchTint", "Lcom/motorola/motobuds/databinding/LayoutSwitchCardViewBinding;", "m", "Lcom/motorola/motobuds/databinding/LayoutSwitchCardViewBinding;", "getBinding", "()Lcom/motorola/motobuds/databinding/LayoutSwitchCardViewBinding;", "setBinding", "(Lcom/motorola/motobuds/databinding/LayoutSwitchCardViewBinding;)V", "binding", "isChecked", "setChecked", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CustomSwitchCardView extends CardView {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public LayoutSwitchCardViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        e(attributeSet);
    }

    public final void e(AttributeSet attributeSet) {
        setCardElevation(2.0f);
        setRadius(getContext().getResources().getDimension(R.dimen.radius_24dp));
        getContext().getTheme().resolveAttribute(R.attr.colorSurfaceContainer, new TypedValue(), false);
        setCardBackgroundColor(getResources().getColor(R.color.dynamic_surface_container, getContext().getTheme()));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = LayoutSwitchCardViewBinding.F;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        LayoutSwitchCardViewBinding layoutSwitchCardViewBinding = (LayoutSwitchCardViewBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.layout_switch_card_view, this, true, null);
        layoutSwitchCardViewBinding.getClass();
        setBinding(layoutSwitchCardViewBinding);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.c);
        typedArrayObtainStyledAttributes.getClass();
        try {
            getBinding().D.setText(typedArrayObtainStyledAttributes.getString(5));
            getBinding().C.setText(typedArrayObtainStyledAttributes.getString(0));
            getBinding().B.setText(typedArrayObtainStyledAttributes.getString(1));
            getBinding().z.setChecked(typedArrayObtainStyledAttributes.getBoolean(3, false));
            getBinding().B.setVisibility(typedArrayObtainStyledAttributes.getInt(2, 8));
            getBinding().z.setVisibility(typedArrayObtainStyledAttributes.getInt(4, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NotNull
    public final LayoutSwitchCardViewBinding getBinding() {
        LayoutSwitchCardViewBinding layoutSwitchCardViewBinding = this.binding;
        if (layoutSwitchCardViewBinding != null) {
            return layoutSwitchCardViewBinding;
        }
        Intrinsics.f("binding");
        throw null;
    }

    public final boolean getBudsToneAiVisibility() {
        TextView textView = getBinding().A;
        textView.getClass();
        return textView.getVisibility() == 0;
    }

    @NotNull
    public final String getSubText() {
        String string;
        CharSequence text = getBinding().C.getText();
        return (text == null || (string = text.toString()) == null) ? "" : string;
    }

    @NotNull
    public final String getSummaryText() {
        return getBinding().B.getText().toString();
    }

    public final boolean getSummaryTextVisibility() {
        TextView textView = getBinding().B;
        textView.getClass();
        return textView.getVisibility() == 0;
    }

    public final boolean getWarningTextVisibility() {
        TextView textView = getBinding().E;
        textView.getClass();
        return textView.getVisibility() == 0;
    }

    public final void setBinding(@NotNull LayoutSwitchCardViewBinding layoutSwitchCardViewBinding) {
        layoutSwitchCardViewBinding.getClass();
        this.binding = layoutSwitchCardViewBinding;
    }

    public final void setBudsToneAiText(@Nullable String value) {
        getBinding().A.setText(value);
        TextView textView = getBinding().A;
        textView.getClass();
        CharSequence text = getBinding().A.getText();
        text.getClass();
        textView.setVisibility(!StringsKt.B(text) ? 0 : 8);
    }

    public final void setBudsToneAiTextColor(int color) {
        getBinding().A.setTextColor(color);
    }

    public final void setBudsToneAiVisibility(boolean visible) {
        getBinding().A.setVisibility(visible ? 0 : 8);
    }

    public final void setChecked(boolean z) {
        getBinding().z.setChecked(z);
    }

    public final void setInfoIconVisibility(boolean visible) {
        Drawable drawable = getBinding().C.getCompoundDrawablesRelative()[2];
        if (!visible) {
            if (drawable != null) {
                getBinding().C.setCompoundDrawablesRelative(null, null, null, null);
            }
        } else if (drawable == null) {
            Drawable drawableE = ContextCompat.e(getContext(), R.drawable.info);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.size_16dp);
            if (drawableE != null) {
                drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            }
            getBinding().C.setCompoundDrawablesRelative(null, null, drawableE, null);
        }
    }

    public final void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener listener) {
        getBinding().z.setOnCheckedChangeListener(listener);
    }

    public final void setSubText(@Nullable String value) {
        getBinding().C.setText(value);
        TextView textView = getBinding().C;
        textView.getClass();
        CharSequence text = getBinding().C.getText();
        text.getClass();
        textView.setVisibility(!StringsKt.B(text) ? 0 : 8);
    }

    public final void setSubTextColor(int color) {
        getBinding().C.setTextColor(color);
    }

    public final void setSummaryText(@Nullable String value) {
        getBinding().B.setText(value);
        TextView textView = getBinding().B;
        textView.getClass();
        CharSequence text = getBinding().B.getText();
        text.getClass();
        textView.setVisibility(!StringsKt.B(text) ? 0 : 8);
    }

    public final void setSummaryTextVisibility(boolean visible) {
        if (visible) {
            getBinding().B.setVisibility(0);
        } else {
            getBinding().B.setVisibility(8);
        }
    }

    public final void setSwitchTint(int accentColor) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[]{-16842912}};
        getBinding().z.setTrackTintList(new ColorStateList(iArr, new int[]{accentColor, ContextCompat.c(getContext(), R.color.color_rounded_switch_track_unchecked)}));
        getBinding().z.setThumbTintList(new ColorStateList(iArr, new int[]{ContextCompat.c(getContext(), R.color.color_rounded_switch_thumb_checked), ContextCompat.c(getContext(), R.color.color_rounded_switch_thumb_unchecked)}));
    }

    public final void setTitleText(@Nullable String value) {
        getBinding().D.setText(value);
        TextView textView = getBinding().D;
        textView.getClass();
        CharSequence text = getBinding().D.getText();
        text.getClass();
        textView.setVisibility(!StringsKt.B(text) ? 0 : 8);
    }

    public final void setWarningText(@Nullable String value) {
        getBinding().E.setText(value);
        TextView textView = getBinding().E;
        textView.getClass();
        CharSequence text = getBinding().E.getText();
        text.getClass();
        textView.setVisibility(!StringsKt.B(text) ? 0 : 8);
    }

    public final void setWarningTextVisibility(boolean visible) {
        if (visible) {
            getBinding().E.setVisibility(0);
        } else {
            getBinding().E.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        e(attributeSet);
    }
}
