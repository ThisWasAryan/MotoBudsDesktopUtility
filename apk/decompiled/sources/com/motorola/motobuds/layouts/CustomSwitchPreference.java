package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.CustomSwitchPreferenceBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/motorola/motobuds/layouts/CustomSwitchPreference;", "Landroid/widget/LinearLayout;", "Landroid/widget/Checkable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "title", "", "setTitle", "(Ljava/lang/String;)V", "summary", "setSummary", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "listener", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "", "isChecked", "setChecked", "(Z)V", "accentColor", "setSwitchTint", "(I)V", "Lcom/motorola/motobuds/databinding/CustomSwitchPreferenceBinding;", "getBinding", "()Lcom/motorola/motobuds/databinding/CustomSwitchPreferenceBinding;", "binding", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CustomSwitchPreference extends LinearLayout implements Checkable {
    public CustomSwitchPreferenceBinding f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context) {
        super(context);
        context.getClass();
        a(null);
    }

    private final CustomSwitchPreferenceBinding getBinding() {
        CustomSwitchPreferenceBinding customSwitchPreferenceBinding = this.f;
        customSwitchPreferenceBinding.getClass();
        return customSwitchPreferenceBinding;
    }

    public final void a(AttributeSet attributeSet) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = CustomSwitchPreferenceBinding.D;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        this.f = (CustomSwitchPreferenceBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.custom_switch_preference, this, true, null);
        getBinding().B.setSaveEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.d);
        typedArrayObtainStyledAttributes.getClass();
        try {
            getBinding().B.setChecked(typedArrayObtainStyledAttributes.getBoolean(0, false));
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, R.styleable.b);
            typedArrayObtainStyledAttributes2.getClass();
            try {
                setTitle(typedArrayObtainStyledAttributes2.getString(1));
                setSummary(typedArrayObtainStyledAttributes2.getString(0));
            } finally {
                typedArrayObtainStyledAttributes2.recycle();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return getBinding().B.isChecked();
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean isChecked) {
        if (getBinding().B.isChecked() != isChecked) {
            getBinding().B.setChecked(isChecked);
            getBinding().B.jumpDrawablesToCurrentState();
        }
    }

    public final void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener listener) {
        getBinding().B.setOnCheckedChangeListener(listener);
    }

    public final void setSummary(@Nullable String summary) {
        getBinding().A.setText(summary);
        AppCompatTextView appCompatTextView = getBinding().A;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(summary == null || StringsKt.B(summary) ? 8 : 0);
    }

    public final void setSwitchTint(int accentColor) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[]{-16842912}};
        getBinding().B.setTrackTintList(new ColorStateList(iArr, new int[]{accentColor, ContextCompat.c(getContext(), R.color.color_rounded_switch_track_unchecked)}));
        getBinding().B.setThumbTintList(new ColorStateList(iArr, new int[]{ContextCompat.c(getContext(), R.color.color_rounded_switch_thumb_checked), ContextCompat.c(getContext(), R.color.color_rounded_switch_thumb_unchecked)}));
    }

    public final void setTitle(@Nullable String title) {
        getBinding().C.setText(title);
        AppCompatTextView appCompatTextView = getBinding().C;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(title == null || StringsKt.B(title) ? 8 : 0);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (isEnabled()) {
            getBinding().B.toggle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        a(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        a(attributeSet);
    }
}
