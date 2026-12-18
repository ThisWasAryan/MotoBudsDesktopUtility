package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int F;
    public final int G;
    public final int H;
    public int I;
    public boolean J;
    public SeekBar K;
    public TextView L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final SeekBar.OnSeekBarChangeListener P;
    public final View.OnKeyListener Q;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public final int f;
        public final int g;
        public final int h;

        /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
        }
    }

    public SeekBarPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, com.motorola.motobuds.R.attr.seekBarPreferenceStyle);
        this.P = new SeekBar.OnSeekBarChangeListener() { // from class: androidx.preference.SeekBarPreference.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (z && (seekBarPreference.O || !seekBarPreference.J)) {
                    seekBarPreference.n(seekBar);
                    return;
                }
                int i2 = i + seekBarPreference.G;
                TextView textView = seekBarPreference.L;
                if (textView != null) {
                    textView.setText(String.valueOf(i2));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                SeekBarPreference.this.J = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                seekBarPreference.J = false;
                if (seekBar.getProgress() + seekBarPreference.G != seekBarPreference.F) {
                    seekBarPreference.n(seekBar);
                }
            }
        };
        this.Q = new View.OnKeyListener() { // from class: androidx.preference.SeekBarPreference.2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0) {
                    SeekBarPreference seekBarPreference = SeekBarPreference.this;
                    if ((seekBarPreference.M || (i != 21 && i != 22)) && i != 23 && i != 66) {
                        SeekBar seekBar = seekBarPreference.K;
                        if (seekBar != null) {
                            return seekBar.onKeyDown(i, keyEvent);
                        }
                        Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                        return false;
                    }
                }
                return false;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.l, com.motorola.motobuds.R.attr.seekBarPreferenceStyle, 0);
        this.G = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i2 = this.G;
        i = i < i2 ? i2 : i;
        if (i != this.H) {
            this.H = i;
            d();
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i3 != this.I) {
            this.I = Math.min(this.H - this.G, Math.abs(i3));
            d();
        }
        this.M = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.N = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.O = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void h(PreferenceViewHolder preferenceViewHolder) {
        super.h(preferenceViewHolder);
        preferenceViewHolder.a.setOnKeyListener(this.Q);
        this.K = (SeekBar) preferenceViewHolder.q(com.motorola.motobuds.R.id.seekbar);
        TextView textView = (TextView) preferenceViewHolder.q(com.motorola.motobuds.R.id.seekbar_value);
        this.L = textView;
        if (this.N) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.L = null;
        }
        SeekBar seekBar = this.K;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.P);
        SeekBar seekBar2 = this.K;
        int i = this.H;
        int i2 = this.G;
        seekBar2.setMax(i - i2);
        int i3 = this.I;
        SeekBar seekBar3 = this.K;
        if (i3 != 0) {
            seekBar3.setKeyProgressIncrement(i3);
        } else {
            this.I = seekBar3.getKeyProgressIncrement();
        }
        this.K.setProgress(this.F - i2);
        int i4 = this.F;
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i4));
        }
        this.K.setEnabled(c());
    }

    @Override // androidx.preference.Preference
    public final Object j(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    public final void n(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        int i = this.G;
        int i2 = progress + i;
        int i3 = this.F;
        if (i2 != i3) {
            if (i2 >= i) {
                i = i2;
            }
            int i4 = this.H;
            if (i > i4) {
                i = i4;
            }
            if (i != i3) {
                this.F = i;
                TextView textView = this.L;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
            }
        }
    }
}
