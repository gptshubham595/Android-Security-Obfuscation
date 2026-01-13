package n1;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2314d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2315e;

    public /* synthetic */ b(int i4, Object obj) {
        this.f2314d = i4;
        this.f2315e = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f2314d) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f2315e);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f2315e);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f2314d) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f2315e);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f2315e);
                break;
        }
    }
}
