package u1;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import d3.d;
import p0.c;
import p0.f;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: collision with root package name */
    public final c f3073d;

    public a(c cVar) {
        this.f3073d = cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            f fVar = f.f2502b;
            c cVar = this.f3073d;
            if (g.a(cVar, fVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(cVar instanceof p0.g)) {
                throw new d();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(0.0f);
            textPaint.setStrokeMiter(4.0f);
            textPaint.setStrokeJoin(Paint.Join.MITER);
            textPaint.setStrokeCap(Paint.Cap.BUTT);
            textPaint.setPathEffect(null);
        }
    }
}
