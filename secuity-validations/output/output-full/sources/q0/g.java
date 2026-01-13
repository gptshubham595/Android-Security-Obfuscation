package q0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import b1.m;
import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements d {

    /* renamed from: b, reason: collision with root package name */
    public final n0.k f2591b;

    /* renamed from: c, reason: collision with root package name */
    public final p0.b f2592c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f2593d;

    /* renamed from: e, reason: collision with root package name */
    public long f2594e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f2595f;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f2596g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2597h;

    /* renamed from: i, reason: collision with root package name */
    public float f2598i;

    /* renamed from: j, reason: collision with root package name */
    public int f2599j;

    /* renamed from: k, reason: collision with root package name */
    public float f2600k;

    /* renamed from: l, reason: collision with root package name */
    public float f2601l;

    /* renamed from: m, reason: collision with root package name */
    public float f2602m;

    /* renamed from: n, reason: collision with root package name */
    public long f2603n;

    /* renamed from: o, reason: collision with root package name */
    public long f2604o;

    /* renamed from: p, reason: collision with root package name */
    public float f2605p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2606q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2607r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2608s;

    /* renamed from: t, reason: collision with root package name */
    public int f2609t;

    public g() {
        n0.k kVar = new n0.k();
        p0.b bVar = new p0.b();
        this.f2591b = kVar;
        this.f2592c = bVar;
        RenderNode renderNodeC = n0.d.c();
        this.f2593d = renderNodeC;
        this.f2594e = 0L;
        renderNodeC.setClipToBounds(false);
        O(renderNodeC, 0);
        this.f2598i = 1.0f;
        this.f2599j = 3;
        this.f2600k = 1.0f;
        this.f2601l = 1.0f;
        long j4 = n0.l.f2266b;
        this.f2603n = j4;
        this.f2604o = j4;
        this.f2605p = 8.0f;
        this.f2609t = 0;
    }

    @Override // q0.d
    public final void A(float f4) {
        this.f2600k = f4;
        this.f2593d.setScaleX(f4);
    }

    @Override // q0.d
    public final void B(int i4) {
        this.f2599j = i4;
        Paint paint = this.f2595f;
        if (paint == null) {
            paint = new Paint();
            this.f2595f = paint;
        }
        paint.setBlendMode(v.m(i4));
        P();
    }

    @Override // q0.d
    public final float C() {
        return this.f2605p;
    }

    @Override // q0.d
    public final float D() {
        return 0.0f;
    }

    @Override // q0.d
    public final int E() {
        return this.f2599j;
    }

    @Override // q0.d
    public final void F(long j4) {
        if ((9223372034707292159L & j4) == 9205357640488583168L) {
            this.f2593d.resetPivot();
        } else {
            this.f2593d.setPivotX(Float.intBitsToFloat((int) (j4 >> 32)));
            this.f2593d.setPivotY(Float.intBitsToFloat((int) (j4 & 4294967295L)));
        }
    }

    @Override // q0.d
    public final long G() {
        return this.f2603n;
    }

    @Override // q0.d
    public final void H() {
        this.f2593d.discardDisplayList();
    }

    @Override // q0.d
    public final float I() {
        return 0.0f;
    }

    @Override // q0.d
    public final void J() {
        this.f2593d.setTranslationX(0.0f);
    }

    @Override // q0.d
    public final void K(boolean z4) {
        this.f2606q = z4;
        N();
    }

    @Override // q0.d
    public final int L() {
        return this.f2609t;
    }

    @Override // q0.d
    public final float M() {
        return 0.0f;
    }

    public final void N() {
        boolean z4 = this.f2606q;
        boolean z5 = false;
        boolean z6 = z4 && !this.f2597h;
        if (z4 && this.f2597h) {
            z5 = true;
        }
        if (z6 != this.f2607r) {
            this.f2607r = z6;
            this.f2593d.setClipToBounds(z6);
        }
        if (z5 != this.f2608s) {
            this.f2608s = z5;
            this.f2593d.setClipToOutline(z5);
        }
    }

    public final void O(RenderNode renderNode, int i4) {
        if (i4 == 1) {
            renderNode.setUseCompositingLayer(true, this.f2595f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i4 == 2) {
            renderNode.setUseCompositingLayer(false, this.f2595f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f2595f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i4 = this.f2609t;
        if (i4 != 1 && this.f2599j == 3) {
            O(this.f2593d, i4);
        } else {
            O(this.f2593d, 1);
        }
    }

    @Override // q0.d
    public final float a() {
        return this.f2598i;
    }

    @Override // q0.d
    public final void b() {
        this.f2593d.setRotationX(0.0f);
    }

    @Override // q0.d
    public final v c() {
        return null;
    }

    @Override // q0.d
    public final void d(int i4) {
        this.f2609t = i4;
        P();
    }

    @Override // q0.d
    public final void e() {
        this.f2593d.setRotationZ(0.0f);
    }

    @Override // q0.d
    public final void f(long j4) {
        this.f2604o = j4;
        this.f2593d.setSpotShadowColor(v.n(j4));
    }

    @Override // q0.d
    public final void g(float f4) {
        this.f2598i = f4;
        this.f2593d.setAlpha(f4);
    }

    @Override // q0.d
    public final float h() {
        return this.f2600k;
    }

    @Override // q0.d
    public final void i(float f4) {
        this.f2601l = f4;
        this.f2593d.setScaleY(f4);
    }

    @Override // q0.d
    public final void j(w1.c cVar, w1.i iVar, b bVar, b1.a aVar) {
        p0.b bVar2 = this.f2592c;
        RecordingCanvas recordingCanvasBeginRecording = this.f2593d.beginRecording();
        try {
            n0.k kVar = this.f2591b;
            n0.a aVar2 = kVar.f2265a;
            Canvas canvas = aVar2.f2249a;
            aVar2.f2249a = recordingCanvasBeginRecording;
            m mVar = bVar2.f2497e;
            mVar.x(cVar);
            mVar.y(iVar);
            mVar.f450b = bVar;
            mVar.z(this.f2594e);
            mVar.w(aVar2);
            aVar.h(bVar2);
            kVar.f2265a.f2249a = canvas;
        } finally {
            this.f2593d.endRecording();
        }
    }

    @Override // q0.d
    public final Matrix k() {
        Matrix matrix = this.f2596g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f2596g = matrix;
        }
        this.f2593d.getMatrix(matrix);
        return matrix;
    }

    @Override // q0.d
    public final void l(n0.j jVar) {
        n0.b.a(jVar).drawRenderNode(this.f2593d);
    }

    @Override // q0.d
    public final void m(float f4) {
        this.f2602m = f4;
        this.f2593d.setElevation(f4);
    }

    @Override // q0.d
    public final float n() {
        return 0.0f;
    }

    @Override // q0.d
    public final void o() {
        this.f2593d.setTranslationY(0.0f);
    }

    @Override // q0.d
    public final void p(int i4, int i5, long j4) {
        this.f2593d.setPosition(i4, i5, ((int) (j4 >> 32)) + i4, ((int) (4294967295L & j4)) + i5);
        this.f2594e = o1.b.z(j4);
    }

    @Override // q0.d
    public final float q() {
        return 0.0f;
    }

    @Override // q0.d
    public final void r() {
        this.f2593d.setRotationY(0.0f);
    }

    @Override // q0.d
    public final long s() {
        return this.f2604o;
    }

    @Override // q0.d
    public final void t(long j4) {
        this.f2603n = j4;
        this.f2593d.setAmbientShadowColor(v.n(j4));
    }

    @Override // q0.d
    public final void u(float f4) {
        this.f2605p = f4;
        this.f2593d.setCameraDistance(f4);
    }

    @Override // q0.d
    public final float v() {
        return this.f2602m;
    }

    @Override // q0.d
    public final boolean w() {
        return this.f2593d.hasDisplayList();
    }

    @Override // q0.d
    public final void x(Outline outline, long j4) {
        this.f2593d.setOutline(outline);
        this.f2597h = outline != null;
        N();
    }

    @Override // q0.d
    public final float y() {
        return this.f2601l;
    }

    @Override // q0.d
    public final void z() {
        Paint paint = this.f2595f;
        if (paint == null) {
            paint = new Paint();
            this.f2595f = paint;
        }
        paint.setColorFilter(null);
        P();
    }
}
