package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.databinding.CustomPreferenceBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/motorola/motobuds/layouts/CustomPreference;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "title", "", "setTitle", "(Ljava/lang/String;)V", "", "summary", "setSummary", "(Ljava/lang/CharSequence;)V", "tag", "setTag", "", "visible", "setVisibility", "(Ljava/lang/Boolean;)V", "Lcom/motorola/motobuds/databinding/CustomPreferenceBinding;", "getBinding", "()Lcom/motorola/motobuds/databinding/CustomPreferenceBinding;", "binding", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CustomPreference extends LinearLayout {
    public CustomPreferenceBinding f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPreference(Context context) {
        super(context);
        context.getClass();
        a(null);
    }

    public static void b(View view, boolean z, float f) {
        view.setFocusable(z);
        view.setAlpha(f);
        boolean z2 = Logger.a;
        Log.i(Logger.Companion.a(), "is enabled " + z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                b(childAt, z, f);
            }
        }
    }

    private final CustomPreferenceBinding getBinding() {
        CustomPreferenceBinding customPreferenceBinding = this.f;
        customPreferenceBinding.getClass();
        return customPreferenceBinding;
    }

    public final void a(AttributeSet attributeSet) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = CustomPreferenceBinding.E;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        this.f = (CustomPreferenceBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.custom_preference, this, true, null);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.b);
        typedArrayObtainStyledAttributes.getClass();
        try {
            setTitle(typedArrayObtainStyledAttributes.getString(1));
            setSummary(typedArrayObtainStyledAttributes.getString(0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setSummary(@Nullable CharSequence summary) {
        getBinding().C.setText(summary);
        AppCompatTextView appCompatTextView = getBinding().C;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(summary == null || StringsKt.B(summary) ? 8 : 0);
        getBinding().C.setMaxLines(6);
    }

    public final void setTag(@Nullable String tag) {
        if (tag != null) {
            getBinding().A.setVisibility(0);
            getBinding().B.setText(tag);
        }
    }

    public final void setTitle(@Nullable String title) {
        getBinding().D.setText(title);
        AppCompatTextView appCompatTextView = getBinding().D;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(title == null || StringsKt.B(title) ? 8 : 0);
    }

    public final void setVisibility(@Nullable Boolean visible) {
        if (Intrinsics.a(visible, Boolean.TRUE)) {
            getBinding().A.setVisibility(0);
        } else {
            getBinding().A.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        a(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        a(attributeSet);
    }
}
