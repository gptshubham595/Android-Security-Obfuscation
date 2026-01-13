package q0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import b1.m;
import c1.w;
import java.util.concurrent.atomic.AtomicBoolean;
import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: w, reason: collision with root package name */
    public static final AtomicBoolean f2569w = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public final n0.k f2570b;

    /* renamed from: c, reason: collision with root package name */
    public final p0.b f2571c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f2572d;

    /* renamed from: e, reason: collision with root package name */
    public long f2573e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f2574f;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f2575g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2576h;

    /* renamed from: i, reason: collision with root package name */
    public long f2577i;

    /* renamed from: j, reason: collision with root package name */
    public int f2578j;

    /* renamed from: k, reason: collision with root package name */
    public int f2579k;

    /* renamed from: l, reason: collision with root package name */
    public float f2580l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2581m;

    /* renamed from: n, reason: collision with root package name */
    public float f2582n;

    /* renamed from: o, reason: collision with root package name */
    public float f2583o;

    /* renamed from: p, reason: collision with root package name */
    public float f2584p;

    /* renamed from: q, reason: collision with root package name */
    public long f2585q;

    /* renamed from: r, reason: collision with root package name */
    public long f2586r;

    /* renamed from: s, reason: collision with root package name */
    public float f2587s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2588t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2589u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2590v;

    public e(w wVar, n0.k kVar, p0.b bVar) {
        this.f2570b = kVar;
        this.f2571c = bVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", wVar);
        this.f2572d = renderNodeCreate;
        this.f2573e = 0L;
        this.f2577i = 0L;
        if (f2569w.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                k.c(renderNodeCreate, k.a(renderNodeCreate));
                k.d(renderNodeCreate, k.b(renderNodeCreate));
            }
            j.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        O(0);
        this.f2578j = 0;
        this.f2579k = 3;
        this.f2580l = 1.0f;
        this.f2582n = 1.0f;
        this.f2583o = 1.0f;
        long j4 = n0.l.f2266b;
        this.f2585q = j4;
        this.f2586r = j4;
        this.f2587s = 8.0f;
    }

    @Override // q0.d
    public final void A(float f4) {
        this.f2582n = f4;
        this.f2572d.setScaleX(f4);
    }

    @Override // q0.d
    public final void B(int i4) {
        if (this.f2579k == i4) {
            return;
        }
        this.f2579k = i4;
        Paint paint = this.f2574f;
        if (paint == null) {
            paint = new Paint();
            this.f2574f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(v.p(i4)));
        P();
    }

    @Override // q0.d
    public final float C() {
        return this.f2587s;
    }

    @Override // q0.d
    public final float D() {
        return 0.0f;
    }

    @Override // q0.d
    public final int E() {
        return this.f2579k;
    }

    @Override // q0.d
    public final void F(long j4) {
        if ((9223372034707292159L & j4) == 9205357640488583168L) {
            this.f2581m = true;
            this.f2572d.setPivotX(((int) (this.f2573e >> 32)) / 2.0f);
            this.f2572d.setPivotY(((int) (4294967295L & this.f2573e)) / 2.0f);
        } else {
            this.f2581m = false;
            this.f2572d.setPivotX(Float.intBitsToFloat((int) (j4 >> 32)));
            this.f2572d.setPivotY(Float.intBitsToFloat((int) (j4 & 4294967295L)));
        }
    }

    @Override // q0.d
    public final long G() {
        return this.f2585q;
    }

    @Override // q0.d
    public final void H() {
        j.a(this.f2572d);
    }

    @Override // q0.d
    public final float I() {
        return 0.0f;
    }

    @Override // q0.d
    public final void J() {
        this.f2572d.setTranslationX(0.0f);
    }

    @Override // q0.d
    public final void K(boolean z4) {
        this.f2588t = z4;
        N();
    }

    @Override // q0.d
    public final int L() {
        return this.f2578j;
    }

    @Override // q0.d
    public final float M() {
        return 0.0f;
    }

    public final void N() {
        boolean z4 = this.f2588t;
        boolean z5 = false;
        boolean z6 = z4 && !this.f2576h;
        if (z4 && this.f2576h) {
            z5 = true;
        }
        if (z6 != this.f2589u) {
            this.f2589u = z6;
            this.f2572d.setClipToBounds(z6);
        }
        if (z5 != this.f2590v) {
            this.f2590v = z5;
            this.f2572d.setClipToOutline(z5);
        }
    }

    public final void O(int i4) {
        RenderNode renderNode = this.f2572d;
        if (i4 == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f2574f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i4 == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f2574f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f2574f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i4 = this.f2578j;
        if (i4 != 1 && this.f2579k == 3) {
            O(i4);
        } else {
            O(1);
        }
    }

    @Override // q0.d
    public final float a() {
        return this.f2580l;
    }

    @Override // q0.d
    public final void b() {
        this.f2572d.setRotationX(0.0f);
    }

    @Override // q0.d
    public final v c() {
        return null;
    }

    @Override // q0.d
    public final void d(int i4) {
        this.f2578j = i4;
        P();
    }

    @Override // q0.d
    public final void e() {
        this.f2572d.setRotation(0.0f);
    }

    @Override // q0.d
    public final void f(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2586r = j4;
            k.d(this.f2572d, v.n(j4));
        }
    }

    @Override // q0.d
    public final void g(float f4) {
        this.f2580l = f4;
        this.f2572d.setAlpha(f4);
    }

    @Override // q0.d
    public final float h() {
        return this.f2582n;
    }

    @Override // q0.d
    public final void i(float f4) {
        this.f2583o = f4;
        this.f2572d.setScaleY(f4);
    }

    @Override // q0.d
    public final void j(w1.c cVar, w1.i iVar, b bVar, b1.a aVar) {
        Canvas canvasStart = this.f2572d.start(Math.max((int) (this.f2573e >> 32), (int) (this.f2577i >> 32)), Math.max((int) (this.f2573e & 4294967295L), (int) (this.f2577i & 4294967295L)));
        try {
            n0.a aVar2 = this.f2570b.f2265a;
            Canvas canvas = aVar2.f2249a;
            aVar2.f2249a = canvasStart;
            p0.b bVar2 = this.f2571c;
            m mVar = bVar2.f2497e;
            long jZ = o1.b.z(this.f2573e);
            p0.a aVar3 = ((p0.b) mVar.f451c).f2496d;
            w1.c cVar2 = aVar3.f2492a;
            w1.i iVar2 = aVar3.f2493b;
            n0.j jVarP = mVar.p();
            long jQ = mVar.q();
            b bVar3 = (b) mVar.f450b;
            mVar.x(cVar);
            mVar.y(iVar);
            mVar.w(aVar2);
            mVar.z(jZ);
            mVar.f450b = bVar;
            aVar2.b();
            try {
                aVar.h(bVar2);
                aVar2.a();
                mVar.x(cVar2);
                mVar.y(iVar2);
                mVar.w(jVarP);
                mVar.z(jQ);
                mVar.f450b = bVar3;
                aVar2.f2249a = canvas;
                this.f2572d.end(canvasStart);
            } catch (Throwable th) {
                aVar2.a();
                m mVar2 = bVar2.f2497e;
                mVar2.x(cVar2);
                mVar2.y(iVar2);
                mVar2.w(jVarP);
                mVar2.z(jQ);
                mVar2.f450b = bVar3;
                throw th;
            }
        } catch (Throwable th2) {
            this.f2572d.end(canvasStart);
            throw th2;
        }
    }

    @Override // q0.d
    public final Matrix k() {
        Matrix matrix = this.f2575g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f2575g = matrix;
        }
        this.f2572d.getMatrix(matrix);
        return matrix;
    }

    @Override // q0.d
    public final void l(n0.j jVar) {
        DisplayListCanvas displayListCanvasA = n0.b.a(jVar);
        p3.g.c(displayListCanvasA, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasA.drawRenderNode(this.f2572d);
    }

    @Override // q0.d
    public final void m(float f4) {
        this.f2584p = f4;
        this.f2572d.setElevation(f4);
    }

    @Override // q0.d
    public final float n() {
        return 0.0f;
    }

    @Override // q0.d
    public final void o() {
        this.f2572d.setTranslationY(0.0f);
    }

    @Override // q0.d
    public final void p(int i4, int i5, long j4) {
        int i6 = (int) (j4 >> 32);
        int i7 = (int) (4294967295L & j4);
        this.f2572d.setLeftTopRightBottom(i4, i5, i4 + i6, i5 + i7);
        if (o.d.m(this.f2573e, j4)) {
            return;
        }
        if (this.f2581m) {
            this.f2572d.setPivotX(i6 / 2.0f);
            this.f2572d.setPivotY(i7 / 2.0f);
        }
        this.f2573e = j4;
    }

    @Override // q0.d
    public final float q() {
        return 0.0f;
    }

    @Override // q0.d
    public final void r() {
        this.f2572d.setRotationY(0.0f);
    }

    @Override // q0.d
    public final long s() {
        return this.f2586r;
    }

    @Override // q0.d
    public final void t(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2585q = j4;
            k.c(this.f2572d, v.n(j4));
        }
    }

    @Override // q0.d
    public final void u(float f4) {
        this.f2587s = f4;
        this.f2572d.setCameraDistance(-f4);
    }

    @Override // q0.d
    public final float v() {
        return this.f2584p;
    }

    @Override // q0.d
    public final boolean w() {
        return this.f2572d.isValid();
    }

    @Override // q0.d
    public final void x(Outline outline, long j4) {
        this.f2577i = j4;
        this.f2572d.setOutline(outline);
        this.f2576h = outline != null;
        N();
    }

    @Override // q0.d
    public final float y() {
        return this.f2583o;
    }

    @Override // q0.d
    public final void z() {
        P();
    }
}
