package w1;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import i3.l;
import r0.g;
import r0.j;
import r0.k;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: m, reason: collision with root package name */
    private final g f5844m;

    public a(g gVar) {
        this.f5844m = gVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            g gVar = this.f5844m;
            if (n.a(gVar, j.f4378a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(gVar instanceof k)) {
                throw new l();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((k) this.f5844m).e());
            textPaint.setStrokeMiter(((k) this.f5844m).c());
            textPaint.setStrokeJoin(b.b(((k) this.f5844m).b()));
            textPaint.setStrokeCap(b.a(((k) this.f5844m).a()));
            ((k) this.f5844m).d();
            textPaint.setPathEffect(null);
        }
    }
}
