package u1;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p0.k0;
import p0.k1;
import p0.l1;
import p0.o0;
import p0.t1;
import p0.u1;
import p0.x0;
import p0.z0;
import v.t4;
import x1.j;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    private k1 f5110a;

    /* renamed from: b, reason: collision with root package name */
    private x1.j f5111b;

    /* renamed from: c, reason: collision with root package name */
    private int f5112c;

    /* renamed from: d, reason: collision with root package name */
    private u1 f5113d;

    /* renamed from: e, reason: collision with root package name */
    private x0 f5114e;

    /* renamed from: f, reason: collision with root package name */
    private o0 f5115f;

    /* renamed from: g, reason: collision with root package name */
    private t4 f5116g;

    /* renamed from: h, reason: collision with root package name */
    private o0.k f5117h;

    /* renamed from: i, reason: collision with root package name */
    private r0.g f5118i;

    public i(int i5, float f5) {
        super(i5);
        ((TextPaint) this).density = f5;
        this.f5111b = x1.j.f6057b.b();
        this.f5112c = r0.f.f4373j.a();
        this.f5113d = u1.f4062d.a();
    }

    private final void b() {
        this.f5116g = null;
        this.f5115f = null;
        this.f5117h = null;
        setShader(null);
    }

    private final k1 d() {
        k1 k1Var = this.f5110a;
        if (k1Var != null) {
            return k1Var;
        }
        k1 k1VarB = k0.b(this);
        this.f5110a = k1VarB;
        return k1VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader g(o0 o0Var, long j5) {
        return ((t1) o0Var).b(j5);
    }

    public final int c() {
        return this.f5112c;
    }

    public final void e(int i5) {
        if (androidx.compose.ui.graphics.c.E(i5, this.f5112c)) {
            return;
        }
        d().b(i5);
        this.f5112c = i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(final p0.o0 r5, final long r6, float r8) {
        /*
            r4 = this;
            if (r5 != 0) goto L6
            r4.b()
            return
        L6:
            boolean r0 = r5 instanceof p0.t1
            if (r0 == 0) goto L5c
            p0.o0 r0 = r4.f5115f
            boolean r0 = v3.n.a(r0, r5)
            r1 = 0
            if (r0 == 0) goto L23
            o0.k r0 = r4.f5117h
            if (r0 != 0) goto L19
            r0 = r1
            goto L21
        L19:
            long r2 = r0.k()
            boolean r0 = o0.k.f(r2, r6)
        L21:
            if (r0 != 0) goto L42
        L23:
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L2d
            r1 = 1
        L2d:
            if (r1 == 0) goto L42
            r4.f5115f = r5
            o0.k r0 = o0.k.c(r6)
            r4.f5117h = r0
            u1.h r0 = new u1.h
            r0.<init>()
            v.t4 r5 = v.k4.b(r0)
            r4.f5116g = r5
        L42:
            p0.k1 r5 = r4.d()
            v.t4 r6 = r4.f5116g
            r7 = 0
            if (r6 == 0) goto L52
            java.lang.Object r6 = r6.getValue()
            android.graphics.Shader r6 = (android.graphics.Shader) r6
            goto L53
        L52:
            r6 = r7
        L53:
            r5.F(r6)
            r4.f5114e = r7
            u1.j.a(r4, r8)
            return
        L5c:
            i3.l r5 = new i3.l
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.i.f(p0.o0, long, float):void");
    }

    public final void h(long j5) {
        x0 x0Var = this.f5114e;
        if (x0Var == null ? false : x0.l(x0Var.t(), j5)) {
            return;
        }
        if (j5 != 16) {
            this.f5114e = x0.f(j5);
            setColor(z0.i(j5));
            b();
        }
    }

    public final void i(r0.g gVar) {
        if (gVar == null || v3.n.a(this.f5118i, gVar)) {
            return;
        }
        this.f5118i = gVar;
        if (v3.n.a(gVar, r0.j.f4378a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(gVar instanceof r0.k)) {
            throw new i3.l();
        }
        d().A(l1.f4033a.b());
        r0.k kVar = (r0.k) gVar;
        d().H(kVar.e());
        d().I(kVar.c());
        d().z(kVar.b());
        d().y(kVar.a());
        k1 k1VarD = d();
        kVar.d();
        k1VarD.x(null);
    }

    public final void j(u1 u1Var) {
        if (u1Var == null || v3.n.a(this.f5113d, u1Var)) {
            return;
        }
        this.f5113d = u1Var;
        if (v3.n.a(u1Var, u1.f4062d.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(v1.e.b(this.f5113d.b()), Float.intBitsToFloat((int) (this.f5113d.d() >> 32)), Float.intBitsToFloat((int) (this.f5113d.d() & 4294967295L)), z0.i(this.f5113d.c()));
        }
    }

    public final void k(x1.j jVar) {
        if (jVar == null || v3.n.a(this.f5111b, jVar)) {
            return;
        }
        this.f5111b = jVar;
        j.a aVar = x1.j.f6057b;
        setUnderlineText(jVar.d(aVar.c()));
        setStrikeThruText(this.f5111b.d(aVar.a()));
    }
}
