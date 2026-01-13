package j2;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import b1.d1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f1808a;

    /* renamed from: b, reason: collision with root package name */
    public final b f1809b;

    /* renamed from: c, reason: collision with root package name */
    public c2.b f1810c;

    /* renamed from: d, reason: collision with root package name */
    public c2.b f1811d;

    /* renamed from: e, reason: collision with root package name */
    public c f1812e;

    /* renamed from: f, reason: collision with root package name */
    public final ColorDrawable f1813f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1814g;

    /* renamed from: h, reason: collision with root package name */
    public int f1815h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public a(int i4, int i5) {
        b bVar = new b();
        bVar.f1816a = -1;
        bVar.f1817b = -1;
        c2.b bVar2 = c2.b.f972e;
        bVar.f1818c = bVar2;
        bVar.f1819d = false;
        bVar.f1820e = null;
        bVar.f1821f = 0.0f;
        bVar.f1822g = 0.0f;
        bVar.f1823h = 1.0f;
        this.f1809b = bVar;
        this.f1810c = bVar2;
        this.f1811d = bVar2;
        this.f1812e = null;
        if (i4 != 1 && i4 != 2 && i4 != 4 && i4 != 8) {
            throw new IllegalArgumentException("Unexpected side: " + i4);
        }
        this.f1808a = i4;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f1813f = colorDrawable;
        this.f1815h = 0;
        this.f1814g = true;
        if (i5 != 0) {
            this.f1815h = i5;
            colorDrawable.setColor(i5);
            bVar.f1820e = colorDrawable;
            d1 d1Var = bVar.f1824i;
            if (d1Var != null) {
                ((View) d1Var.f335f).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f4) {
        float f5 = f4 * 1.0f;
        b bVar = this.f1809b;
        if (bVar.f1823h != f5) {
            bVar.f1823h = f5;
            d1 d1Var = bVar.f1824i;
            if (d1Var != null) {
                ((View) d1Var.f335f).setAlpha(f5);
            }
        }
    }

    public final void b(float f4) {
        float f5 = f4 * 1.0f;
        b bVar = this.f1809b;
        int i4 = this.f1808a;
        if (i4 == 1) {
            float f6 = (-(1.0f - f5)) * bVar.f1816a;
            if (bVar.f1821f != f6) {
                bVar.f1821f = f6;
                d1 d1Var = bVar.f1824i;
                if (d1Var != null) {
                    ((View) d1Var.f335f).setTranslationX(f6);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 2) {
            float f7 = (-(1.0f - f5)) * bVar.f1817b;
            if (bVar.f1822g != f7) {
                bVar.f1822g = f7;
                d1 d1Var2 = bVar.f1824i;
                if (d1Var2 != null) {
                    ((View) d1Var2.f335f).setTranslationY(f7);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 4) {
            float f8 = (1.0f - f5) * bVar.f1816a;
            if (bVar.f1821f != f8) {
                bVar.f1821f = f8;
                d1 d1Var3 = bVar.f1824i;
                if (d1Var3 != null) {
                    ((View) d1Var3.f335f).setTranslationX(f8);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 != 8) {
            return;
        }
        float f9 = (1.0f - f5) * bVar.f1817b;
        if (bVar.f1822g != f9) {
            bVar.f1822g = f9;
            d1 d1Var4 = bVar.f1824i;
            if (d1Var4 != null) {
                ((View) d1Var4.f335f).setTranslationY(f9);
            }
        }
    }
}
