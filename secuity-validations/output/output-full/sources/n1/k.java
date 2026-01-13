package n1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2340a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2341b;

    public k(boolean z4, boolean z5) {
        this.f2340a = z4;
        this.f2341b = z5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f2340a);
        textPaint.setStrikeThruText(this.f2341b);
    }
}
