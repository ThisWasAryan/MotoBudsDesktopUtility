package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final Listener K;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class Listener implements CompoundButton.OnCheckedChangeListener {
        public Listener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            CheckBoxPreference.this.n(z);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckBoxPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int iA = TypedArrayUtils.a(context, com.motorola.motobuds.R.attr.checkBoxPreferenceStyle, android.R.attr.checkBoxPreferenceStyle);
        super(context, attributeSet, iA);
        this.K = new Listener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.b, iA, 0);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.G = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.F) {
            d();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.H = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.F) {
            d();
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void h(PreferenceViewHolder preferenceViewHolder) {
        super.h(preferenceViewHolder);
        p(preferenceViewHolder.q(android.R.id.checkbox));
        o(preferenceViewHolder.q(android.R.id.summary));
    }

    @Override // androidx.preference.Preference
    public final void k(View view) {
        super.k(view);
        if (((AccessibilityManager) this.f.getSystemService("accessibility")).isEnabled()) {
            p(view.findViewById(android.R.id.checkbox));
            o(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.F);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.K);
        }
    }
}
