package n0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f2249a;

    @Override // n0.j
    public final void a() {
        this.f2249a.restore();
    }

    @Override // n0.j
    public final void b() {
        this.f2249a.save();
    }

    @Override // n0.j
    public final void c() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v.g(this.f2249a, false);
    }

    @Override // n0.j
    public final void d(float f4, float f5, float f6, float f7, float f8, float f9, f0.a0 a0Var) {
        this.f2249a.drawRoundRect(f4, f5, f6, f7, f8, f9, (Paint) a0Var.f1141b);
    }

    @Override // n0.j
    public final void e(g gVar, f0.a0 a0Var) {
        Canvas canvas = this.f2249a;
        if (!(gVar instanceof g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(gVar.f2262a, (Paint) a0Var.f1141b);
    }

    @Override // n0.j
    public final void f() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v.g(this.f2249a, true);
    }

    @Override // n0.j
    public final void g(g gVar) {
        Canvas canvas = this.f2249a;
        if (!(gVar instanceof g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(gVar.f2262a, Region.Op.INTERSECT);
    }

    @Override // n0.j
    public final void h(float f4, float f5, float f6, float f7, int i4) {
        this.f2249a.clipRect(f4, f5, f6, f7, i4 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // n0.j
    public final void i(float f4, float f5) {
        this.f2249a.translate(f4, f5);
    }

    @Override // n0.j
    public final void j(float f4, float f5, float f6, float f7, f0.a0 a0Var) {
        this.f2249a.drawRect(f4, f5, f6, f7, (Paint) a0Var.f1141b);
    }
}
