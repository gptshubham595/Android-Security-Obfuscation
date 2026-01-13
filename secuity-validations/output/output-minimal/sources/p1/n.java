package p1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n extends CharacterStyle {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4132a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4133b;

    public n(boolean z4, boolean z5) {
        this.f4132a = z4;
        this.f4133b = z5;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f4132a);
        textPaint.setStrikeThruText(this.f4133b);
    }
}
